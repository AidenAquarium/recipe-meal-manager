package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.BoxLayout;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;

import utilities.Ingredient;
import utilities.IngredientFile;
import utilities.Substitution;


/**
 * The window for adding a substitute ingredient
 * 
 * @author Alston Knight
 * @version Sprint 3
 */
public class SubstitutionWindow extends JFrame
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale LOCALE = Locale.getDefault();
  
  private static final long serialVersionUID = 1L;
  
  Ingredient primary;

  public SubstitutionWindow(Substitution substitution)
  {
    initializeFrame();
  }

  /**
   * Puts all parts of the window together.
   */
  private void initializeFrame()
  {
    setTitle(STRINGS.getString("Substitution"));
    setSize(400, 150);
    setLayout(new BorderLayout());
    add(createPanel());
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

 
    panel.add(topPanel);
    panel.add(bottomPanel);

    return panel;
  }

//   public static void main(String[] args) {
//   // Create an instance of AddIngredientWindow and make it visible
//   Substitution sub = new Substitution();
//   SubstitutionWindow window = new SubstitutionWindow(sub);
//   setVisible(true);
//   }
}
