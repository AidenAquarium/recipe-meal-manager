package gui;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utilities.CalorieCalculator;
import utilities.Nutrition;
import utilities.Unit;

public class CalorieCalculatorWindow extends ToolsFrame
{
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
  
  private String[] ingredients = {"", "Alcohol",
      "Almond",
      "American_cheese",
      "Apple",
      "Apple_juice",
      "Banana",
      "Bean",
      "Beef",
      "Blackberry",
      "Black_pepper",
      "Bread",
      "Broccoli",
      "Brown_sugar",
      "Butter",
      "Cabbage",
      "Carrot",
      "Cashew",
      "Cauliflower",
      "Celery",
      "Cheddar_cheese",
      "Cherry",
      "Chicken",
      "Chocolate",
      "Cinnamon",
      "Cod",
      "Corn",
      "Cornflake",
      "Cottage_cheese",
      "Crab",
      "Creme_de_cacao",
      "Cucumber",
      "Egg",
      "Flour",
      "Garlic",
      "Grapefruit",
      "Grape",
      "Grape_juice",
      "Green_bean",
      "Haddock",
      "Ham",
      "Honey",
      "Ice_cream",
      "Kidney_bean",
      "Lamb",
      "Lemon",
      "Lentil",
      "Lettuce",
      "Macaroni",
      "Milk",
      "Mushroom",
      "Oil",
      "Olive",
      "Onion",
      "Orange",
      "Paprika",
      "Pasta",
      "Peach",
      "Peanut",
      "Pear",
      "Peas",
      "Pepper",
      "Pineapple",
      "Plum",
      "Pork",
      "Rum",
      "Salmon",
      "Salt",
      "Saltine_crackers",
      "Spaghetti",
      "Spinach",
      "Strawberries",
      "Sugar",
      "Sweet_potato",
      "Syrup",
      "Thyme",
      "Tomato",
      "Wine"
  };
  
  // General formatting panels for the window
  private JPanel allPanel; // Will contain both the top and bottom panels
  private JPanel topPanel; // Has the ingredient drop down, unit drop down, and amount text field
  private JPanel bottomPanel; // Has the calorie display label
  
  private JComboBox<String> ingredientDropDown;
  private JComboBox<String> unitDropDown;
  private JTextField amountTextField; // To enter the "amount" value
  
  
  // Values from the dropdowns
  private Nutrition ingredient = null;
  private Unit unit = null;
  private Double amount = null;
  private JLabel calorieOutput; // The final calorie value
  
  // The singleton pattern is used here to ensure only one CalorieCalculatorWindow can exist
  private static CalorieCalculatorWindow calorieCalculatorWindow;
  
  public static CalorieCalculatorWindow createInstance()
  {
    if (calorieCalculatorWindow == null)
    {
      calorieCalculatorWindow = new CalorieCalculatorWindow();
    }
    return calorieCalculatorWindow;
  }
  
  /*
   * The constructor (not finished)
   */
  private CalorieCalculatorWindow()
  {
    super("KiLowBites Calorie Calculator");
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
   * Formats the top panel and creates the ingredient, amount, and unit input display
   */
  private void createPanelTop()
  {
    topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    // Create the JLabel to denote the ingredient drop-down box
    JLabel ingredientLabel = new JLabel("Ingredient:");
    
    // Create the ingredient drop-down box
    ingredientDropDown = new JComboBox<>(ingredients);
    ingredientDropDown.setPreferredSize(new Dimension(100, 20));
    ingredientDropDown.setMaximumSize(new Dimension(100, 20));
    ingredientDropDown.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e)
      {
        ingredient = Nutrition.contains((String) ingredientDropDown.getSelectedItem());
      }
    });
    
    // Create the JLabel to denote the "amount" text field
    JLabel amountLabel = new JLabel("Amount:");
    
    // Create the "amount" text field
    amountTextField = new JTextField();
    amountTextField.setPreferredSize(new Dimension(100, 20));
    amountTextField.setMaximumSize(new Dimension(100,20));
    amountTextField.addActionListener(new ActionListener() {
      // TODO amount is only updated if you click enter after entering a number. change this
      public void actionPerformed(ActionEvent e)
      {
        try
        {
          amount = Double.parseDouble(amountTextField.getText());
        }
        catch (NumberFormatException nfe)
        {
          JOptionPane.showMessageDialog(null, "Must enter a valid number.");
          amount = null;
        }
      }
    });
    
    // Create the JLabel to denote the unit drop-down box
    JLabel unitLabel = new JLabel("Units:");
    
    // Create the unit drop-down box
    unitDropDown = new JComboBox<>(units);
    unitDropDown.setPreferredSize(new Dimension(100, 20));
    unitDropDown.setMaximumSize(new Dimension(100, 20));
    unitDropDown.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e)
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
   * Formats the bottom panel and creates the calorie output display
   */
  private void createPanelBottom()
  {
    bottomPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    JLabel calorieLabel = new JLabel("Calories:");
    
    calorieOutput = new JLabel("____________");
    
    bottomPanel.add(calorieLabel);
    bottomPanel.add(calorieOutput);
  }
  
  @Override
  protected void onButtonClicked(ActionEvent e)
  {
    String command = e.getActionCommand();
    
    if (command.equals("RESET"))
    {
      ingredient = null;
      unit = null;
      amount = null;
      calorieOutput.setText("____________");
      
      ingredientDropDown.setSelectedIndex(0);
      unitDropDown.setSelectedIndex(0);
      amountTextField.setText("");
    }
    else if (command.equals("CALC"))
    {
      if (ingredient == null || unit == null || amount == null)
      {
        JOptionPane.showMessageDialog(null, "All fields must be filled to calculate.");
      }
      else if (amount < 0)
      {
        JOptionPane.showMessageDialog(null, "Cannot enter a negative number.");
      }
      else
      {
        try
        {
          Double calories = CalorieCalculator.getCalories(ingredient.name(), amount, unit);
          calorieOutput.setText(calories.toString());
        }
        catch (NumberFormatException nfe)
        {
          JOptionPane.showMessageDialog(null, "Must enter a valid number.");
        }
      }
    }
  }
}
