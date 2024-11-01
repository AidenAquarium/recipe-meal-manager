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
import utilities.Unit;

/**
 * IngredientPanel used in RecipeEditorFrame.
 * 
 * @author Aiden Aquino
 * @version 10/28/2024
 */
public class IngredientPanel extends AbstractEditorPanel
{
  private static final long serialVersionUID = 1L;
  
  /*
   * Important Fields
   */
  private ArrayList<JTextField> textFields = new ArrayList<JTextField>();
  private JTextField ingredientNameTextField; // Ingredients Name input field
  private  JTextField ingredientDetailsTextField; // Ingredients Details input field
  private JTextField ingredientAmountTextField; // Ingredients Amount input field
  private JComboBox<Unit> unitsCombo; // Ingredients Amount's unit of measurement input box
  
  /*
   * UI Panel Elements
   */
  private JList<String> itemsList;
  private Vector<String> items;
  private ArrayList<Ingredient> ingredients;
  private RecipeEditorFrame recipeFrame;
  
  /*
   * Repeat Strings
   */
  private final String nameStr = "Name";
  private final String detailsStr = "Details";
  private final String amountStr = "Amount";
  private final String addStr = "Add";
  private final String deleteStr = "Delete";
  private final String spaceStr = " ";


  /**
   * Constructs an IngredientPanel.
   *
   * @param frameDimension dimensions of the frame panel is being added to
   * @param recipeFrame Frame this Panel is on
   */
  public IngredientPanel(final Dimension frameDimension, final RecipeEditorFrame recipeFrame) 
  {
    
    // Instantiating UI utilized lists
    items = new Vector<String>();    
    itemsList = new JList<String>(items);
    ingredients = new ArrayList<Ingredient>();
    this.recipeFrame = recipeFrame;
    
    // Setting Border for the Panel
    setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), "Ingredients"));
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    /*
     * Create the top text and textField container
     */
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    add(topContainer);
    
    String colonStr = ": ";
    
    // Name Field
    JLabel ingredientLabelTemp = new JLabel(nameStr + colonStr);
    ingredientNameTextField = new JTextField();
    ingredientNameTextField.setName(nameStr);
    textFields.add(ingredientNameTextField);
    Container nameContainer = formatTextInputContainer(ingredientLabelTemp,  
          ingredientNameTextField);
    topContainer.add(nameContainer);
    
    // Details Field
    ingredientLabelTemp = new JLabel(detailsStr + colonStr);
    ingredientDetailsTextField = new JTextField();
    ingredientDetailsTextField.setName(detailsStr);
    textFields.add(ingredientDetailsTextField);
    Container ingredientDetailsContainer = formatTextInputContainer(ingredientLabelTemp,  
          ingredientDetailsTextField);
    topContainer.add(ingredientDetailsContainer);
   
    // Amount Field
    ingredientLabelTemp = new JLabel(amountStr);
    ingredientAmountTextField = new JTextField();
    ingredientAmountTextField.setName(amountStr);
    textFields.add(ingredientAmountTextField);
    Container ingredientAmountContainer = formatTextInputContainer(ingredientLabelTemp,  
          ingredientAmountTextField);
    topContainer.add(ingredientAmountContainer);
    
    // Set the size of all the text fields
    for (JTextField textField : textFields) 
    {
      textField.setPreferredSize(new Dimension(frameDimension.width / 12,
          ingredientLabelTemp.getPreferredSize().height));
    }
    
    // Units Combo Box
    ingredientLabelTemp = new JLabel("Units");
    unitsCombo = new JComboBox<Unit>();
    populateUnitComboBox(unitsCombo);
    unitsCombo.setPreferredSize(new Dimension(frameDimension.width / 7,
        ingredientLabelTemp.getPreferredSize().height));
    Container unitContainer = formatTextComboBox(ingredientLabelTemp, unitsCombo);
    topContainer.add(unitContainer);
    
    // Add Button
    JButton ingredientsAddButton = new JButton(addStr);
    ingredientsAddButton.setPreferredSize(new Dimension(frameDimension.width / 10,
          ingredientLabelTemp.getPreferredSize().height));
    ingredientsAddButton.setActionCommand(addStr);
    ingredientsAddButton.addActionListener(this);
    formatButton(ingredientsAddButton);
    topContainer.add(ingredientsAddButton);
    
    /*
     * Creating the container with the elements list and the delete button
     */
    JButton deleteButton = new JButton(deleteStr); // Delete Button
    deleteButton.setActionCommand(deleteStr);
    deleteButton.addActionListener(this);
    JScrollPane scrollPane = new JScrollPane(itemsList);  
    scrollPane.setPreferredSize(new Dimension(frameDimension.width 
          - frameDimension.width / 3, frameDimension.height / 7));
    add(createScrollDeleteContainer(scrollPane, deleteButton));
  }
  
  /*
   * Puts the units into the JComboBox.
   * 
   * @param unitCombo Combo box to be added to
   */
  private void populateUnitComboBox(final JComboBox<Unit> unitCombo) 
  {
    unitCombo.addItem(null);
    for (Unit currUnit : Unit.values()) 
    {
      unitCombo.addItem(currUnit);
    }
  }
  
  /**
   * Get the inserted Ingredients.
   * 
   * @return an ArrayList of ingredients in the panel.
   */
  public ArrayList<Ingredient> getIngredients()
  {
    return ingredients;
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
    // Run through all the textFields and make them empty
    for (JTextField currField : textFields) 
      currField.setText(null);
    unitsCombo.setSelectedItem(null); // Makes the selected null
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
  
  /**
   * Add an Ingredient to the Ingredient Panel.
   * 
   * @param item Ingredient to be added
   */
  public void addItem(final Ingredient item) 
  {
    // Parse the ingredient to add to the JList
    String itemStr = item.toString();
    // if the lists contains the ingredient already, declare its already inserted 
    // and don't insert it
    if (items.contains(itemStr)) 
    {
      return;
    }
    
    items.add(itemStr);
    ingredients.add(item);
    reset(); // Resets the input fields
    itemsList.updateUI(); // Updates the UI
    
    // Adding to the steps panel
    recipeFrame.getStepsPanel().addIngredient(item);
  }

  @Override
  public void actionPerformed(final ActionEvent e)
  {
    String command = e.getActionCommand();
    
    if (command.equals(addStr)) 
    {
      /*
       * Adding
       */
      String name = ingredientNameTextField.getText();
      String details = ingredientDetailsTextField.getText();
      Double amount = null;
      Object unit = unitsCombo.getSelectedItem();
      
      // Check if any of the input data isn't there and prompt if needed
      if(checkInvalid(name, details, amount, unit)) return;
      
      // Parsing input values
      amount = Double.valueOf(ingredientAmountTextField.getText());
      Unit unitParse = Unit.valueOf(unitsCombo.getSelectedItem().toString());
      
      Ingredient addIngredient = new Ingredient(name, details, amount, unitParse);
      if (items.contains(addIngredient.toString())) 
      {
        JOptionPane.showMessageDialog(this, "Item already inserted.");
        return;
      }
      
      // Add the Item
      addItem(addIngredient);
     
    } else if (e.getActionCommand().equals(deleteStr)) 
    {      
      /*
       * Deleting
       */
      deleteItems();
    }
  }

  private void deleteItems()
  {
    // Selected Indices
    int[] indices = itemsList.getSelectedIndices();
    
    // if there are none selected, tell the user to select items and dont delete
    if (indices.length == 0 || items.size() == 0)
    {
      JOptionPane.showMessageDialog(this, "No Selected Items to Delete.");
      return;
    }
    
    // Run through all the indices and remove the items from steps and from this Panel
    for (int i = indices.length - 1; i >= 0; i--) 
    {
      recipeFrame.getStepsPanel().deleteIngredient(ingredients.get(i));
      ingredients.remove(i);
      items.remove(i);
    }
    
    // Set the selected index to 0 for cleanliness
    itemsList.setSelectedIndex(0);
    itemsList.updateUI();
  }

  /**
   * Returns whether the item is invalid or not.
   * 
   * @param name Name of Ingredient
   * @param details Details
   * @param amount Amount
   * @param unit Unit
   * @return Whether the item is invalid or not
   */
  private boolean checkInvalid(final String name, final String details, 
        final Double amount, final Object unit)
  {
    String invalid = "";
    String commaStr = ", ";
    
    if (name.length() == 0) 
      invalid += nameStr;
    
    if (details.length() == 0) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += detailsStr;
    }
    
    if (unit == null) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += "Unit";
    }
   
    try 
    {
      Double.valueOf(ingredientAmountTextField.getText());
    } catch (NumberFormatException nfe) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      
      invalid += "Amount (Must be a decimal number)";
    }
    
    if (invalid.length() != 0) 
    {
      JOptionPane.showMessageDialog(this, "Please Input a valid: " + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }
  
}
