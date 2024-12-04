package gui;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Set;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utilities.CalorieCalculator;
import utilities.GUIUtils;
import utilities.IngredientFile;
import utilities.Unit;
import utilities.UnitTypeFile;

/**
 * A GUI that allows users to utilize the CalorieCalculator class functionality.
 */
public class CalorieCalculatorWindow extends ToolsFrame
{
  /**
   * 
   */
  private static final long serialVersionUID = 1L;
  private static CalorieCalculatorWindow calorieCalculatorWindow;
  private static String emptyCalorieOutputText = "____________";
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();

  private String[] units = {"", "Pinches", 
      "Teaspoons",
      "Tablespoons",
      "Fluid_ounce",
      "Cup",
      "Pint",
      "Quart",
      "Gallon",
      "Millileters",
      "Dram",
      "Ounce",
      "Pound",
      "Gram"};
  
//  private String[] ingredients = {"", "Alcohol",
//      "Almond",
//      "American_cheese",
//      "Apple",
//      "Apple_juice",
//      "Banana",
//      "Bean",
//      "Beef",
//      "Blackberry",
//      "Black_pepper",
//      "Bread",
//      "Broccoli",
//      "Brown_sugar",
//      "Butter",
//      "Cabbage",
//      "Carrot",
//      "Cashew",
//      "Cauliflower",
//      "Celery",
//      "Cheddar_cheese",
//      "Cherry",
//      "Chicken",
//      "Chocolate",
//      "Cinnamon",
//      "Cod",
//      "Corn",
//      "Cornflake",
//      "Cottage_cheese",
//      "Crab",
//      "Creme_de_cacao",
//      "Cucumber",
//      "Egg",
//      "Flour",
//      "Garlic",
//      "Grapefruit",
//      "Grape",
//      "Grape_juice",
//      "Green_bean",
//      "Haddock",
//      "Ham",
//      "Honey",
//      "Ice_cream",
//      "Kidney_bean",
//      "Lamb",
//      "Lemon",
//      "Lentil",
//      "Lettuce",
//      "Macaroni",
//      "Milk",
//      "Mushroom",
//      "Oil",
//      "Olive",
//      "Onion",
//      "Orange",
//      "Paprika",
//      "Pasta",
//      "Peach",
//      "Peanut",
//      "Pear",
//      "Peas",
//      "Pepper",
//      "Pineapple",
//      "Plum",
//      "Pork",
//      "Rum",
//      "Salmon",
//      "Salt",
//      "Saltine_crackers",
//      "Spaghetti",
//      "Spinach",
//      "Strawberries",
//      "Sugar",
//      "Sweet_potato",
//      "Syrup",
//      "Thyme",
//      "Tomato",
//      "Wine"
//  };
 
  // General formatting panels for the window
  private JPanel allPanel; // Will contain both the top and bottom panels
  private JPanel topPanel; // Has the ingredient drop down, unit drop down, and amount text field
  private JPanel bottomPanel; // Has the calorie display label
  
  private JComboBox<String> ingredientDropDown;
  private JComboBox<String> unitDropDown;
  private JTextField amountTextField; // To enter the "amount" value
  
  
  // Values from the dropdowns
  private String ingredient = null;
  private Unit unit = null;
  private Double amount = null;
  private JLabel calorieOutput; // The final calorie value
  
  /*
   * The constructor for the CalorieCalculatorWindow object.
   */
  private CalorieCalculatorWindow()
  {
    super(STRINGS.getString("KiLowBites_Calorie_Calculator"));
    allPanel = new JPanel();
    allPanel.setLayout(new BoxLayout(allPanel, BoxLayout.Y_AXIS));
    
    topPanel = new JPanel();
    createPanelTop(); // Format and add elements to topPanel
    allPanel.add(topPanel);
    
    bottomPanel = new JPanel();
    createPanelBottom();
    allPanel.add(bottomPanel);
    
    this.add(allPanel);
  }
  
  /**
   * The singleton pattern is used here to ensure only one CalorieCalculatorWindow can exist.
   * @return the instance of CalorieCalculatorWindow
   */
  public static CalorieCalculatorWindow createInstance()
  {
    if (calorieCalculatorWindow == null)
    {
      calorieCalculatorWindow = new CalorieCalculatorWindow();
    }
    return calorieCalculatorWindow;
  }
  
