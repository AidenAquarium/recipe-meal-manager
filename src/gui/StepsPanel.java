package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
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
public class StepsPanel extends AbstractEditorPanel
{
  private static final long serialVersionUID = 1L;
  
  JComboBox<String> stepsActionCombo; // Steps Action input Box
  JComboBox<String> stepsOnCombo; // Steps "On" input box
  JComboBox<String> stepsUtensilCombo; // Steps Utensil Combo
  JTextField stepsDetailsTextField; // Steps Details input field
  
  JButton stepsAddButton; // Add Button
  JButton deleteButton; // Delete Button
  JScrollPane scrollPane; // Scroll Pane with elements
 
  JList<String> itemsList;
  Vector<String> items;
  
  ArrayList<Utensil> utensils;
  ArrayList<Step> steps;
  
  // Repeat Strings
  private final String detailsStr = "Details: ";
  private final String addStr = "Add";
  private final String deleteStr = "Delete";
  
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
    deleteButton = new JButton(deleteStr); // Delete Button
    deleteButton.setActionCommand(deleteStr);
    deleteButton.addActionListener(this);
    
    scrollPane = new JScrollPane(itemsList); // Placeholder Scrollable
    scrollPane.setPreferredSize(new Dimension(frameDimension.width 
          - frameDimension.width / 3, frameDimension.height / 7));
    add(createScrollDeleteContainer(scrollPane, deleteButton));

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
  }
  
  @Override
  public void reset()
  {
    reset(false);
  }

  @Override
  public void export()
  {
    // TODO Auto-generated method stub
    
  }

  private boolean checkInvalid() 
  {
    String invalid = "";
    String commaStr = ", ";
    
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
     
      if (checkInvalid())
        return;
      
      Utensil sourceUtensil = null;
      Utensil destinationUtensil = null;
      String action = (String) stepsActionCombo.getSelectedItem();
      String details = (String) stepsDetailsTextField.getText();
      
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
      
      String stepsStr = "";
      String contents = " the contents of ";
      String spaceStr = " ";
      if (sourceUtensil.toString().equals(destinationUtensil.toString())) 
      {
        stepsStr = action + contents + sourceUtensil.toString() + spaceStr + details;
      } else 
      {
        stepsStr = action + contents + sourceUtensil.toString() + spaceStr + " in the "
            + destinationUtensil.toString() + spaceStr + details;
      }
      
      if (items.contains(stepsStr))
      {
        JOptionPane.showMessageDialog(this, "Item Already Inserted");
        return;
      }
      
      addItem(sourceUtensil, destinationUtensil, action, details);
    } else if (command.equals(deleteStr)) 
    {
      deleteItems();
    }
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
    String spaceStr = " ";
    
    String stepsStr = "";
    
    if (sourceUtensil.toString().equals(destinationUtensil.toString())) 
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + details;
    } else 
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + " in the "
          + destinationUtensil.toString() + spaceStr + details;
    }
    
    Step addedStep = new Step(sourceUtensil, destinationUtensil, action,
        details, steps.size() + 1); 
    
    if (items.contains(stepsStr))
    {
      return;
    }
    
    steps.add(addedStep);
    items.add(stepsStr);
    reset();
    itemsList.updateUI();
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
  private void deleteItems()
  {
    int[] indices = itemsList.getSelectedIndices();
    
    if (indices.length == 0 || items.size() == 0)
    {
      JOptionPane.showMessageDialog(this, "No Selected Items to Delete.");
      return;
    }
    for (int i = indices.length - 1; i >= 0; i--) 
    {
      items.remove(i);
      steps.remove(i);
    }
    
    itemsList.setSelectedIndex(0);
    itemsList.updateUI();
  }
  
  private boolean testInvalid()
  {
    String invalid = "";
    String commaStr = ", ";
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

}
