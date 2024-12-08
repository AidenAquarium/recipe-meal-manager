package gui;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.AbstractMap;
import java.util.Comparator;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import utilities.Cuisine;
import utilities.FileUtils;
import utilities.GUIUtils;
import utilities.Ingredient;
import utilities.IngredientPrices;
import utilities.Inventory;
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
  @SuppressWarnings("unused")
  private int numServes;
  private double totalPrice;

  // CAN BE MODIFED
  private Unit toUnit = Unit.OUNCE;

  private JButton markAsBoughtButton;
  Map<String, Ingredient> tempMap;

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
    this.numServes = numServes;
    StringBuilder shoppingListText = new StringBuilder();
    double scaleFactor = numServes / (double) cuisine.getNumServes();
    DecimalFormat numberFormat = new DecimalFormat("#.00");
    DecimalFormat numberFormatAisle = new DecimalFormat("#");
    NumberFormat localizedCurrencyFormat = NumberFormat.getCurrencyInstance();

    // Reset the total price at the start of the update
    totalPrice = 0.0;

    if (cuisine instanceof Recipe)
    {
      shoppingListText.append(generateShoppingListForRecipe((Recipe) cuisine, scaleFactor,
          numberFormat, numberFormatAisle, localizedCurrencyFormat));
    }
    else if (cuisine instanceof Meal)
    {
      shoppingListText.append(generateShoppingListForMeal((Meal) cuisine, scaleFactor, numberFormat,
          numberFormatAisle, localizedCurrencyFormat));
    }

    shoppingListText.append("\n").append(STRINGS.getString("Total_price")).append(" ")
        .append(localizedCurrencyFormat.format(totalPrice));

    shoppingListTextArea.setText(shoppingListText.toString());
  }

  private List<Ingredient> compileRecipes(Recipe recipe)
  {
    Map<String, Ingredient> tempMap = new HashMap<String, Ingredient>();

    // Add ingredients from the current recipe
    for (Ingredient i : recipe.getIngredients())
    {
      tempMap.put(i.getName(), i);
      System.out.println(i.getName());
    }

    // Recursively process any recipes inside this recipe
    for (Recipe r : recipe.getRecipes())
    {
      // Compile ingredients from the nested recipe
      List<Ingredient> nestedIngredients = compileRecipes(r);

      // Add or update ingredients from the nested recipe
      for (Ingredient i : nestedIngredients)
      {
        if (tempMap.containsKey(i.getName()))
        {
          Ingredient old = tempMap.get(i.getName());
          double newAmount = UnitConversion.convert(i.getUnitOfMeasurement(),
              i.getIngredientAmount(), old.getUnitOfMeasurement(), i.getName())
              + old.getIngredientAmount();
          Ingredient newIng = new Ingredient(i.getName(), i.getDetails(), newAmount,
              old.getUnitOfMeasurement());
          tempMap.replace(i.getName(), newIng);
        }
        else
        {
          tempMap.put(i.getName(), i);
        }
      }
    }

    // Return the list of compiled ingredients
    return new ArrayList<>(tempMap.values());
  }
  
  public List<Ingredient> compileMeal(Meal meal) {
    Map<String, Ingredient> tempMap = new HashMap<>();

    // Loop through each recipe in the meal
    for (Recipe recipe : meal.getCuisines()) {
        // Compile ingredients for each recipe
        List<Ingredient> recipeIngredients = compileRecipes(recipe);

        // Add or update ingredients in the tempMap
        for (Ingredient ingredient : recipeIngredients) {
            if (tempMap.containsKey(ingredient.getName())) {
                Ingredient existing = tempMap.get(ingredient.getName());
                double newAmount = UnitConversion.convert(
                        ingredient.getUnitOfMeasurement(),
                        ingredient.getIngredientAmount(),
                        existing.getUnitOfMeasurement(),
                        ingredient.getName()
                ) + existing.getIngredientAmount();

                Ingredient updated = new Ingredient(
                        ingredient.getName(),
                        ingredient.getDetails(),
                        newAmount,
                        existing.getUnitOfMeasurement()
                );

                tempMap.replace(ingredient.getName(), updated);
            } else {
                tempMap.put(ingredient.getName(), ingredient);
            }
        }
    }

    // Return the list of compiled ingredients
    return new ArrayList<>(tempMap.values());
}

  private String generateShoppingListForRecipe(Recipe recipe, double scaleFactor,
      DecimalFormat numberFormat, DecimalFormat numberFormatAisle,
      NumberFormat localizedCurrencyFormat)
  {
    StringBuilder shoppingListText = new StringBuilder();
    List<Map.Entry<Integer, String>> shoppingListEntries = new ArrayList<>();

    // Use the recursive compileRecipes method to get all ingredients
    List<Ingredient> allIngredients = compileRecipes(recipe);

    // Process all ingredients (from the recipe and any nested recipes)
    for (Ingredient i : allIngredients)
    {
      String formattedName = i.getName().toUpperCase().replace(" ", "_");
      
      // Get the amount available in inventory for the ingredient
      Double availableAmount = Inventory.getAmount(formattedName);
      Double scaledAmount = i.getIngredientAmount() * scaleFactor;
      
      Unit finalUnit = i.getUnitOfMeasurement();

      // If inventory has less than required, calculate the deficit
      Double amountToBuy;
      
      if (Inventory.getUnit(formattedName).equals(i.getUnitOfMeasurement())) {
        amountToBuy = Math.max(0.0, scaledAmount - availableAmount);
      }else if (!Inventory.getUnit(formattedName).equals(Unit.INDIVIDUAL) || !i.getUnitOfMeasurement().equals(Unit.INDIVIDUAL)) {
        double convertedInventory = UnitConversion.convert(Inventory.getUnit(formattedName), availableAmount, finalUnit, formattedName);
        amountToBuy = Math.max(0.0, scaledAmount - convertedInventory);
      }else {
        amountToBuy = -1.0;
      }
      
      if (i.getName().equals("wine")) {
        System.out.println("WINE REQUIRED: " + i.getIngredientAmount() + i.getUnitOfMeasurement().toString());
        System.out.println("WINE IN STOCK: " + availableAmount + Inventory.getUnit(formattedName).toString());
        System.out.println("AMOUNT TO BUY: " + amountToBuy);
      }

      // If amountToBuy is greater than 0, it needs to be added to the shopping list
      if (amountToBuy > 0)
      {
        Double scaledPriceFactor = getScaledPriceFactor(i, formattedName, scaleFactor);
        Double price = IngredientPrices.getIngredientPrices().get(formattedName)[0]
            * scaledPriceFactor;
        int aisle = Integer.parseInt(
            numberFormatAisle.format(IngredientPrices.getIngredientPrices().get(formattedName)[1]));
        String formattedCurrency = localizedCurrencyFormat.format(price);

        String shoppingListLine = generateShoppingListLine(i, formattedName, amountToBuy,
            formattedCurrency, aisle);
        shoppingListEntries.add(new AbstractMap.SimpleEntry<>(aisle, shoppingListLine));

        // Accumulate the price directly into the class member totalPrice
        totalPrice += price;
      }
    }

    // Sort the shopping list by aisle number
    shoppingListEntries.sort(Comparator.comparingInt(Map.Entry::getKey));
    for (Map.Entry<Integer, String> entry : shoppingListEntries)
    {
      shoppingListText.append(entry.getValue()).append("\n");
    }

    return shoppingListText.toString();
  }

  private String generateShoppingListForMeal(Meal meal, double scaleFactor,
      DecimalFormat numberFormat, DecimalFormat numberFormatAisle,
      NumberFormat localizedCurrencyFormat) 
  {
      StringBuilder shoppingListText = new StringBuilder();
      List<Map.Entry<Integer, String>> shoppingListEntries = new ArrayList<>();
      Map<String, Ingredient> ingredientMap = new HashMap<>();

      // Compile all ingredients from the meal using compileMeal
      List<Ingredient> compiledIngredients = compileMeal(meal);

      for (Ingredient ingredient : compiledIngredients) 
      {
          String formattedName = ingredient.getName().toUpperCase().replace(" ", "_");
          double scaledAmount = ingredient.getIngredientAmount() * scaleFactor;
          Unit finalUnit = ingredient.getUnitOfMeasurement();

          // Get the amount available in inventory
          Double availableAmount = Inventory.getAmount(formattedName);

          // Determine the deficit amount to buy
          Double amountToBuy;
          if (Inventory.getUnit(formattedName).equals(finalUnit)) 
          {
              amountToBuy = Math.max(0.0, scaledAmount - availableAmount);
          } 
          else if (!Inventory.getUnit(formattedName).equals(Unit.INDIVIDUAL) || !finalUnit.equals(Unit.INDIVIDUAL)) 
          {
              double convertedInventory = UnitConversion.convert(
                  Inventory.getUnit(formattedName), availableAmount, finalUnit, formattedName
              );
              amountToBuy = Math.max(0.0, scaledAmount - convertedInventory);
          } 
          else 
          {
              amountToBuy = -1.0; // Invalid unit conversion case
          }

          if (amountToBuy > 0) 
          {
              // Calculate price and aisle details
              Double unitPrice = IngredientPrices.getIngredientPrices().get(formattedName)[0];
              Double aisleNumber = IngredientPrices.getIngredientPrices().get(formattedName)[1];
              Double totalPriceForIngredient = unitPrice * amountToBuy;

              // Format aisle number and price
              int aisle = Integer.parseInt(numberFormatAisle.format(aisleNumber));
              String formattedCurrency = localizedCurrencyFormat.format(totalPriceForIngredient);

              // Create a shopping list line
              String shoppingListLine = generateShoppingListLine(
                  ingredient, formattedName, amountToBuy, formattedCurrency, aisle
              );
              shoppingListEntries.add(new AbstractMap.SimpleEntry<>(aisle, shoppingListLine));

              // Accumulate total price
              totalPrice += totalPriceForIngredient;
          }
      }

      // Sort shopping list entries by aisle number
      shoppingListEntries.sort(Comparator.comparingInt(Map.Entry::getKey));
      for (Map.Entry<Integer, String> entry : shoppingListEntries) 
      {
          shoppingListText.append(entry.getValue()).append("\n");
      }

      return shoppingListText.toString();
  }


  private Double getScaledPriceFactor(Ingredient i, String formattedName, double scaleFactor)
  {
    if (i.getUnitOfMeasurement() == Unit.INDIVIDUAL)
    {
      return i.getIngredientAmount() * scaleFactor;
    }
    else
    {
      return UnitConversion.convert(i.getUnitOfMeasurement(), i.getIngredientAmount(), toUnit,
          formattedName) * scaleFactor;
    }
  }

  private void updateIngredientMap(Map<String, Ingredient> ingredientMap, String formattedName,
      double scaledAmount, Ingredient ingredient)
  {
    if (ingredientMap.containsKey(formattedName))
    {
      Ingredient existingIngredient = ingredientMap.get(formattedName);
      double convertedAmount = getConvertedAmount(ingredient, scaledAmount, existingIngredient);
      double newAmount = existingIngredient.getIngredientAmount() + convertedAmount;
      ingredientMap.put(formattedName, new Ingredient(existingIngredient.getName(), "", newAmount,
          existingIngredient.getUnitOfMeasurement()));
    }
    else
    {
      ingredientMap.put(formattedName, new Ingredient(ingredient.getName(), "", scaledAmount,
          ingredient.getUnitOfMeasurement()));
    }
  }

  private double getConvertedAmount(Ingredient ingredient, double scaledAmount,
      Ingredient existingIngredient)
  {
    if (ingredient.getUnitOfMeasurement() == Unit.INDIVIDUAL)
    {
      return ingredient.getIngredientAmount();
    }
    else
    {
      return UnitConversion.convert(ingredient.getUnitOfMeasurement(), scaledAmount,
          existingIngredient.getUnitOfMeasurement(), ingredient.getName());
    }
  }

  private String generateShoppingListLine(Ingredient ingredient, String formattedName,
      double scaledAmount, String formattedCurrency, int aisle)
  {
    return STRINGS.getString("Aisle") + " " + aisle + " - "
        + new DecimalFormat("#.00").format(scaledAmount) + " "
        + ingredient.getUnitOfMeasurement().toString().toLowerCase() + " "
        + (ingredient.getDetails().isEmpty() ? "" : "(" + ingredient.getDetails() + ") ")
        + ingredient.getName() + " - " + formattedCurrency;
  }

  /**
   * Method for initializing the JFrame components
   */
  @Override
  protected void initializeComponents()
  {
    // Initialize the "Mark as Bought" button
    markAsBoughtButton = new JButton(STRINGS.getString("Mark_as_bought"));
    markAsBoughtButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        updateInventory();
      }
    });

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

    Container peoplePairing = new Container();
    peoplePairing.setLayout(new FlowLayout(FlowLayout.LEFT));
    topPanel.add(peoplePairing);

    // Add "Number of People" label and field below the button, left-aligned
    JPanel peoplePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    peoplePanel.add(new JLabel(STRINGS.getString("Number_of_People") + ":"));
    peoplePanel.add(numberOfPeopleField);
    peoplePairing.add(peoplePanel);

    peoplePairing.add(Box.createHorizontalStrut(10));

    // Add Drink Pairing
    JPanel drinkPairing = new JPanel(new FlowLayout(FlowLayout.LEFT));
    drinkPairing.add(new JLabel("Drink Pairing: "));

    String label = " ";
    if (cuisine instanceof Meal)
    {
      Meal mealCast = (Meal) cuisine;
      for (Recipe rcp : mealCast.getCuisines())
      {
        if (!label.contains(rcp.getDrinkPairing()))
        {
          label += rcp.getDrinkPairing() + " ";
        }
      }
    }
    else
    {
      Recipe recipeCast = (Recipe) cuisine;
      label += recipeCast.getDrinkPairing() + " ";
    }

    // Add the "Mark as Bought" button to the layout
    buttonPanel.add(markAsBoughtButton);
    topPanel.add(buttonPanel);

    JTextField pairingField = new JTextField(label);
    pairingField.setEditable(false);
    drinkPairing.add(pairingField);
    peoplePairing.add(drinkPairing);

    // Add components to main layout
    add(topPanel, BorderLayout.NORTH);
    add(shoppingListScrollPane, BorderLayout.CENTER);
  }

  private void updateInventory()
  {
    // Calculate the scale factor based on the new number of serves
    double scaleFactor = numServes / (double) cuisine.getNumServes();

    // This should update the inventory with scaled ingredient amounts
    if (cuisine instanceof Recipe)
    {
      List<Ingredient> ingredients = compileRecipes((Recipe) cuisine);
      for (Ingredient ingredient : ingredients)
      {
        String formattedName = ingredient.getName().toUpperCase().replace(" ", "_");
        double scaledAmount = ingredient.getIngredientAmount() * scaleFactor;

        // Get the current amount from inventory
        double currentAmount = Inventory.getAmount(formattedName);

        Unit to = ingredient.getUnitOfMeasurement();
        Unit from = Inventory.getUnit(formattedName);

        double difference;
        Double convertedInventory = 0.0;

        if (to.equals(from))
        {
          difference = scaledAmount - currentAmount;
        }else if (to.equals(Unit.INDIVIDUAL) || from.equals(Unit.INDIVIDUAL)) {
          continue;
        } else {
          convertedInventory = UnitConversion.convert(from, currentAmount, to, formattedName);
          difference = scaledAmount - convertedInventory;
        }

        // If the difference is positive, update the inventory
        if (difference > 0)
        {
          // Update the inventory with the converted amount of the ingredient
          Inventory.setUnit(formattedName, to);
          Inventory.updateAmount(formattedName, scaledAmount);
        }
      }
    }
    else if (cuisine instanceof Meal)
    {
      List<Ingredient> ingredients = compileMeal((Meal) cuisine);
      for (Ingredient ingredient : ingredients)
      {
        String formattedName = ingredient.getName().toUpperCase().replace(" ", "_");
        double scaledAmount = ingredient.getIngredientAmount() * scaleFactor;

        // Get the current amount from inventory
        double currentAmount = Inventory.getAmount(formattedName);

        Unit to = ingredient.getUnitOfMeasurement();
        Unit from = Inventory.getUnit(formattedName);

        double difference;
        Double convertedInventory = 0.0;

        if (to.equals(from))
        {
          difference = scaledAmount - currentAmount;
        }else if (to.equals(Unit.INDIVIDUAL) || from.equals(Unit.INDIVIDUAL)) {
          continue;
        } else {
          convertedInventory = UnitConversion.convert(from, currentAmount, to, formattedName);
          difference = scaledAmount - convertedInventory;
        }

        // If the difference is positive, update the inventory
        if (difference > 0)
        {
          // Update the inventory with the converted amount of the ingredient
          Inventory.setUnit(formattedName, to);
          Inventory.updateAmount(formattedName, scaledAmount);
        }
      }
    }

    // Optionally, refresh the shopping list to reflect the updated inventory
    updateShoppingListTextArea(numServes);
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
