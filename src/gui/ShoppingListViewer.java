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

/**
 * Window for displaying the itemized and total cost of a Cuisine (Meal or Recipe)
 * 
 * @author Alston Knight
 */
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

  /**
   * Constructor for the Viewer
   * 
   * @param cuisine
   *          Cuisine to use in the viewer
   */
  public ShoppingListViewer(Cuisine cuisine)
  {
    this.cuisine = cuisine;
    setup(cuisine.getName());
  }

  /**
   * Method for updating the text area when the user enters a new number of serves
   * 
   * @param numServes
   *          The new number of serves
   */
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
      // Loop through the ingredients of the recipe
      for (Ingredient i : ((Recipe) cuisine).getIngredients())
      {
        String formattedName = i.getName().toUpperCase().replace(" ", "_"); // Formatted name for
                                                                            // looking up in maps
        Double scaledAmount = i.getIngredientAmount() * scaleFactor; // Scaled amount for new num
                                                                     // serves
        Double scaledPriceFactor = UnitConversion.convert(i.getUnitOfMeasurement(),
            i.getIngredientAmount(), toUnit, formattedName) * scaleFactor; // Price scaling factor
        String aisle = numberFormatAisle
            .format(IngredientPrices.getIngredientPrices().get(formattedName)[1]);
        Double price = IngredientPrices.getIngredientPrices().get(formattedName)[0]
            * scaledPriceFactor; // Ingredient price
        String formattedCurrency = localizedCurrencyFormat.format(price); // Formatted currency

        // Append ingredient details to the shopping list text
        shoppingListText.append(STRINGS.getString("Aisle")).append(" ").append(aisle).append(" - ")
            .append(numberFormat.format(scaledAmount)).append(" ")
            .append(i.getUnitOfMeasurement().toString().toLowerCase()).append(" ")
            .append(i.getDetails().isEmpty() ? "" : "(" + i.getDetails() + ") ").append(i.getName())
            .append(" - ").append(formattedCurrency).append("\n");

        totalPrice += price;
      }
    }
    else if (cuisine instanceof Meal)
    {
      // Clear the shopping list text each time before appending new values
      shoppingListText = new StringBuilder(); // Reset shopping list content

      // Map for ingredients, used for checking duplicates
      Map<String, Ingredient> ingredientMap = new HashMap<>();

      // Determine the scaling factor for the Meal
      double scaleFactorForMeal = (double) numServes / cuisine.getNumServes();

      // Loop through each recipe in the meal
      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        // Scale ingredients for each recipe
        for (Ingredient ingredient : recipe.getIngredients())
        {
          String formattedName = ingredient.getName().toUpperCase().replace(" ", "_");

          // Scale the ingredient amount based on the scale factor
          double scaledAmount = ingredient.getIngredientAmount() * scaleFactorForMeal;

          // If the ingredient is already in the map, update its amount
          if (ingredientMap.containsKey(formattedName))
          {
            Ingredient existingIngredient = ingredientMap.get(formattedName);

            // Convert the new ingredient amount to match existing units
            double convertedAmount = UnitConversion.convert(ingredient.getUnitOfMeasurement(),
                scaledAmount, existingIngredient.getUnitOfMeasurement(), formattedName);

            // Update the ingredient map with the new scaled amount
            double newAmount = existingIngredient.getIngredientAmount() + convertedAmount;
            ingredientMap.put(formattedName,
                new Ingredient(existingIngredient.getName(), existingIngredient.getDetails(),
                    newAmount, existingIngredient.getUnitOfMeasurement()));
          }
          else
          {
            // If the ingredient isn't in the map, add it with the scaled amount
            ingredientMap.put(formattedName, new Ingredient(ingredient.getName(),
                ingredient.getDetails(), scaledAmount, ingredient.getUnitOfMeasurement()));
          }
        }
      }

      // Process and display the scaled ingredients for the shopping list
      for (Map.Entry<String, Ingredient> entry : ingredientMap.entrySet())
      {
        Ingredient ingredient = entry.getValue();
        double aisleNumber = IngredientPrices.getIngredientPrices().get(entry.getKey())[1];
        double unitPrice = IngredientPrices.getIngredientPrices().get(entry.getKey())[0];

        // Calculate the total price for the ingredient
        double totalIngredientPrice = unitPrice
            * UnitConversion.convert(ingredient.getUnitOfMeasurement(),
                ingredient.getIngredientAmount(), toUnit, entry.getKey());

        // Format aisle and currency
        String aisle = numberFormatAisle.format(aisleNumber);
        String formattedCurrency = localizedCurrencyFormat.format(totalIngredientPrice);

        // Append the ingredient details to the shopping list
        shoppingListText.append(STRINGS.getString("Aisle")).append(" ").append(aisle).append(" - ")
            .append(numberFormat.format(ingredient.getIngredientAmount())).append(" ")
            .append(ingredient.getUnitOfMeasurement().toString().toLowerCase()).append(" ")
            .append(ingredient.getDetails().isEmpty() ? "" : "(" + ingredient.getDetails() + ") ")
            .append(ingredient.getName()).append(" - ").append(formattedCurrency).append("\n");

        // Accumulate the total price
        totalPrice += totalIngredientPrice;
      }
    }

    // Append the total price at the end of the shopping list
    shoppingListText.append("\n").append(STRINGS.getString("Total_price")).append(" ")
        .append(localizedCurrencyFormat.format(totalPrice));

    // Update the shopping list text area
    shoppingListTextArea.setText(shoppingListText.toString());
  }

  /**
   * Method for initializing the JFrame components
   */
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
        // If the user presses enter update the display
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

  /**
   * Method for laying out the components in the correct layout
   */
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

  /**
   * Helper method for creating a formatted scroll pane
   * 
   * @param textArea
   *          The text area to use
   * @param title
   *          The title of the border
   * @return the constructed scroll pane
   */
  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  /**
   * Method for handling printing NOTE: This is needed due to the how to frame is referenced
   */
  private void print()
  {
    FileUtils.print(this, cuisine.getName());
  }
}
