package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import utilities.Cuisine;
import utilities.FileUtils;
import utilities.GUIUtils;
import utilities.Ingredient;
import utilities.IngredientPrices;
import utilities.Meal;
import utilities.Recipe;
import utilities.Unit;
import utilities.UnitConversion;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

public class ShoppingListViewer extends AbstractViewer
{

  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;
  private Cuisine cuisine;
  private JTextField numberOfPeopleField;
  private JTextArea shoppingListTextArea;
  private JScrollPane shoppingListScrollPane;
  private JButton printButton;

  // CAN BE MODIFED
  private Unit toUnit = Unit.OUNCE;

  public ShoppingListViewer(Cuisine cuisine)
  {
    this.cuisine = cuisine;
    setup(cuisine.getName());
  }

  // TODO: Handle location and prices
  private void updateShoppingListTextArea(int numServes)
  {
    StringBuilder shoppingListText = new StringBuilder(); // String builder for printing items
    double scaleFactor = numServes / (double) cuisine.getNumServes(); // Factor of scaling (new /
                                                                      // original)

    DecimalFormat numberFormat = new DecimalFormat("#.00"); // Formatter for 2 decimal places price
                                                            // and amounts
    DecimalFormat numberFormatAisle = new DecimalFormat("#"); // Formatter for aisle no decimal

    NumberFormat localizedCurrencyFormat = NumberFormat.getCurrencyInstance(); // Formatter for
                                                                               // currency

    Double totalPrice = 0.0; // Variable for storing the total price

    if (cuisine instanceof Recipe)
    {
      for (Ingredient i : ((Recipe) cuisine).getIngredients())
      {
        // Formatted name for looking up in maps
        String formattedName = i.getName().toUpperCase().replace(" ", "_");
        // Scaled amount for new num serves
        Double scaledAmount = i.getIngredientAmount() * numServes;
        // Price scaling factor
        Double scaledPriceFactor = UnitConversion.convert(i.getUnitOfMeasurement(),
            i.getIngredientAmount(), toUnit, formattedName) * scaleFactor;
        // String representation of the aisle
        String aisle = numberFormatAisle
            .format(IngredientPrices.getIngredientPrices().get(formattedName)[1]) + "";
        // Price for the ingredient
        Double price = IngredientPrices.getIngredientPrices().get(formattedName)[0]
            * scaledPriceFactor;
        // Formatted currency
        String formattedCurrency = localizedCurrencyFormat.format(price);

        // Format final string using the information above
        shoppingListText.append(STRINGS.getString("Aisle") + " ").append(aisle).append(" - ")
            .append(numberFormat.format(scaledAmount)).append(" ")
            .append(i.getUnitOfMeasurement().toString().toLowerCase()).append(" ")
            .append(i.getDetails().isEmpty() ? "" : "(" + i.getDetails() + ") ").append(i.getName())
            .append(" - " + formattedCurrency).append("\n");

        totalPrice += price;
      }
    }
    else if (cuisine instanceof Meal)
    {
      // Map for ingredients, used for checking duplicates
      Map<String, Ingredient> ingredientMap = new HashMap<>();
      int maxNumServes = 1; // Assume at least one recipe exists
      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        maxNumServes = Math.max(maxNumServes, recipe.getNumServes());
      }

      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        for (Ingredient ingredient : recipe.getIngredients())
        {
          String originalName = ingredient.getName();
          String formattedName = originalName.toUpperCase().replace("_", " ");

          // Calculate the scaling factor to match the highest number of serves
          double scaleFactorServes = (double) maxNumServes / recipe.getNumServes();
          double scaledAmount = ingredient.getIngredientAmount() * scaleFactorServes;

          if (ingredientMap.containsKey(originalName))
          {
            // Get existing element
            Ingredient existingIngredient = ingredientMap.get(originalName);
            // Convert the new ingredient
            double convertedAmount = UnitConversion.convert(ingredient.getUnitOfMeasurement(),
                scaledAmount, existingIngredient.getUnitOfMeasurement(), formattedName);

            // Calculate new amount (old + new)
            double newAmount = existingIngredient.getIngredientAmount() + convertedAmount;
            // Put new element in the map
            ingredientMap.put(originalName,
                new Ingredient(existingIngredient.getName(), existingIngredient.getDetails(),
                    newAmount, existingIngredient.getUnitOfMeasurement()));
          }
          else
          {
            // If none of that ingredient is in the map add one
            ingredientMap.put(originalName, new Ingredient(ingredient.getName(),
                ingredient.getDetails(), scaledAmount, ingredient.getUnitOfMeasurement()));
          }
        }
      }

