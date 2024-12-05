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
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import utilities.IngredientFile;

/**
 * The window for adding an ingredient to the list of usable ingredients.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 2
 */
public class EditIngredientWindow extends JDialog
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale LOCALE = Locale.getDefault();
  
  private static final long serialVersionUID = 1L;
  
  private String newIngredient = ""; // going to set this to what is typed into the recipe editor
                   
  
  private JLabel nameField;
  private Double calorieInfo = null;
  private Double densityInfo = null;
  
  private JTextField calorieField;
  private JTextField densityField;

  public EditIngredientWindow()
  {
    initializeFrame();
  }

  /**
   * Puts all parts of the window together.
   */
  private void initializeFrame()
  {
    setTitle(STRINGS.getString("Edit_Ingredient"));
    setSize(400, 150);
    setLayout(new BorderLayout());
    add(createPanel());
    setModal(true);
  }

  /**
   * Creates the panel with which to add all the information to.
   */
  private JPanel createPanel()
  {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // the panel to be returned
    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // create the top panel with
                                                                     // the textfields
    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // create the bottom panel
                                                                        // with the add button

    // Create label for the name of the ingredient
    JLabel name = new JLabel(STRINGS.getString("Name") + ": ");

    // Create the textfield
    nameField = new JLabel(newIngredient);
    nameField.setPreferredSize(new Dimension(60, 20));
    nameField.setMaximumSize(new Dimension(60, 20));

    // Create the label for the calorie information
    JLabel calories = new JLabel(STRINGS.getString("Calories") + ": ");

    // Create the textfield to enter the calorie information
    calorieField = new JTextField();
    calorieField.setPreferredSize(new Dimension(60, 20));
    calorieField.setMaximumSize(new Dimension(60, 20));

    // Create the label for the density
    JLabel density = new JLabel(STRINGS.getString("Density") + ": ");

    // Create the textfield for the density
    densityField = new JTextField();
    densityField.setPreferredSize(new Dimension(60, 20));
    densityField.setMaximumSize(new Dimension(60, 20));

    // Create the button for adding the new ingredient
    JButton saveButton = new JButton(STRINGS.getString("Save"));

    // Add an actionListener to the button
    saveButton.addActionListener(new ActionListener()
    {
      public void actionPerformed(ActionEvent e)
      {

        String cals = calorieField.getText();
        String dens = densityField.getText();

        // Set calorieInformation to its correct value
        if (cals.equals(""))
        {
          calorieInfo = (double) -1;
        }
        else
        {
          try
          {
            calorieInfo = Double.parseDouble(cals);
            if (calorieInfo < 0) {
              JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
              return;
            }
          }
          catch (NumberFormatException nfe)
          {
            JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
            return;
          }
        }

        // Set densityInfo to its correct value
        if (dens.equals(""))
        {
          densityInfo = (double) -1;
        }
        else
        {
          try
          {
            densityInfo = Double.parseDouble(dens);
            if (densityInfo < 0) {
              JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number")); //**Maybe change to a different message
              return;
            }
          }
          catch (NumberFormatException nfe)
          {
            JOptionPane.showMessageDialog(null, STRINGS.getString("Must_enter_a_valid_number"));
            return;
          }
        }

        // Set the new ingredient name
        newIngredient = nameField.getText().toUpperCase(); // Make all letters upper case
        newIngredient = newIngredient.replace(" ", "_"); // turn all spaces to underscores

        // Add to the hashmap and close window
        double[] info = {calorieInfo, densityInfo};
        IngredientFile.ingredients.replace(newIngredient, info);
        dispose();
      }
    });

    // Add everything to the panel
    topPanel.add(name);
    topPanel.add(nameField);
    topPanel.add(calories);
    topPanel.add(calorieField);
    topPanel.add(density);
    topPanel.add(densityField);
    bottomPanel.add(saveButton);

    panel.add(topPanel);
    panel.add(bottomPanel);

    return panel;
  }
  
  /**
   * Sets the name field.
   * 
   * @param name the String to set it to
   */
  public void setName(String name) {
    nameField.setText(name);
  }
  
  /**
   * Sets the calorie field.
   * 
   * @param calories the value to set it to
   */
  public void setCalorieField(double calories) {
    if (calories == -1) {
      calorieField.setText("");
    } else {
      calorieField.setText(String.valueOf(calories));
    }
  }
  
  /**
   * Sets the density field.
   * 
   * @param density the value to set it to
   */
  public void setDensityField(double density) {
    if (density == -1) {
      densityField.setText("");
    } else {
      densityField.setText(String.valueOf(density));
    }
  }
}
