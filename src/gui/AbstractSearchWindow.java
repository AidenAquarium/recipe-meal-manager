package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import utilities.FileUtils;
import utilities.Recipe;

/**
 * Creates the general window for the recipe search window and the meal search window.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 2
 */
public abstract class AbstractSearchWindow extends JFrame
{
  
  private static final long serialVersionUID = 1L;
  
  protected String path;
  protected List<Recipe> recipes;
  protected JTextArea recipesField;
  protected JTextField ingredientField;
  protected JComboBox<String> containsBox;
  
  /**
   * Basic public constructor.
   * 
   * @param path the path to the directory
   * @param title the title of the window
   * @throws IOException 
   */
  public AbstractSearchWindow(final String path, final String title) throws IOException {
    this.path = path;
    intializeFrame(path, title);
  }
  
  /**
   * Where the window is put together.
   * 
   * @param path the path to the directory
   * @param title the title of the window
   * @throws IOException 
   */
  private void intializeFrame(final String path, final String title) throws IOException {
    setTitle(title);
    setLayout(new BorderLayout());
    JPanel allPanel = new JPanel();
    allPanel.setLayout(new BoxLayout(allPanel, BoxLayout.Y_AXIS));
    allPanel.add(createTopPanel());
    allPanel.add(createBottomPanel());
    setSize(500, 400);
    add(allPanel);
  }
  
  /**
   * Creates the top panel for the search window.
   * 
   * @return the top panel
   */
  private JPanel createTopPanel() throws IOException {
    
    //Create the top panel
    JPanel topPanel = new JPanel();
    topPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
    
    //Create the label for the ingredient to check for
    JLabel ingredientLabel = new JLabel("Ingredient: ");
    
    //Create the text field for the ingredient
    ingredientField = new JTextField();
    ingredientField.setPreferredSize(new Dimension(80, 30));
    ingredientField.setMaximumSize(new Dimension(80, 30));
    
    //Create the label for the contains or not contains field
    JLabel containsLabel = new JLabel("Contains?: ");
    
    //Create the dropdown for the contains or not contains field
    containsBox = new JComboBox<String>();
    containsBox.addItem("");
    containsBox.addItem("Yes");
    containsBox.addItem("No");
    containsBox.setPreferredSize(new Dimension(80, 30));
    containsBox.setMaximumSize(new Dimension(80, 30));
    
<<<<<<< HEAD
    JButton search = createSearchButton();
=======
    //Create the search button
    JButton search = new JButton("Search");
    search.setPreferredSize(new Dimension(80, 30));
    search.setMaximumSize(new Dimension(80, 30));
    
    //Add action listener to the search button
    search.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        if (containsBox.getSelectedItem().equals("")) {
          JOptionPane.showMessageDialog(null, "Must fill out everything");
          return;
        } else if (ingredientField.getText().equals("")) {
          JOptionPane.showMessageDialog(null, "Must fill out everything");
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
              e1.printStackTrace();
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
          for (Recipe recipe : recipes) {
            recipesField.append(recipe.getName() + "\n");
          }
        }
      }
    });
>>>>>>> branch 'main' of https://github.com/bernstdh/f24team4e.git
    
    topPanel.add(ingredientLabel);
    topPanel.add(ingredientField);
    topPanel.add(containsLabel);
    topPanel.add(containsBox);
    topPanel.add(search);
    return topPanel;
  }
  
  private JPanel createBottomPanel() {
     //Create the bottom panel
    JPanel bottomPanel = new JPanel();
    bottomPanel.setLayout(new BorderLayout());
    bottomPanel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 50));
    
    //Create text field
    recipesField = new JTextArea();
    recipesField.setEditable(false);
    recipesField.setPreferredSize(new Dimension(200, 100));
    recipesField.setMaximumSize(new Dimension(200, 100));
    
    //Wrap in JScrollPane
    JScrollPane scrollPane = new JScrollPane(recipesField);
    //scrollPane.setHorizontalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    
    //add scrollpane to the bottom panel
    bottomPanel.add(scrollPane, BorderLayout.CENTER);
    
    //return the bottom panel
    return bottomPanel;
  }
  
  public abstract JButton createSearchButton();
  
}
