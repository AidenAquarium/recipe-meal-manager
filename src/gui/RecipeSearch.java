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
 * Creates the search window for the recipe search.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 2
 */
public class RecipeSearch extends AbstractSearchWindow
{
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;
  
  public RecipeSearch(String path) throws IOException {
    super(path, STRINGS.getString("Search_for_a_Recipe"));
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
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_Fill_out_everything"));
          return;
        } else if (ingredientField.getText().equals("")) {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Must_Fill_out_everything"));
          return;
        } else {
          if (containsBox.getSelectedItem().equals("Yes")) {
            try
            {
              recipes = FileUtils.searchRecipe(path, ingredientField.getText(), true);
            }
            catch (IOException e1)
            {
              // TODO Auto-generated catch block
              JOptionPane.showMessageDialog(null, "Invalid directory selected");
            }
          } else {
            try
            {
              recipes = FileUtils.searchRecipe(path, ingredientField.getText(), false);
            }
            catch (IOException e1)
            {
              // TODO Auto-generated catch block
              e1.printStackTrace();
            }
          }
          if (recipes == null) {
            return;
          }
          recipesField.setText("");
          for (Cuisine recipe : recipes) {
            recipesField.append(recipe.getName() + "\n");
          }
        }
      }
    });
    
    return search;
  }
}
