package gui;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import utilities.Cuisine;
import utilities.FileUtils;
import utilities.Recipe;

/**
 * Creates the search window for searching for a meal.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 2
 */
public class MealSearch extends AbstractSearchWindow
{
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;
  
  public MealSearch(String path) throws IOException {
    super(path, STRINGS.getString("Search_for_a_Meal"));
  }
  
  public JButton createSearchButton() {
  //Create the search button
    JButton search = new JButton(STRINGS.getString("Search"));
    search.setPreferredSize(new Dimension(80, 30));
    search.setMaximumSize(new Dimension(80, 30));
    
    //Add action listener to the search button
    search.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        if (containsBox.getSelectedItem().equals("")) {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_fill_out_everything"));
          return;
        } else if (ingredientField.getText().equals("")) {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_fill_out_everything"));
          return;
        } else {
          if (containsBox.getSelectedItem().equals("Yes")) {
            try
            {
              recipes = FileUtils.searchMeal(path, ingredientField.getText(), true);
            }
            catch (IOException e1)
            {
              // TODO Auto-generated catch block
              e1.printStackTrace();
            }
          } else {
            try
            {
              recipes = FileUtils.searchMeal(path, ingredientField.getText(), false);
            }
            catch (IOException e1)
            {
              // TODO Auto-generated catch block
              e1.printStackTrace();
            }
          }
          recipesField.setText("");
          if (recipes == null) {
            return;
          }
          for (Cuisine meal : recipes) {
            recipesField.append(meal.getName() + "\n");
          }
        }
      }
    });
    
    return search;
  }
}
