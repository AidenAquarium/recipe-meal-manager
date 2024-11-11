package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URL;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import utilities.Ingredient;
import utilities.Step;
import utilities.Utensil;

/**
 * Steps Panel Used in RecipeEditor.
 * 
 * @author Aiden Aquino
 * @version 10/28/2024
 */
public class StepsPanel extends AbstractEditorPanel implements MouseListener
{
  private static final long serialVersionUID = 1L;
  
  JComboBox<String> stepsActionCombo; // Steps Action input Box
  JComboBox<String> stepsOnCombo; // Steps "On" input box
  JComboBox<String> stepsUtensilCombo; // Steps Utensil Combo
  JTextField stepsDetailsTextField; // Steps Details input field
  
  JButton stepsAddButton; // Add Button
  JButton deleteButton; // Delete Button
  JScrollPane scrollPane; // Scroll Pane with elements
  JButton moveUpButton; // Button that indicates a step to move up
  JButton moveDownButton; // Button that indicates a step to move down
  
  JList<String> itemsList;
  Vector<String> items;
  
  ArrayList<Utensil> utensils;
  ArrayList<Step> steps;
  
  /*
   * Command Strings
   */
  private final String upStr = "Up";
  private final String downStr = "Down";
  
  // Repeat Strings
  private final String detailsStr = "Details: ";
  private final String addStr = "Add";
  private final String deleteStr = "Delete";
  private final String commaStr = ", ";
  private final String spaceStr = " ";
  private final String inThe = " in the ";
  
