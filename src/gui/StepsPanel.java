package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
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
    stepsOnCombo.addItem(ingredient.getName());
    stepsOnCombo.setSelectedItem(null);
    
  }
  
  /**
   * Adds an Ingredient to the combo box.
   * 
   * @param utensil utensil
   */
  public void addUtensil(final Utensil utensil) 
  {
    stepsOnCombo.addItem(utensil.getName());
    stepsUtensilCombo.addItem(utensil.getName());
    stepsUtensilCombo.setSelectedItem(null);
    stepsOnCombo.setSelectedItem(null);
  }
  
  /**
   * Deletes an Ingredient to the combo box.
   * 
   * @param ingredient ingredient
   */
  public void deleteIngredient(final String ingredient) 
  {
    stepsOnCombo.removeItem(ingredient);
    stepsOnCombo.setSelectedItem(null);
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
  
  
  
  @Override
  public void reset()
  {
    stepsActionCombo.setSelectedItem(null);
    stepsOnCombo.setSelectedItem(null); 
    stepsUtensilCombo.setSelectedItem(null);
    stepsDetailsTextField.setText(null);
    
  }

  @Override
  public void export()
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void actionPerformed(final ActionEvent e)
  {
    String command = e.getActionCommand();
    if (command.equals(addStr)) 
    {
      if (testInvalid())
      {
        return;
      }
      
      String addString;
      
      String contents = " the contents of the ";
      String empty = " ";
      if (stepsOnCombo.getSelectedItem().equals(stepsUtensilCombo.getSelectedItem())) 
      {
        addString = stepsActionCombo.getSelectedItem() + contents
             + stepsUtensilCombo.getSelectedItem()
             + empty + stepsDetailsTextField.getText();
      } else 
      {
        addString = stepsActionCombo.getSelectedItem() 
            + contents + stepsOnCombo.getSelectedItem()
            + " in the " + stepsUtensilCombo.getSelectedItem()
            + empty + stepsDetailsTextField.getText();
      } 
      
      if (items.contains(addString)) 
      {
        JOptionPane.showMessageDialog(this, "Item Already Inserted");
        return;
      }
      
      items.add(addString);
      reset();
      itemsList.updateUI();
    } else if (command.equals(deleteStr)) 
    {
      deleteItems();
    }
  }
  
  private void deleteItems()
  {
    int[] indices = itemsList.getSelectedIndices();
    
    if (indices.length == 0)
    {
      JOptionPane.showMessageDialog(this, "No Selected Items to Delete.");
      return;
    }
    for (int i = indices.length - 1; i >= 0; i--) 
    {
      items.remove(i);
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
