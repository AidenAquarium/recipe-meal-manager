package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import utilities.GUIUtils;
import utilities.Utensil;

/**
 * Utensils Panel used in EditorPanel.
 * 
 * @author Aiden Aquino
 * @version 10/28/2024
 */
public class UtensilsPanel extends AbstractEditorPanel
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  
  private static final long serialVersionUID = 1L;
  
  /*
   * Important GUI Elements
   */
  private JTextField utensilsNameTextField; // Where the user inputs the utensil's name
  private JTextField utensilsDetailsTextField; // Where the user inputs the utensil's details
  //ArrayList of text fields in this Panel
  private ArrayList<JTextField> textFields = new ArrayList<JTextField>(); 
  private JButton utensilsAddButton;
  private JButton deleteButton;
    
  /*
   * GUI that deals with inputed items
   */
  private JList<String> itemsList;
  private Vector<String> items;
  private ArrayList<Utensil> utensils;
  
  /*
   * Father frame
   */
  private RecipeEditorFrame frame;
  //Repeat Strings
  private final String nameStr = STRINGS.getString("Name");
  private final String detailsStr = STRINGS.getString("Details");
  private final String addStr = STRINGS.getString("Add");
  private final String deleteStr = STRINGS.getString("Delete");
  private final String space = " ";
  private final String colonStr = ": ";

  
  /*
   * Repeat Strings
   */
  private final String spaceStr = " ";
  
  /**
   * Constructs a UtensilsPanel.
   * 
   * @param frameDimensions The size of the frame its going to be added to
   * @param recipeFrame Frame that the panel is on
   */
  public UtensilsPanel(final Dimension frameDimensions, final RecipeEditorFrame recipeFrame)
  {
    this.frame = recipeFrame;
    
    utensils = new ArrayList<Utensil>();
    setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), STRINGS.getString("Utensils")));
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    
    // Name, Details, Add Button container
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    add(topContainer);
    
    textFields = new ArrayList<JTextField>();
    
    /*
     * Name
     */
    JLabel utensilsNameLabel = new JLabel(nameStr + colonStr); // Name Label
    utensilsNameTextField = new JTextField(); // Where user inputs recipe name label
    utensilsNameTextField.setPreferredSize(new Dimension(frameDimensions.width / 4,
          utensilsNameLabel.getPreferredSize().height));
    textFields.add(utensilsNameTextField);
    // Create the container with "Name: " and it's text field
    Container nameContainer = formatTextInputContainer(utensilsNameLabel, utensilsNameTextField);
    topContainer.add(nameContainer);
    
    /*
     * Details
     */
    JLabel detailsLabel = new JLabel(detailsStr + colonStr); // Name Label
    utensilsDetailsTextField = new JTextField(); // Field where user inputs recipe name label
    utensilsDetailsTextField.setPreferredSize(new Dimension(frameDimensions.width / 4, 
          utensilsNameLabel.getPreferredSize().height));
    textFields.add(utensilsDetailsTextField);
    
    // Container that holds "Details: " and it's text field
    Container detailsContainer = formatTextInputContainer(detailsLabel, utensilsDetailsTextField);
    topContainer.add(detailsContainer);
    
    /*
     * Add Button
     */
    utensilsAddButton = new JButton(addStr);
    utensilsAddButton.setPreferredSize(new Dimension(frameDimensions.width / 10,
          detailsLabel.getPreferredSize().height));
    
    utensilsAddButton.setActionCommand(addStr);
    utensilsAddButton.addActionListener(this);
    
    formatButton(utensilsAddButton);
    topContainer.add(utensilsAddButton);
    
    /*
     * Scrollable elements panel + delete button
     */
    deleteButton = new JButton(deleteStr); // Delete Button
    deleteButton.addActionListener(this);
    deleteButton.setActionCommand(deleteStr);
    
    items = new Vector<String>();
    itemsList = new JList<String>(items);
    
    
    JScrollPane scrollPane = new JScrollPane(itemsList); // Placeholder Scrollable
    scrollPane.setPreferredSize(new Dimension(frameDimensions.width 
          - frameDimensions.width / 3, frameDimensions.height / 7));
    
    
    add(createScrollDeleteContainer(scrollPane, deleteButton));
  }
  
  /**
   * If full is true it resets everything, if full is false, it resets only the text fields.
   * 
   * @param full whether it wants a full reset or not.
   */
  public void reset(final boolean full) 
  {
    if (full)
    {
      items.clear();
      itemsList.updateUI();
      utensils.clear();
    }

    for(JTextField currField : textFields) 
    {
      currField.setText(null);
    }
  }
  
  @Override
  public void reset()
  {
    reset(false);
  }

  
  @Override
  public void actionPerformed(final ActionEvent e)
  {
    String command = e.getActionCommand();
    if (command.equals(addStr)) 
    {
      String name = utensilsNameTextField.getText();
      String details = utensilsDetailsTextField.getText();
      
      boolean testInvalid = testInvalid();
      if (testInvalid)
        return;
      
      if (items.contains(details + spaceStr + name)) 
      {
        JOptionPane.showMessageDialog(this, STRINGS.getString("Item_Already_Inserted"));
        return;
      }
      
      frame.addUtensil(new Utensil(name, details));
    } else if (command.equals(deleteStr)) 
    {
      deleteItems();
    }
  }
  
  /**
   * Deletes selected Items.
   */
  private void deleteItems()
  {
    // Get indices
    int[] indices = itemsList.getSelectedIndices();
    
    // If there aren't any selected, prompt them to choose an item
    if (indices.length == 0 || items.size() == 0)
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("No_Selected_Items_to_Delete"));
      return;
    }
    
    // Run through the indices and delete them
    for (int i = indices.length - 1; i >= 0; i--) 
    {
      frame.getStepsPanel().deleteUtensil(utensils.get(indices[i]).toString());
      utensils.remove(indices[i]);
      items.remove(indices[i]);
    }
    
    // Set the selected to the first for cleanliness and update UI
    itemsList.setSelectedIndex(0);
    itemsList.updateUI();
    
    frame.activateButtons();
    setSavedState(false);
  }
  
  /**
   * Adds an item into this panel.
   * 
   * @param utensil
   */
  public void addItem(final Utensil utensil) 
  { 
    
    utensils.add(utensil);
    utensils.sort(null);
    frame.getStepsPanel().addUtensil(utensil);
    reset();
    
    items.clear();
    for (Utensil tempUtensil: utensils)
    {
      String utensilString = tempUtensil.getDetails() + spaceStr + tempUtensil.getName();
      
      items.add(utensilString);
    }
    itemsList.updateUI();
    
    setSavedState(false);
  }

  /**
   * Get the utensils in this panel.
   * 
   * @return An arraylist with the utensils inputed into this panel
   */
  public ArrayList<Utensil> getUtensils() 
  {
    return utensils; 
  }
  
  /**
   * Ensures all of the fields with mandatory inputs have them.
   * 
   * If it does not, it prompts the user
   * 
   * @return Whether the panel is invalid or not
   */
  private boolean testInvalid() 
  {
    String invalid = "";
    
    if (utensilsNameTextField.getText().length() == 0)
    {
      invalid += nameStr;
    }
    
    if (invalid.length() != 0) 
    {
      JOptionPane.showMessageDialog(this, 
            STRINGS.getString("Please_Input_a_valid") + colonStr + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }
}