  /**
   * Constructs a StepsPanel.
   * 
   * @param frameDimension dimension of the frame its getting added to.
   */
  public StepsPanel(final Dimension frameDimension) 
  {
    
    utensils = new ArrayList<Utensil>();
    steps = new ArrayList<Step>();
    items = new Vector<String>();
    itemsList = new JList<String>(items);
    itemsList.addMouseListener(this);
    
    // Panel Layout Stuff
    setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), "Steps"));
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    // Create the Container that has Action, On, Utensil Details fields + add button
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    add(topContainer);
    
    // Creating the Action Container
    JLabel stepsLabelTemp = new JLabel("Action: ");
    stepsActionCombo = new JComboBox<String>(); // Combo Box where the user inputs data
    populateActionCombo(stepsActionCombo);
    stepsActionCombo.setPreferredSize(new Dimension(frameDimension.width / 7,
        stepsLabelTemp.getPreferredSize().height));
    Container actionContainer = formatTextComboBox(stepsLabelTemp, stepsActionCombo);
    topContainer.add(actionContainer);
    
    // Creating the On Container
    stepsLabelTemp = new JLabel("On: ");
    stepsOnCombo = new JComboBox<String>();
    stepsOnCombo.setPreferredSize(new Dimension(frameDimension.width / 10,
        stepsLabelTemp.getPreferredSize().height));
    Container onContainer = formatTextComboBox(stepsLabelTemp, stepsOnCombo);
    topContainer.add(onContainer);
    
    // Creating the Utensil Container
    stepsLabelTemp = new JLabel("Utensil: ");
    stepsUtensilCombo = new JComboBox<String>();
    stepsUtensilCombo.setPreferredSize(new Dimension(frameDimension.width / 9,
        stepsLabelTemp.getPreferredSize().height));
    Container utensilContainer = formatTextComboBox(stepsLabelTemp, stepsUtensilCombo);
    topContainer.add(utensilContainer);
    
    // Creating the Details Container
    stepsLabelTemp = new JLabel(detailsStr);
    stepsDetailsTextField = new JTextField();
    stepsDetailsTextField.setPreferredSize(new Dimension(frameDimension.width / 12,
        stepsLabelTemp.getPreferredSize().height));
    Container ingredientDetailsContainer = formatTextInputContainer(stepsLabelTemp,  
          stepsDetailsTextField);
    topContainer.add(ingredientDetailsContainer);
    
    // Creating the Add Button
    stepsAddButton = new JButton(addStr);
    stepsAddButton.setActionCommand(addStr);
    stepsAddButton.addActionListener(this);
    
    stepsAddButton.setPreferredSize(new Dimension(frameDimension.width / 10,
          stepsLabelTemp.getPreferredSize().height));
    formatButton(stepsAddButton);
    topContainer.add(stepsAddButton);
    
    
    // Creating the Container with the scrollable interface and delete button
    Container deleteReorderContainer = new Container();
    deleteReorderContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    URL iconURL = getClass().getResource("/icons/keyboard_arrow_up_24dp_434343.png");
    ImageIcon imageIcon = new ImageIcon(iconURL);
    Image scaledImage = imageIcon.getImage().getScaledInstance(20, 20, Image.SCALE_FAST);
    ImageIcon scaledIcon = new ImageIcon(scaledImage);
    moveUpButton = new JButton(scaledIcon);
    
    iconURL = getClass().getResource("/icons/keyboard_arrow_down_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    scaledImage = imageIcon.getImage().getScaledInstance(20, 20, Image.SCALE_FAST);
    scaledIcon = new ImageIcon(scaledImage);
    moveDownButton = new JButton(scaledIcon);
    
    Container buttonsContainer = new Container();
    buttonsContainer.setLayout(new BoxLayout(buttonsContainer, BoxLayout.Y_AXIS));
    deleteReorderContainer.add(buttonsContainer);
    moveUpButton.setActionCommand(upStr);
    moveDownButton.setActionCommand(downStr);
    
    moveUpButton.addActionListener(this);
    moveDownButton.addActionListener(this);
    
    deactivateMoveButtons();
    
    formatButton(moveUpButton);
    formatButton(moveDownButton);
    moveUpButton.setPreferredSize(new Dimension(25, 25));
    moveDownButton.setPreferredSize(new Dimension(25, 25));

    buttonsContainer.add(moveUpButton);
    buttonsContainer.add(moveDownButton);
    
    deleteButton = new JButton(deleteStr); // Delete Button
    deleteButton.setActionCommand(deleteStr);
    deleteButton.addActionListener(this);
    
    scrollPane = new JScrollPane(itemsList); // Placeholder Scrollable
    scrollPane.setPreferredSize(new Dimension(frameDimension.width 
          - frameDimension.width / 3, frameDimension.height / 7));
   
    deleteReorderContainer.add(createScrollDeleteContainer(scrollPane, deleteButton));
    add(deleteReorderContainer);

  }

  /**
   * Adds an Ingredient to the combo box.
   * 
   * @param ingredient ingredient
   */
  public void addIngredient(final Ingredient ingredient) 
  {
    Utensil utensil = new Utensil(ingredient.getName(), ingredient.getDetails());
    stepsOnCombo.addItem(utensil.toString());
    utensils.add(utensil);
    stepsOnCombo.setSelectedItem(null);
    
  }
  
  /**
   * Adds an Ingredient to the combo box.
   * 
   * @param utensil utensil
   */
  public void addUtensil(final Utensil utensil) 
  {
    stepsOnCombo.addItem(utensil.toString());
    stepsUtensilCombo.addItem(utensil.toString());
    stepsUtensilCombo.setSelectedItem(null);
    stepsOnCombo.setSelectedItem(null);
    
    utensils.add(utensil);
  }
  
  /**
   * Deletes an Ingredient to the combo box.
   * 
   * @param ingredient ingredient
   */
  public void deleteIngredient(final Ingredient ingredient) 
  {
    
    Utensil parsedIngredient = new Utensil(ingredient.getName(), ingredient.getDetails());
    
    deleteUtensil(parsedIngredient.toString());
    stepsOnCombo.setSelectedItem(null);
    stepsOnCombo.updateUI();
  }
  
  /**
   * Deletes an Ingredient to the combo box.
   * 
   * @param utensil utensil
   */
  public void deleteUtensil(final String utensil)
  {
    stepsUtensilCombo.removeItem(utensil);
    stepsOnCombo.removeItem(utensil);
    stepsUtensilCombo.updateUI();
  }
  
  private void populateActionCombo(final JComboBox<String> actionCombo) 
  {
    String[] actionStuff = {"put", "saute", "melt", "simer", "heat", "ignite", 
        "boil", "drain", "cook", "bake", "dip"};
    for (String currStr : actionStuff) 
    {
      actionCombo.addItem(currStr);
    }
    actionCombo.setSelectedItem(null);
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
    }
    
    stepsActionCombo.setSelectedItem(null);
    stepsOnCombo.setSelectedItem(null); 
    stepsUtensilCombo.setSelectedItem(null);
    stepsDetailsTextField.setText(null);
    deactivateMoveButtons();
  }
  
  @Override
  public void reset()
  {
    reset(false);
  }

  
  private boolean checkInvalid() 
  {
    String invalid = "";
    
    if (stepsActionCombo.getSelectedItem() == null) 
      invalid += "Action Value";

    if (stepsOnCombo.getSelectedItem() == null)
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += "On Value";
    }
    
    if (stepsUtensilCombo.getSelectedItem() == null) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += "Utensil Value";
    }
    
    if (invalid.length() != 0) 
    {
      JOptionPane.showMessageDialog(this, "Please Input a valid: " + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }
  
  @Override
  public void actionPerformed(final ActionEvent e)
  {
    String command = e.getActionCommand();
    if (command.equals(addStr)) 
    {
      stepsAdd();
    } else if (command.equals(deleteStr)) 
    {
      // Delete Item
      deleteItems();
    } else if (command.equals(upStr)) 
    {
      moveStepsUp();
    }  else if (command.equals(downStr)) 
    {
      moveStepsDown();
    }
  }
  
  private void moveStepsUp() 
  {
    int[] indices = itemsList.getSelectedIndices();
    
    for (int i = 0; i < indices.length; i++) 
    {
      String currStep = items.get(indices[i]);
      items.remove(indices[i]);
      items.add(indices[i] - 1, currStep);
      indices[i]--;
    }
    
    itemsList.setSelectedIndices(indices);
    updateMoveButtons();
    itemsList.updateUI();
  }
  
  private void moveStepsDown() 
  {
    int[] indices = itemsList.getSelectedIndices();
    
    for (int i = 0; i < indices.length; i++) 
    {
      String currStep = items.get(indices[i]);
      items.remove(indices[i]);
      items.add(indices[i] + 1, currStep);
      indices[i]++;
    }
    
    itemsList.setSelectedIndices(indices);
    updateMoveButtons();
    itemsList.updateUI();
  }

  private void stepsAdd()
  {
    // Checks if all needed fields have a value
    if (checkInvalid())
      return;
    
    Utensil sourceUtensil = null;
    Utensil destinationUtensil = null;
    String action = (String) stepsActionCombo.getSelectedItem();
    String details = (String) stepsDetailsTextField.getText();
    
    /*
     * Get the destination utensil and source utensil.
     */
    for (Utensil currUtensil : utensils) 
    {
      if (stepsOnCombo.getSelectedItem().equals(currUtensil.toString()))
      {
        sourceUtensil = currUtensil;
      }
      
      if (stepsUtensilCombo.getSelectedItem().equals(currUtensil.toString())) 
      {
        destinationUtensil = currUtensil;
      }
    }
    
    /*
     * Format the string based on if the source and destination utensil are the same or not.
     */
    String stepsStr = "";
    String contents = " the contents of ";
    if (sourceUtensil.toString().equals(destinationUtensil.toString())) 
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + details;
    } else 
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + inThe
          + destinationUtensil.toString() + spaceStr + details;
    }
    
    if (items.contains(stepsStr))
    {
      JOptionPane.showMessageDialog(this, "Item Already Inserted");
      return;
    }
    
    // Add Item
    addItem(sourceUtensil, destinationUtensil, action, details);
  }

  /**
   * Adds an item to steps panel.
   * 
   * @param sourceUtensil
   * @param destinationUtensil
   * @param action
   * @param details
   */
  public void addItem(final Utensil sourceUtensil, final Utensil destinationUtensil,
      final String action, final String details)
  { 
    
    String contents = " the contents of the ";    
    String stepsStr = "";
    
    if (testInvalid())
      return;
    
    if (sourceUtensil.toString().equals(destinationUtensil.toString())) 
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + details;
    } else 
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + inThe
          + destinationUtensil.toString() + spaceStr + details;
    }
    
    Step addedStep = new Step(sourceUtensil, destinationUtensil, action,
        details, steps.size() + 1); 
    
    if (items.contains(stepsStr))
    {
      JOptionPane.showMessageDialog(this, "Item already Inserted.");
      return;
    }
    
    steps.add(addedStep);
    items.add(stepsStr);
    itemsList.setSelectedValue(null, getFocusTraversalKeysEnabled());
    reset();
    itemsList.updateUI();
  }
  
  /**
   * Deletes the items at the selected indices.
   */
  private void deleteItems()
  {
    int[] indices = itemsList.getSelectedIndices();
    
    // Prompt the user if there are no selected indices
    if (indices.length == 0 || items.size() == 0)
    {
      JOptionPane.showMessageDialog(this, "No Selected Items to Delete.");
      return;
    }
    
    // Remove the elements
    for (int i = indices.length - 1; i >= 0; i--) 
    {
      items.remove(indices[i]);
      steps.remove(indices[i]);
    }
    
    // Change the selected index and update UI
    itemsList.setSelectedIndex(0);
    itemsList.updateUI();
    
    deactivateMoveButtons();
  }
  
  /**
   * Gets the Steps currently input in this panel.
   * 
   * @return steps array
   */
  public ArrayList<Step> getSteps() 
  {
    return steps;
  }
  
  private boolean testInvalid()
  {
    String invalid = "";
    if (stepsActionCombo.getSelectedItem() == null) 
    {
      invalid += "Action";
    }
    
    if (stepsOnCombo.getSelectedItem() == null) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += "On";
    }
    
    if (stepsUtensilCombo.getSelectedItem() == null) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += "Utensil";
    }
    
    if (invalid.length() != 0) 
    {
      JOptionPane.showMessageDialog(this, "Please Input Values in: " + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }

  @Override
  public void mouseClicked(final MouseEvent e)
  {
    updateMoveButtons();
  }

  private void updateMoveButtons()
  {
    deactivateMoveButtons();
    int[] selectedIndices = itemsList.getSelectedIndices();
    if (selectedIndices.length > 0 && selectedIndices.length != items.size()) 
    {
      for (int index : selectedIndices) 
      {
        if (index == 0) 
        {
          moveDownButton.setEnabled(true);
          return;
        }
        
        if (index == items.size() - 1) 
        {
          moveUpButton.setEnabled(true);
          return;
        }
      }
      activateMoveButtons();
    }
  }
  
  private void activateMoveButtons() 
  {
    moveUpButton.setEnabled(true);
    moveDownButton.setEnabled(true);
  }

  private void deactivateMoveButtons() 
  {
    moveUpButton.setEnabled(false);
    moveDownButton.setEnabled(false);
  }
  
  @Override
  public void mousePressed(final MouseEvent e)
  {
    return;
  }

  @Override
  public void mouseReleased(final MouseEvent e)
  {
    return;    
  }

  @Override
  public void mouseEntered(final MouseEvent e)
  {
    return; 
  }

  @Override
  public void mouseExited(final MouseEvent e)
  {
    return;
    
  }

}