  /**
   * Formats the top panel and creates the ingredient, amount, and unit input display.
   */
  private void createPanelTop()
  {
    topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    // Create the JLabel to denote the ingredient drop-down box
    JLabel ingredientLabel = new JLabel(STRINGS.getString("Ingredient") + ":");
    
    // Create the ingredient drop-down box
    ingredientDropDown = new JComboBox<>();
    ingredientDropDown.setPreferredSize(new Dimension(100, 20));
    ingredientDropDown.setMaximumSize(new Dimension(100, 20));
    ingredientDropDown.addActionListener(new ActionListener()
    {
      public void actionPerformed(final ActionEvent e)
      {
        ingredient = (String) ingredientDropDown.getSelectedItem();
      }
    });
    
    // Create the JLabel to denote the "amount" text field
    JLabel amountLabel = new JLabel(STRINGS.getString("Amount") + ":");
    
    // Create the "amount" text field
    amountTextField = new JTextField();
    amountTextField.setPreferredSize(new Dimension(100, 20));
    amountTextField.setMaximumSize(new Dimension(100,20));
    amountTextField.addActionListener(new ActionListener()
    {
      public void actionPerformed(final ActionEvent e)
      {
        updateAmount();
      }
    });
    
    // Create the JLabel to denote the unit drop-down box
    JLabel unitLabel = new JLabel(STRINGS.getString("Units") + ":");
    
    // Create the unit drop-down box
    unitDropDown = new JComboBox<>(units);
    unitDropDown.setPreferredSize(new Dimension(100, 20));
    unitDropDown.setMaximumSize(new Dimension(100, 20));
    unitDropDown.addActionListener(new ActionListener()
    {
      public void actionPerformed(final ActionEvent e)
      {
        unit = Unit.contains((String) unitDropDown.getSelectedItem());
      }
    });
    
    // Add all elements to the top panel
    
    topPanel.add(ingredientLabel);
    topPanel.add(ingredientDropDown);
    topPanel.add(amountLabel);
    topPanel.add(amountTextField);
    topPanel.add(unitLabel);
    topPanel.add(unitDropDown);
    
    // remember i changed this from returning a container that is inside of the top panel
    // it now formats the top panel and puts all of this stuff inside of it
    // because unless im missing something, that's redundant and this should work
    
  }
  
  /**
   * Formats the bottom panel and creates the calorie output display.
   */
  private void createPanelBottom()
  {
    bottomPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    JLabel calorieLabel = new JLabel(STRINGS.getString("Calories") + ":");
    
    calorieOutput = new JLabel(emptyCalorieOutputText);
    
    bottomPanel.add(calorieLabel);
    bottomPanel.add(calorieOutput);
  }
  
  @Override
  protected void onButtonClicked(final ActionEvent e)
  {
    String command = e.getActionCommand();
    
    if (command.equals("RESET"))
    {
      ingredient = null;
      unit = null;
      amount = null;
      calorieOutput.setText(emptyCalorieOutputText);
      
      ingredientDropDown.setSelectedIndex(0);
      unitDropDown.setSelectedIndex(0);
      amountTextField.setText("");
    }
    else if (command.equals("CALC"))
    {
      updateAmount();
      if (ingredient == null || unit == null || amount == null)
      {
        JOptionPane.showMessageDialog(null, STRINGS.getString("All_fields_must_be_filled_to_calculate"));
      } else if (IngredientFile.ingredients.get(ingredient)[0] == -1) {
        
        JOptionPane.showMessageDialog(null, STRINGS.getString("Ingredient_has_no_associated_calorie_information"));
      }
      else if (amount < 0)
      {
        JOptionPane.showMessageDialog(null, STRINGS.getString("Cannot_enter_a_negative_number"));
      }
      else
      {
        try
        {
          Double calories = CalorieCalculator.getCalories(ingredient, amount, unit);
          calorieOutput.setText(calories.toString());
        }
        catch (NumberFormatException nfe)
        {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
        }
      }
    }
  }
  
  /**
   * Sets the amount variable to be the numerical content of the String in the amountTextField.
   */
  private void updateAmount()
  {
    try
    {
      amount = Double.parseDouble(amountTextField.getText());
    }
    catch (NumberFormatException nfe)
    {
      JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
      amount = null;
    }
  }
  
  public void setIngredientDropDown() {
    //Create the Ingredient list with the hashmap
    Set<String> keys = IngredientFile.ingredients.keySet(); // getting the ingredient names
    
    ingredients = new String[keys.size() + 1]; // creating the array to put in the drop down
    
    ingredients[0] = ""; // Set the first element as an empty string

    // Copy the keys into the array, starting from index 1
    int index = 1;
    for (String key : keys) 
    {
      ingredients[index++] = key;
    }
    Arrays.sort(ingredients);
    
    ingredientDropDown.removeAllItems();
    
    for (String ingredient : ingredients) {
      ingredientDropDown.addItem(ingredient);
    }
  }
  
  public void setUnitDropDowns() {
  //Create temporary array using UnitTypeFiles units
    ArrayList<String> tempList = UnitTypeFile.getUnitStrings();
    
    //Create normal array with the temporary array
    String[] newList = tempList.toArray(new String[0]);
    
    //Clear current contents unitDropDown and fill with new units
    unitDropDown.removeAllItems();
    unitDropDown.addItem("");
    for (String item : newList) {
      unitDropDown.addItem(item);
    }  
  }
}
