package gui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Set;

import javax.swing.BoxLayout;
import javax.swing.ComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utilities.GUIUtils;
import utilities.IngredientFile;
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
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;

  /**
   * All the necessary units and ingredients for the drop downs.
   */
  private String[] units = {
      "", 
      "Pinches", 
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
  
  private final String colonStr = ": ";
  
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
 // };

  private JPanel allPanel;
  private JPanel topPanel;
  private JPanel bottomPanel;

  @SuppressWarnings("rawtypes")
  private JComboBox fromDropDown;
  @SuppressWarnings("rawtypes")
  private JComboBox toDropDown;
  private JComboBox<String> ingredientDropDown;
  private JTextField textField;

  // Stored data from the drop down boxes and entered data
  private Unit fromUnit = null;
  private Unit toUnit = null;
  private String ingredient = "";
  private Double fromAmount = null;
  private JLabel output;
  

  private static UnitConverterWindow unitConverterWindow;

  /**
   * Creates an instance of the unit converter window using the Singleton pattern to insure there
   * are only one at a time.
   * 
   * @return a unit converter window
   */
  public static UnitConverterWindow createInstance()
  {
    if (unitConverterWindow == null)
    {
      unitConverterWindow = new UnitConverterWindow();
      return unitConverterWindow;
    }
    return unitConverterWindow;

  }

  /**
   * Constructor that creates the Unit Converter panel.
   */
  private UnitConverterWindow()
  {
    super(STRINGS.getString("KiLowBites_Unit_Converter"));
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
    setDefaultCloseOperation(DISPOSE_ON_CLOSE);

    add(allPanel); 
  }

  /**
   * Creates the top panel for the unit converter window.
   */
  @SuppressWarnings("unchecked")
  private Container createPanelTop()
  {
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.CENTER)); // Sets layout for the container

    JLabel from = new JLabel(
          STRINGS.getString("From_Units") + colonStr); // creates the From units J label

    fromDropDown = new JComboBox<>(units); // creates the dropdown for the from units
    fromDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    fromDropDown.setMaximumSize(new Dimension(100, 20));

    // Adding the action listener to the drop down
    fromDropDown.addActionListener(new ActionListener()
    {
      @SuppressWarnings("static-access")
      public void actionPerformed(final ActionEvent e)
      {
        fromUnit = fromUnit.contains((String) fromDropDown.getSelectedItem());
      }
    });

    JLabel to = new JLabel(
          STRINGS.getString("To_Units") + colonStr); // creates the To units J label

    toDropDown = new JComboBox<>(units); // creates the dropdown for the to units
    toDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    toDropDown.setMaximumSize(new Dimension(100, 20));

    // Adding action listener to the drop down
    toDropDown.addActionListener(new ActionListener()
    {
      @SuppressWarnings("static-access")
      public void actionPerformed(final ActionEvent e)
      {
        toUnit = toUnit.contains((String) toDropDown.getSelectedItem());
      }
    });

    JLabel ingredientLabel = new JLabel(STRINGS.getString("Ingredient") + colonStr); // creates the Ingredient J label

    ingredientDropDown = new JComboBox<String>(); // creates the dropdown for the
                                                                   // ingredients
    ingredientDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    ingredientDropDown.setMaximumSize(new Dimension(100, 20));

    // Adding action listener to the drop down
    ingredientDropDown.addActionListener(new ActionListener()
    {
      @SuppressWarnings("static-access")
      public void actionPerformed(final ActionEvent e)
      {
        ingredient = (String) ingredientDropDown.getSelectedItem();
      }
    });

    // add all aspects to the top panel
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
   * 
   * @return the bottom panel
   */
  private Container createPanelBottom()
  {
    Container bottomContainer = new Container();
    bottomContainer.setLayout(new FlowLayout(FlowLayout.LEFT)); // Sets layout for the container

    JLabel fromAmountLabel = new JLabel(STRINGS.getString("From_Amount") + colonStr); // creates the From Amount units J label

    textField = new JTextField(); // creates the text field for the from amount
    textField.setPreferredSize(new Dimension(80, 20)); // sets the size
    textField.setMaximumSize(new Dimension(80, 20));

    // add an action listener to the textField
    textField.addActionListener(new ActionListener()
    {
      public void actionPerformed(final ActionEvent e)
      {
        try
        {
          fromAmount = Double.parseDouble(textField.getText());
        }
        catch (NumberFormatException nfe)
        {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
        }
      }
    });

    JLabel toAmount = new JLabel("  " + STRINGS.getString("To_Amount") + colonStr); // creates the label for the To Amount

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
  @SuppressWarnings("static-access")
  @Override
  protected void onButtonClicked(final ActionEvent e)
  {
    String command = e.getActionCommand();

    if (command.equals("CALC"))
    {
      // If the units are converting from volume to weight
      String fromString = textField.getText();
      if (fromUnit == null || toUnit == null || fromString.equals(""))
      {
        JOptionPane.showMessageDialog(null, STRINGS.getString("Must_Fill_out_everything"));
      }
      else
      {
        if (fromUnit.getBaseName() != toUnit.getBaseName())
        {
          if (ingredient.equals(""))
          {
            JOptionPane.showMessageDialog(null,
                STRINGS.getString("Must_have_an_ingredient_to_convert_between_volume_and_weight"));
          } else if (IngredientFile.ingredients.get(ingredient.toUpperCase().replace(" ", "_"))[1] < 0) {
            JOptionPane.showMessageDialog(null,
                "Ingredient_has_no_associated_density");
          }
          else
          {
            try
            {
              fromAmount = Double.parseDouble(fromString);
            }
            catch (NumberFormatException nfe)
            {
              JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
              return;
            }
            if (fromAmount < 0)
            {
              JOptionPane.showMessageDialog(null, STRINGS.getString("From_Amount_cannot_be_a_negative_number"));
              return;
            }
            UnitConversion converter = new UnitConversion();
            double value = converter.convert(fromUnit, fromAmount, toUnit, ingredient);
            output.setText(String.format("%.2f", value));
          }
        }
        else
        {
          try
          {
            fromAmount = Double.parseDouble(fromString);
          }
          catch (NumberFormatException nfe)
          {
            JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
            return;
          }
          if (fromAmount < 0)
          {
            JOptionPane.showMessageDialog(null, 
                  STRINGS.getString("From_Amount_cannot_be_a_negative_number"));
            return;
          }
          UnitConversion converter = new UnitConversion();
          double value = converter.convert(fromUnit, fromAmount, toUnit, ingredient);
          output.setText(String.format("%.2f", value));
        }
      }
    }
    else if (command.equals("RESET"))
    {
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
  
  /**
   * Sets the ingredient drop down to the current list of ingredients.
   */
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
  
}
