package gui;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Arrays;
import java.util.Set;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import utilities.IngredientFile;

/**
 * Creates the GUI window for the unit conversions
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 1
 */
public abstract class ToolsFrame extends JFrame implements ActionListener
{
  
  private static final long serialVersionUID = 1L;
  
  protected String[] ingredients;
  
  public ToolsFrame(final String title) {
    initializeFrame(title);
    
//    //Create the Ingredient list with the hashmap
//    Set<String> keys = IngredientFile.ingredients.keySet(); // getting the ingredient names
//    
//    ingredients = new String[keys.size() + 1]; // creating the array to put in the drop down
//    
//    ingredients[0] = ""; // Set the first element as an empty string
//
//    // Copy the keys into the array, starting from index 1
//    int index = 1;
//    for (String key : keys) 
//    {
//      ingredients[index++] = key;
//    }
//    Arrays.sort(ingredients);
  }
  
  /**
   * Initializes the default frame for the tools.
   */
  private void initializeFrame(final String title)
  {
    setTitle(title);
    setSize(600, 250);
    //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
    
    Container menuContainer = new Container(); 
    menuContainer.setLayout(new FlowLayout(FlowLayout.LEFT)); // Needs to align left
    
    menuContainer.add(createMenuBar());
    add(menuContainer, BorderLayout.NORTH);
  }
  
  /**
   * Creates the menu bar with the two icons calculate and reset that all the tools have.
   * 
   * @return the menu bar with the two icons
   */
  private JPanel createMenuBar() 
  {
    JPanel menuBar = new JPanel(); // Panel that holds menu bar
    
    
    // Create the calculate button
    URL iconURL = getClass().getResource("/icons/calculate_24dp_5F6368.png"); // Creating icon
    ImageIcon imageIcon = new ImageIcon(iconURL);
    
    JButton button = createButton(imageIcon); // Creating button
    
    //adds action listener
    button.setActionCommand("CALC");
    button.addActionListener(this);
    
    menuBar.add(button); // adds button to menuBar
    
    
    // Create the reset button
    iconURL = getClass().getResource("/icons/restore_page_24dp_5F6368.png");
    imageIcon = new ImageIcon(iconURL);
    
    button = createButton(imageIcon); // creating button
    
    // adds action listener
    button.setActionCommand("RESET");
    button.addActionListener(this);
    
    menuBar.add(button); // adds button to menuBar
    
    return menuBar;
  }
  
  private JButton createButton(final ImageIcon icon) {
    Image scaledImage = icon.getImage().getScaledInstance(20, 20, Image.SCALE_FAST);
    ImageIcon scaledIcon = new ImageIcon(scaledImage);
    
    JButton button = new JButton(scaledIcon);
    button.setHorizontalAlignment(SwingConstants.CENTER);
    button.setVerticalAlignment(SwingConstants.CENTER);
    button.setContentAreaFilled(false);
    button.setFocusable(false);
    button.setMaximumSize(new Dimension(icon.getIconWidth() + 5,
          icon.getIconHeight() + 5));
    return button;
  }
  public abstract void setIngredientDropDown();
  
  public abstract void setUnitDropDowns();
  
  //Abstract method to handle button actions
  protected abstract void onButtonClicked(ActionEvent e);
  
  /**
   * Does the 
   */
  public void actionPerformed(ActionEvent e) {
      onButtonClicked(e); // Delegate action to subclass method
  }
  
}