      for (Map.Entry<String, Ingredient> entry : ingredientMap.entrySet())
      {
        String originalName = entry.getKey();
        Ingredient ingredient = entry.getValue();

        String formattedName = originalName.toUpperCase();

        double aisleNumber = IngredientPrices.getIngredientPrices().get(formattedName)[1];
        double unitPrice = IngredientPrices.getIngredientPrices().get(formattedName)[0];

        double totalIngredientPrice = unitPrice
            * UnitConversion.convert(ingredient.getUnitOfMeasurement(),
                ingredient.getIngredientAmount(), toUnit, formattedName);

        String aisle = numberFormatAisle.format(aisleNumber);
        String formattedCurrency = localizedCurrencyFormat.format(totalIngredientPrice);

        shoppingListText.append(STRINGS.getString("Aisle")).append(" ").append(aisle).append(" - ")
            .append(numberFormat.format(ingredient.getIngredientAmount())).append(" ")
            .append(ingredient.getUnitOfMeasurement().toString().toLowerCase()).append(" ")
            .append(ingredient.getDetails().isEmpty() ? "" : "(" + ingredient.getDetails() + ") ")
            .append(originalName).append(" - ").append(formattedCurrency).append("\n");

        totalPrice += totalIngredientPrice;
      }
    }

    shoppingListText.append("\n" + STRINGS.getString("Total_price"))
        .append(" " + localizedCurrencyFormat.format(totalPrice));

    shoppingListTextArea.setText(shoppingListText.toString());
  }

  @Override
  protected void initializeComponents()
  {
    // Initialize print button with icon
    ImageIcon printIcon = new ImageIcon(getClass().getResource("/icons/print_24dp_434343.png"));
    printButton = GUIUtils.createIconButton(printIcon);

    // Add action listener for the print button (placeholder action)
    printButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        print();
      }
    });

    // Initialize number of people field and shopping list area
    numberOfPeopleField = new JTextField(5);
    numberOfPeopleField.setText(cuisine.getNumServes() + "");

    numberOfPeopleField.addKeyListener(new KeyAdapter()
    {
      @Override
      public void keyPressed(KeyEvent e)
      {
        if (e.getKeyCode() == KeyEvent.VK_ENTER)
        {
          try
          {
            int numServes = Integer.parseInt(numberOfPeopleField.getText().trim());
            if (numServes > 0)
            {
              updateShoppingListTextArea(numServes);
            }
            else
            {
              JOptionPane.showMessageDialog(null,
                  STRINGS.getString("Number_of_people_must_be_at_least_1"));
            }

          }
          catch (NumberFormatException ex)
          {
            JOptionPane.showMessageDialog(null, STRINGS.getString("Field_must_be_a_number"));
          }
        }
      }
    });
    shoppingListTextArea = new JTextArea(10, 30);
    shoppingListTextArea.setEditable(false);

    updateShoppingListTextArea(cuisine.getNumServes());

    shoppingListScrollPane = createScrollPane(shoppingListTextArea,
        STRINGS.getString("Shopping_List"));
  }

  @Override
  protected void layoutComponents()
  {
    // Create a top panel with vertical layout
    JPanel topPanel = new JPanel();
    topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

    // Add print button at the top
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttonPanel.add(printButton);
    topPanel.add(buttonPanel);

    // Add "Number of People" label and field below the button, left-aligned
    JPanel peoplePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    peoplePanel.add(new JLabel(STRINGS.getString("Number_of_People") + ":"));
    peoplePanel.add(numberOfPeopleField);
    topPanel.add(peoplePanel);

    // Add components to main layout
    add(topPanel, BorderLayout.NORTH);
    add(shoppingListScrollPane, BorderLayout.CENTER);
  }

  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  /**
   * Placeholder method for printing the shopping list.
   */
  private void print()
  {
    FileUtils.print(this, cuisine.getName());
  }
}
