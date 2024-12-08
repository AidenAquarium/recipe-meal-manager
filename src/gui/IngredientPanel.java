package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

import utilities.FileUtils;
import utilities.GUIUtils;
import utilities.Ingredient;
import utilities.IngredientFile;
import utilities.Recipe;
import utilities.Substitution;
import utilities.Unit;
import utilities.UnitTypeFile;

/**
 * IngredientPanel used in RecipeEditorFrame.
 * 
 * @author Aiden Aquino
 * @version 10/28/2024
 */
public class IngredientPanel extends AbstractEditorPanel implements MouseListener
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  
  private static final long serialVersionUID = 1L;
  
  /*
   * Important Fields
   */
  private ArrayList<JTextField> textFields = new ArrayList<JTextField>();
  private JTextField ingredientNameTextField; // Ingredients Name input field
  private JTextField ingredientDetailsTextField; // Ingredients Details input field
  private JTextField ingredientAmountTextField; // Ingredients Amount input field
  private JComboBox<Unit> unitsCombo; // Ingredients Amount's unit of measurement input box
  private JButton openRecipe;
  
  /*
   * UI Panel Elements
   */
  private JList<String> itemsList; // List that holds all elements in the GUI
  private Vector<String> items; // Elements the itemsList displays
  private ArrayList<Ingredient> ingredients; // Ingredients added to the panel
  private ArrayList<Recipe> recipes; // Recipes added into ingredients panel
  private ArrayList<Substitution> substitutions;
  private RecipeEditorFrame recipeFrame; // Frame that the panel is apart of
  
  /*
   * Repeat Strings
   */
  private final String nameStr = STRINGS.getString("Name");
  private final String detailsStr = STRINGS.getString("Details");
  private final String amountStr = STRINGS.getString("Amount");
  private final String addStr = STRINGS.getString("Add");
  private final String deleteStr = STRINGS.getString("Delete");
  private final String space = " ";
  private final String colonStr = ": ";
  private final String addRecipe = "Add Recipe";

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
    itemsList.addMouseListener(this);
    ingredients = new ArrayList<Ingredient>();
    recipes = new ArrayList<Recipe>();
    substitutions = new ArrayList<Substitution>();
    this.recipeFrame = recipeFrame;
    
    // Setting Border for the Panel
    setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), STRINGS.getString("Ingredients")));
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    /*
     * Create the top text and textField container
     */
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    add(topContainer);
        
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
    ingredientLabelTemp = new JLabel(STRINGS.getString("Units"));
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
    Container scrollableDelete = createScrollDeleteContainer(scrollPane, deleteButton);
    
    openRecipe = new JButton("Open Recipe");
    openRecipe.setPreferredSize(new Dimension(frameDimension.width / 6,
        ingredientLabelTemp.getPreferredSize().height));
    openRecipe.setActionCommand(addRecipe);
    openRecipe.addActionListener(this);
    formatButton(openRecipe);
    ((Container) scrollableDelete.getComponent(1)).add(openRecipe, 0);
    
    add(scrollableDelete);
  }
  
  
  /*
   * Populates a ComboBox with the units in the enum.
   * 
   * @param unitCombo Combo box to be added to
   */
  private void populateUnitComboBox(final JComboBox<Unit> unitCombo) 
  {
    unitCombo.removeAllItems();
    unitCombo.addItem(null);
    
    for (Unit item : UnitTypeFile.getUnitsSpecial()) {
      unitCombo.addItem(item);
    }  
    
  }
  
  
  /**
   * Get the ingredients inserted into this panel.
   * 
   * @return an ArrayList of ingredients in the panel.
   */
  public List<Ingredient> getIngredients()
  {
    return ingredients;
  }
  
  /**
   * Returns the recipes inserted into this panel.
   * 
   * @return recipes
   */
  public List<Recipe> getRecipes()
  {
    return recipes;
  }
  
  /**
   * Reset either full or just the text fields.
   * 
   * @param full Whether it wants a full reset or not.
   */
  public void reset(final boolean full) 
  {
    if (full)
    {
      items.clear();
      itemsList.updateUI();
      ingredients.clear();
      recipes.clear();
      substitutions.clear();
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
      
      // Check if the ingredient has already been inserted
      Ingredient addIngredient = new Ingredient(name, details, amount, unitParse);
      if (items.contains(addIngredient.toString())) 
      {
        JOptionPane.showMessageDialog(this, STRINGS.getString("Item_already_inserted"));
        return;
      }
      
      // Add the Item
      recipeFrame.addIngredient(addIngredient);
     
    } else if (e.getActionCommand().equals(deleteStr)) 
    {      
      /*
       * Deleting
       */
      deleteItems();
    } else if (e.getActionCommand().equals(addRecipe)) 
    {
      addRecipe();
    } else if (command.equals("newPrimary")) 
    {
      changeSub();
    }
  }
  
  private void changeSub() 
  {
    items.clear();
    
    for (Substitution sub : substitutions) 
    {      
      items.add(sub.getPrimary().toString());
    }
    
    recipeFrame.activateButtons();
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
    
    /*
     * Checks the field inputs to see if there is an invalid arg.
     */
    if (name.length() == 0) 
      invalid += nameStr;
    
   
    if (unit == null) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      invalid += STRINGS.getString("Unit");
    }
   
    try 
    {
      Double.valueOf(ingredientAmountTextField.getText());
    } catch (NumberFormatException nfe) 
    {
      if (invalid.length() != 0) 
        invalid += commaStr;
      
      invalid += STRINGS.getString("Amount_(Must_be_a_decimal_number)");
    }
    
    if (invalid.length() != 0) 
    {
      JOptionPane.showMessageDialog(this, 
            STRINGS.getString("Please_Input_a_valid") + colonStr + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }
  
  /**
   * Add an Ingredient to the Ingredient Panel.
   * 
   * @param item Ingredient to be added
   */
  public void addItem(final Ingredient item) 
  {
    // Unknown Recipe Check
    String castedStr = item.getName().toUpperCase().replace(" ", "_");
    if (!IngredientFile.ingredients.keySet().contains(castedStr)) 
    {
      int keySetLength = IngredientFile.ingredients.size();

      AddIngredientWindow ingredientWindow = new AddIngredientWindow();
      ingredientWindow.setName(item.getName());
      ingredientWindow.setVisible(true);
      
      if (keySetLength == IngredientFile.ingredients.size()) 
      {
        return;
      }
      
    }
    
    // Parse the ingredient to add to the JList
    String itemStr = item.toString();
    // if the lists contains the ingredient already, declare its already inserted 
    // and don't insert it
    if (items.contains(itemStr)) 
    {
      return;
    }
    
    items.add(itemStr);
    reset(); // Resets the input fields
    itemsList.updateUI(); // Updates the UI
    
    ingredients.add(item);
    substitutions.add(new Substitution(item));
    // Adding to the steps panel
    recipeFrame.getStepsPanel().addIngredient(item);
  }
  
  /**
   * Adds a substitution.
   * 
   * @param item
   * @param ingredient
   */
  public void addItem(final Substitution item, final Ingredient ingredient) 
  {
    // Parse the ingredient to add to the JList
    String itemStr = item.getPrimary().toString();
    // if the lists contains the ingredient already, declare its already inserted 
    // and don't insert it
    if (items.contains(itemStr)) 
    {
      return;
    }
    
    items.add(itemStr);
    reset(); // Resets the input fields
    itemsList.updateUI(); // Updates the UI
    
    substitutions.add(item);
    ingredients.add(ingredient);
    // Adding to the steps panel
    recipeFrame.getStepsPanel().addIngredient(ingredient);
  }
  
  
  private void deleteItems()
  {
    // Selected Indices
    int[] indices = itemsList.getSelectedIndices();
    
    // if there are none selected, tell the user to select items and dont delete
    if (indices.length == 0 || items.size() == 0)
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("No_Selected_Items_to_Delete"));
      return;
    }
    
    // Run through all the indices and remove the items from steps and from this Panel
    for (int i = indices.length - 1; i >= 0; i--) 
    {
//      recipeFrame.getStepsPanel().deleteIngredient(ingredients.get(indices[i]));
//      ingredients.remove(indices[i]);
      if (items.get(indices[i]).contains("(Recipe)")) 
      {
        // Find the index of the recipe
        int index = 0;
        while (index < recipes.size()) 
        {
          String recipeName = items.get(indices[i]).replace("(Recipe)", "").strip();
          if (recipes.get(index).getName().equals((recipeName))) 
          {
            recipeFrame.getStepsPanel().deleteRecipe(recipes.get(index));
            recipes.remove(index);
            break;
          }
          index++;
        }
      } else 
      {
        // Find the index of the recipe
        int index = 0;
        while (index < ingredients.size()) 
        {
          String ingredientStr = items.get(index);
          
          if (ingredients.get(index).toString().equals(ingredientStr)) 
          {
            recipeFrame.getStepsPanel().deleteIngredient(ingredients.get(index));
            ingredients.remove(index);
            substitutions.remove(index);
            break;
          }
          index++;
        }
      }
      
      items.remove(indices[i]);
    }
    

    
    // Set the selected index to 0 for cleanliness
    itemsList.setSelectedIndex(0);
    itemsList.updateUI();
    recipeFrame.activateButtons();
  }
  
  private void addRecipe() 
  {
    FileNameExtensionFilter filter = new FileNameExtensionFilter(".rcp", "rcp");
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.OPEN_DIALOG);
    int approved = fileChooser.showOpenDialog(fileChooser);
    
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    String path = fileChooser.getSelectedFile().getAbsolutePath();
    Recipe parsedRecipe = null;
    try
    {
      
      parsedRecipe = (Recipe) FileUtils.read(path);
    }
    catch (ClassNotFoundException | IOException e)
    {
      // Impossible
      e.printStackTrace();
    }
    
    addRecipes(parsedRecipe);
  }
  
  /**
   * Add a recipe into this panel.
   * 
   * @param parsedRecipe recipe to be added
   */
  public void addRecipes(final Recipe parsedRecipe)
  {
    String rcpString = parsedRecipe.getName() + " (Recipe)";
    recipes.add(parsedRecipe);
    items.add(rcpString);
    itemsList.updateUI();
    recipeFrame.activateButtons();
    recipeFrame.getStepsPanel().addRecipe(parsedRecipe);
  }
  
  /**
   * Open a recipe's recipe Editor.
   */
  public void openRecipe()
  {
    RecipeEditorFrame rep = new RecipeEditorFrame();
    
    int recipeIndex = 
          findRecipe(items.get(itemsList.getSelectedIndex()).replace("(Recipe)", "").strip());
    rep.addComonalities(recipes.get(recipeIndex), true);
    rep.setVisible(true);
    
  }
  
  private int findRecipe(final String name) 
  {
    for (int i = 0; i < recipes.size(); i++) 
    {
      if (recipes.get(i).getName().equals(name)) 
      {
        return i;
      }
    }
    return -1;
  }

  @Override
  public void mouseClicked(final MouseEvent e)
  {     
    if (e.getClickCount() >= 2) 
    {
      checkRecipeIsSelected();
    } 
  }


  @Override
  public void mousePressed(final MouseEvent e)
  { return; }


  @Override
  public void mouseReleased(final MouseEvent e)
  { return; }


  @Override
  public void mouseEntered(final MouseEvent e)
  {  return; }


  @Override
  public void mouseExited(final MouseEvent e)
  { return; }
  
  private void checkRecipeIsSelected() 
  {
    if (items.size() > 0 && itemsList.getSelectedIndex() != -1
        && items.get(itemsList.getSelectedIndex()).contains("(Recipe)"))
    {
      openRecipe();
    } else 
    {
      int index = findIngredientIndex(items.get(itemsList.getSelectedIndex()));
      System.out.println(index);
      SubstitutionWindow subWin = new SubstitutionWindow(substitutions.get(
            index), this);
      subWin.setVisible(true);
    }
  }
  
  private int findIngredientIndex(String selected) 
  {
    int currentIndex = selected.length() - 1;
    while (currentIndex >= 0 && selected.charAt(currentIndex) != ' ') 
    {
      currentIndex--;
    }
    
    String name = selected.substring(currentIndex, selected.length()).strip();
    int index = 0;
    for (Substitution sub : substitutions) 
    {
      if (sub.getPrimary().getName().contains(name)) 
      {
        return index;
      }
      
      index++;
    }
    return -1;
  }
  
  /**
   * Get the substitutions.
   * 
   * @return the subs
   */
  public List<Substitution> getSubstitutions() 
  {
    return substitutions;
  }
}
