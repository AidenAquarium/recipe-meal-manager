package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utilities.IngredientFile;
import utilities.UnitTypeFile;

/**
 * The preferences window.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 3
 */
public class PreferencesWindow extends JFrame
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale LOCALE = Locale.getDefault();
  
  private static final long serialVersionUID = 1L;
  
  private JLabel unitType;
  private JComboBox<String> unitDropDown;
  private JButton select;
  private  JTextField ingredientName;
  
  /**
   * The constructor.
   */
  public PreferencesWindow() {
    setTitle(STRINGS.getString("Preferences_Window"));
    setSize(400, 120);
    setLayout(new BorderLayout());
    JPanel panel = createTopPanel();
    add(panel, BorderLayout.NORTH);
    panel = createBottomPanel();
    add(panel, BorderLayout.SOUTH);
  }
  
  /**
   * Creates the panel for the window.
   * 
   * @return the panel
   */
  private JPanel createTopPanel() {
    
    JPanel panel = new JPanel(); //create the panel
    panel.setLayout(new FlowLayout(FlowLayout.LEFT)); //set layout
    
    unitType = new JLabel(STRINGS.getString("Preferred_type_of_units") + ": "); // create JLabel 
    
    unitDropDown = new JComboBox<>(); // create unit drop down
    unitDropDown.addItem("IMPERIAL");
    unitDropDown.addItem("METRIC");
    unitDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    unitDropDown.setMaximumSize(new Dimension(100, 20));
    
    select = new JButton(STRINGS.getString("Select")); //create select button
    select.setPreferredSize(new Dimension(80, 20)); // sets the size
    select.setMaximumSize(new Dimension(80, 20));
    
    select.addActionListener(new ActionListener() { //add action listener
      public void actionPerformed(ActionEvent e) {
        UnitTypeFile.type = (String) unitDropDown.getSelectedItem();
      }
    });
    
    panel.add(unitType); //adds label and drop down and button to panel and returns the panel
    panel.add(unitDropDown);
    panel.add(select);
    return panel;
  }
  
  /**
   * Creates the bottom panel.
   * 
   * @return the bottom panel
   */
  private JPanel createBottomPanel() {
    JPanel panel = new JPanel(); //create the panel
    panel.setLayout(new FlowLayout(FlowLayout.LEFT)); //set layout
    
    JLabel addEdit = new JLabel(STRINGS.getString("Add") + "/" + STRINGS.getString("Edit_ingredient") + ": "); // create JLabel
    
    ingredientName = new JTextField(); //create text field
    ingredientName.setPreferredSize(new Dimension(100, 20)); // sets the size
    ingredientName.setMaximumSize(new Dimension(100, 20));
    
    JButton addEditButton = new JButton(STRINGS.getString("Add") + "/" + STRINGS.getString("Edit"));
    addEditButton.setPreferredSize(new Dimension(100, 20)); // sets the size
    addEditButton.setMaximumSize(new Dimension(100, 20));
    
    addEditButton.addActionListener(new ActionListener() { //add action listener
      public void actionPerformed(ActionEvent e) {
        if (ingredientName.getText().isEmpty()) {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_an_ingredient"));
          return;
        } else if (ingredientName.getText().matches(".*\\d.*")) {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Ingredient_cannot_contain_numbers"));
          return;
        }
        
        String ingredient = ingredientName.getText().toUpperCase().replace(" ", "_"); //reformat ingredient name
        
        if (IngredientFile.ingredients.containsKey(ingredient)) { //check if it exists in the hashmap or not
          EditIngredientWindow window = new EditIngredientWindow();
          window.setName(ingredient);
          window.setCalorieField(IngredientFile.ingredients.get(ingredient)[0]);
          window.setDensityField(IngredientFile.ingredients.get(ingredient)[1]);
          setIngredientName("");
          window.setVisible(true);
        } else {
          AddIngredientWindow window = new AddIngredientWindow();
          window.setName(ingredient);
          setIngredientName("");
          window.setVisible(true);
        }
      }
    });
    
    panel.add(addEdit);
    panel.add(ingredientName);
    panel.add(addEditButton);
    
    return panel;
  }
  
  /**
   * Sets the ingredient name text field.
   * 
   * @param name the String to set it to
   */
  public void setIngredientName(String name) {
    ingredientName.setText(name);
  }
  
  /**
   * Sets the drop down to either Imperial or Metric depending on what is currently selected.
   */
  public void setDropDown() {
    
    unitDropDown.removeAllItems(); // remove all current items
    
    if (UnitTypeFile.type.equals("IMPERIAL")) { //add items in correct order
      unitDropDown.addItem("IMPERIAL");
      unitDropDown.addItem("METRIC");
    } else {
      unitDropDown.addItem("METRIC");
      unitDropDown.addItem("IMPERIAL");
    }
  }
}
