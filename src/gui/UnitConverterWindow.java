package gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utilities.Nutrition;
import utilities.Unit;
import utilities.UnitConversion;

/**
 * The panel for the unit converter.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 1
 */
public class UnitConverterWindow extends ToolsFrame
{
  
  private static final long serialVersionUID = 1L;
  
  /**
   * All the necessary units and ingredients for the drop downs.
   */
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
  
  private JPanel allPanel;
  private JPanel topPanel;
  private JPanel bottomPanel;
  
  private JComboBox fromDropDown;
  private JComboBox toDropDown;
  private JComboBox ingredientDropDown;
  private JTextField textField;
  
  //Stored data from the drop down boxes and entered data
  private Unit fromUnit = null;
  private Unit toUnit = null;
  private Nutrition ingredient = null;
  private Double fromAmount = null;
  private JLabel output;
  
  private static UnitConverterWindow unitConverterWindow;
  
  public static UnitConverterWindow createInstance() {
    if (unitConverterWindow == null) {
      unitConverterWindow = new UnitConverterWindow();
      return unitConverterWindow;
    }
    return unitConverterWindow;
    
  }
  
  /**
   * Constructor that creates the Unit Converter panel.
   */
  private UnitConverterWindow() {
    super("KiLowBites Unit Converter");
    allPanel = new JPanel();
    allPanel.setLayout(new BoxLayout(allPanel, BoxLayout.Y_AXIS));
    topPanel = new JPanel();
    topPanel.add(createPanelTop());
    JPanel wrapperPaneltop = new JPanel(new BorderLayout());
    wrapperPaneltop.add(topPanel, BorderLayout.WEST);
    bottomPanel = new JPanel();
    bottomPanel.add(createPanelBottom());
    JPanel wrapperPanel = new JPanel(new BorderLayout());
    wrapperPanel.add(bottomPanel, BorderLayout.WEST);
    allPanel.add(wrapperPaneltop);
    allPanel.add(wrapperPanel);
    add(allPanel);
  }
  
  /**
   * Creates the top panel for the unit converter window.
   */
  private Container createPanelTop() {
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.CENTER)); //Sets layout for the container
    
    JLabel from = new JLabel("From Units: "); // creates the From units J label
    
    fromDropDown = new JComboBox<>(units); // creates the dropdown for the from units
    fromDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    fromDropDown.setMaximumSize(new Dimension(100, 20));
    
    //Adding the action listener to the drop down
    fromDropDown.addActionListener(new ActionListener() {
      @SuppressWarnings("static-access")
      public void actionPerformed(ActionEvent e) {
        fromUnit = fromUnit.contains((String) fromDropDown.getSelectedItem());
    }
    });
    
    JLabel to = new JLabel("To Units: "); // creates the To units J label
    
    toDropDown = new JComboBox<>(units); // creates the dropdown for the to units
    toDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    toDropDown.setMaximumSize(new Dimension(100, 20));
    
    //Adding action listener to the drop down
    toDropDown.addActionListener(new ActionListener() {
      @SuppressWarnings("static-access")
      public void actionPerformed(ActionEvent e) {
        toUnit = toUnit.contains((String) toDropDown.getSelectedItem());
    }
    });
    
    JLabel ingredientLabel = new JLabel("Ingredient: "); // creates the Ingredient J label
    
    ingredientDropDown = new JComboBox<>(ingredients); // creates the dropdown for the ingredients
    ingredientDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    ingredientDropDown.setMaximumSize(new Dimension(100, 20));
    
    //Adding action listener to the drop down
    ingredientDropDown.addActionListener(new ActionListener() {
      @SuppressWarnings("static-access")
      public void actionPerformed(ActionEvent e) {
        ingredient = ingredient.contains((String) ingredientDropDown.getSelectedItem());
    }
    });
    
    //add all aspects to the top panel
    topContainer.add(from);
    topContainer.add(fromDropDown);
    topContainer.add(to);
    topContainer.add(toDropDown);
    topContainer.add(ingredientLabel);
    topContainer.add(ingredientDropDown);
    
    return topContainer;
  }
  
  /**
   * Creates the bottom panel.
   */
  private Container createPanelBottom() {
    Container bottomContainer = new Container();
    bottomContainer.setLayout(new FlowLayout(FlowLayout.LEFT)); //Sets layout for the container
    
    JLabel fromAmountLabel = new JLabel("From Amount: "); // creates the From Amount units J label
    
    textField = new JTextField(); // creates the text field for the from amount
    textField.setPreferredSize(new Dimension(80, 20)); // sets the size
    textField.setMaximumSize(new Dimension(80, 20));
    
    //add an action listener to the textField
    textField.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        try {
          fromAmount = Double.parseDouble(textField.getText());
        } catch (NumberFormatException nfe) {
          JOptionPane.showMessageDialog(null, "Must enter a valid number");
        }
      }
    });
    
    JLabel toAmount = new JLabel("  To amount: "); // creates the label for the To Amount
    
    output = new JLabel();
    output.setText("____________"); // make the initial text an underline
    
    
    bottomContainer.add(fromAmountLabel);
    bottomContainer.add(textField);
    bottomContainer.add(toAmount);
    bottomContainer.add(output);
    
    
    return bottomContainer;
    
  }
  
  /**
   * Handles the calculate button and reset button.
   */
  @Override
  protected void onButtonClicked(ActionEvent e) {
    String command = e.getActionCommand();
    
    if (command.equals("CALC")) {
      //check if any field hasn't been filled out
//      try {
//        fromAmount = Double.parseDouble(textField.getText());
//      } catch (NumberFormatException nfe ) {
//        JOptionPane.showMessageDialog(null, "Must enter a valid number");
//      }
      String fromString = textField.getText();
      if (fromUnit == null || toUnit == null || ingredient == null || fromString.equals("")) {
        JOptionPane.showMessageDialog(null, "Must Fill out everything");
      } else {
          try {
            fromAmount = Double.parseDouble(fromString);
          } catch (NumberFormatException nfe ) {
            JOptionPane.showMessageDialog(null, "Must enter a valid number");
            return;
          }
        UnitConversion converter = new UnitConversion();
        double value = converter.convert(fromUnit, fromAmount, toUnit, ingredient);
        output.setText(String.format("%.2f", value));
      }
    } else if (command.equals("RESET")) {
      fromUnit = null;
      toUnit = null;
      ingredient = null;
      fromAmount = null;
      output.setText("____________");
      fromDropDown.setSelectedIndex(0);
      toDropDown.setSelectedIndex(0);
      ingredientDropDown.setSelectedIndex(0);
      textField.setText("");
    }
  }
}
