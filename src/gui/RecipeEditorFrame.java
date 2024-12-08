package gui;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JFileChooser;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

import utilities.Cuisine;
import utilities.FileUtils;
import utilities.Ingredient;
import utilities.Recipe;
import utilities.Step;
import utilities.Substitution;
import utilities.Utensil;

/**
 * RecipeEditorFrame Class.
 * 
 * @author Aiden Aquino
 * @version 10/27/2024
 */
public class RecipeEditorFrame extends AbstractEditorFrame
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  private static final long serialVersionUID = 1L;
  
  /*
   * Panels
   */
  private UtensilsPanel utensilsPanel;
  private IngredientPanel ingredientPanel;
  private StepsPanel stepsPanel;
  
  /*
   * Important GUI elements
   */
  private JTextField recipeNameTextField; // Where the user inputs the recipe name
  // Where the user inputs the number of people recipe is serving
  private JTextField recipeServesTextField;
  private JTextField recipeDrinkPairingField; // Where the Drink Pairing is saved

  
  /*
   * Command Strings
   */
  private final String close = "Close";
  private final String newStr = "New";
  private final String save = "Save";
  private final String saveAs = "Save_As";
  private final String open = "Open";
  private final String nameStr = STRINGS.getString("Name");
  private final String pairing = "Pairing";

  
  /*
   * Repeat Strings
   */
  private final String dot = ".";
  private final String rcp = "rcp";
  private final String colonStr = ": ";
  private final String noSuch = STRINGS.getString("No_Such_File_Found");
  
  /*
   * Save State
   */
  private boolean saved = false;
  
  /**
   * Constructs a recipe editor frame.
   */
  public RecipeEditorFrame() 
  {
    super();
    
    setTitle(STRINGS.getString("KiLowBites_Recipe_Editor"));

    // Formatting all of the center elements.
    setPreferredSize(new Dimension(850, 900));
    setMinimumSize(getPreferredSize());
    Container centerContainer = new Container();
    centerContainer.setLayout(new BoxLayout(centerContainer, BoxLayout.Y_AXIS));
    allContainer.add(centerContainer, BorderLayout.CENTER);
    centerContainer.add(Box.createVerticalGlue());
    
    
    // Create Recipe Info Container
    Container recipeInfoContainer = createRecipeInfoContainer();
    centerContainer.add(recipeInfoContainer);
    
    // Create Utensils Panel
    utensilsPanel = new UtensilsPanel(getPreferredSize(), this);
    centerContainer.add(utensilsPanel);
    
    
    // Create Ingredients Panel
    ingredientPanel = new IngredientPanel(getPreferredSize(), this);
    centerContainer.add(ingredientPanel);
    
    
    // Creates Steps Panel
    stepsPanel = new StepsPanel(getPreferredSize(), this);
    centerContainer.add(stepsPanel);

    // allContainer sides formatting
    allContainer.add(Box.createHorizontalStrut(10), BorderLayout.WEST);
    allContainer.add(Box.createHorizontalStrut(10), BorderLayout.EAST);
    allContainer.add(Box.createVerticalStrut(10), BorderLayout.SOUTH);
  }
  
  private Container createDrinkPairingContainer() 
  {
    Container returnContainer = new Container();
    returnContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    // Drink Pairing Text Fields
    JLabel recipeNameLabel = new JLabel("Drink Pairing" + colonStr); // Recipe Name Label
    recipeDrinkPairingField = new JTextField(); // Field where user inputs recipe name label
    recipeDrinkPairingField.setEditable(false);
    recipeDrinkPairingField.setPreferredSize(new Dimension(getPreferredSize().width/10,
          recipeNameLabel.getPreferredSize().height)); // Set the size of the text field
    returnContainer.add(formatTextInputContainer(recipeNameLabel, recipeDrinkPairingField));
    
    JButton changePairingButton = new JButton("Change Pairing");
    changePairingButton.setPreferredSize(new Dimension(getPreferredSize().width/6,
        recipeNameLabel.getPreferredSize().height));
    formatButton(changePairingButton);
    returnContainer.add(changePairingButton);
    changePairingButton.setActionCommand(pairing);
    changePairingButton.addActionListener(this);
    
    return returnContainer;
  }

  private Container createRecipeInfoContainer()
  {
    /*
     * Create Container that has "Name:" and "Serves:" + their Fields
     */
    Container recipeInfoContainer = new Container();
    recipeInfoContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    // Recipe Name Container
    JLabel recipeNameLabel = new JLabel(nameStr + colonStr); // Recipe Name Label
    recipeNameTextField = new JTextField(); // Field where user inputs recipe name label
    recipeNameTextField.setPreferredSize(new Dimension(getPreferredSize().width/4,
          recipeNameLabel.getPreferredSize().height)); // Set the size of the text field
    recipeNameTextField.addKeyListener(this);
    recipeInfoContainer.add(formatTextInputContainer(recipeNameLabel,
        recipeNameTextField)); // add the name and its field container
    
    // Recipe Serves Container
    JLabel recipeServesLabel = new JLabel(STRINGS.getString("Serves") + colonStr); 
        // Recipe Name Label
    // Field where user inputs recipe name label
    recipeServesTextField = new JTextField();
    recipeServesTextField.setPreferredSize(new Dimension(getPreferredSize().width/12,
          recipeNameLabel.getPreferredSize().height)); // Set the size of the text field
    recipeServesTextField.addKeyListener(this);
    recipeInfoContainer.add(formatTextInputContainer(recipeServesLabel,
          recipeServesTextField));
    
    Container drinkPairingContainer = createDrinkPairingContainer();
    recipeInfoContainer.add(drinkPairingContainer);
    return recipeInfoContainer;
  }
  
  @Override
  public void reset()
  {
    //Reset all elements
    utensilsPanel.reset(true);
    ingredientPanel.reset(true);
    stepsPanel.reset(true);
    
    recipeNameTextField.setText(null);
    recipeServesTextField.setText(null);
    recipeDrinkPairingField.setText(null);
  }
  
  /**
   * Checks if the fields used in this frame are filled.
   * 
   * @return whether there is an input in needed areas
   */
  private boolean checkFieldsEmpty() 
  {
    
    String invalid = "";
    
    /*
     * Name Text Field.
     */
    if (recipeNameTextField.getText().strip().length() == 0) 
    {
      invalid += nameStr;
    }

    /*
     * Recipe Serves Text Field
     */
    try 
    {
      Integer.valueOf(recipeServesTextField.getText());
    } catch (NumberFormatException e) 
    {
      if (invalid.length() != 0) 
        invalid += " " + STRINGS.getString("and_Number_the_Recipe_Serves");
      else
        invalid += STRINGS.getString("Number_that_the_Recipe_Serves");
    }
    
    
    /*
     * Prompt the user to input the fields.
     */
    if (invalid.length() != 0) 
    {
      JOptionPane.showMessageDialog(this, 
            STRINGS.getString("Please_Input_a_valid") + colonStr + invalid);
      return true;
    }
    return false;
  }
  
  @Override
  public void saveAsDialog()
  {
    /*
     * Make sure there are inputs where needed
     */
    if (checkFieldsEmpty()) 
      return;
    
    /*
     * Make the path and save.
     */
    FileNameExtensionFilter filter = new FileNameExtensionFilter("Recipe File", rcp);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
    fileChooser.setSelectedFile(new File(recipeNameTextField.getText()));
    int approved = fileChooser.showSaveDialog(fileChooser);
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    String path = fileChooser.getCurrentDirectory().getAbsolutePath() 
          + File.separator + fileChooser.getSelectedFile().getName() + dot + rcp;
    
    /*
     * Save to the path
     */
    saveCurrent(path);
  }

  /**
   * Saves the inputed values to the given path.
   * 
   * @param path path to be saved to
   */
  private void saveCurrent(final String path)
  {
    /*
     * Create Recipe.
     */
    String name = recipeNameTextField.getText();
    Integer numServes = 0;
    
    /*
     * Make sure the amount it serves is a valid number
     */
    try 
    {
      numServes = Integer.valueOf(recipeServesTextField.getText());
    } catch (NumberFormatException e) 
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("Input_the_Serving_Size"));
      return;
    }
    
    /*
     * Get all the inputed values
     */
    List<Ingredient> ingredients = getIngredientPanel().getIngredients();
    List<Utensil> utensils = getUtensilsPanel().getUtensils();
    List<Step> steps = getStepsPanel().getSteps();
    List<Recipe> recipes = getIngredientPanel().getRecipes();
    List<Substitution> substitutions = getIngredientPanel().getSubstitutions();
    
    Recipe saveRecipe = new Recipe(name, numServes, steps,
        ingredients, utensils, recipes, substitutions);
    
    saveRecipe.setDrinkPairing(recipeDrinkPairingField.getText());

    
    /*
     * Save
     */
    try
    {
      FileUtils.save(path, saveRecipe);
      deactivateButtons();
    }
    catch (IOException e)
    {
      // Shouldnt happen
      e.printStackTrace();
    }
  }
  
  @Override
  public void save()
  {
    /*
     * Get the file
     */
    FileNameExtensionFilter filter = new FileNameExtensionFilter(".rcp", rcp);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
    
    String path = fileChooser.getCurrentDirectory().getAbsolutePath() 
          + File.separator + recipeNameTextField.getText() + dot + rcp;
    
    /*
     * Check the path to see if there is a file
     * 
     * If there is, then save, if not then bring up the save as dialog
     */
    try
    {
      FileUtils.read(path);
      saveCurrent(path);
      deactivateButtons();
    }
    catch (IOException | ClassNotFoundException e)
    {
      saveAsDialog();
    }
    
    
  }
  
  @Override
  public void open()
  {
    
    /*
     * Get the file's path
     */
    FileNameExtensionFilter filter = new FileNameExtensionFilter(dot + rcp, rcp);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.OPEN_DIALOG);
    int approved = fileChooser.showOpenDialog(fileChooser);
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    String path = fileChooser.getSelectedFile().getAbsolutePath();

    /*
     * Import it
     */
    Cuisine importedRecipe = null;
    try
    {
      importedRecipe = FileUtils.read(path);
    }
    catch (ClassNotFoundException | IOException e)
    {
      JOptionPane.showMessageDialog(this, noSuch);
      return;
    }
    /*
     * Reset everything already in the frame
     */
    reset();
    Recipe parsedRecipe = (Recipe) importedRecipe;

    /*
     * Add the recipe in
     */
    recipeNameTextField.setText(parsedRecipe.getName());
    recipeServesTextField.setText("" + parsedRecipe.getNumServes());
    List<Step> steps = parsedRecipe.getSteps();
    for (Step step : steps) 
    {
      stepsPanel.addItem(step.getIngredientUtensil(), step.getUtensil(),
          step.getAction(), step.getDetails(), step.getTiming());
    }
    addComonalities(parsedRecipe, true);
    newButton.setEnabled(true);
  }

  /**
   * Add all the recipes into this one.
   * 
   * @param parsedRecipe
   * @param doSteps whether to include steps or not
   */
  public void addComonalities(final Recipe parsedRecipe, final boolean doSteps)
  {
    List<Ingredient> ingredients = parsedRecipe.getIngredients();
    List<Utensil> utensils = parsedRecipe.getUtensils();
    List<Recipe> recipes = parsedRecipe.getRecipes();
    List <Step> steps = parsedRecipe.getSteps();
    List<Substitution> substitutions = parsedRecipe.getSubstitutions();
    
    recipeNameTextField.setText(parsedRecipe.getName());
    recipeServesTextField.setText("" + parsedRecipe.getNumServes());
    recipeDrinkPairingField.setText(parsedRecipe.getDrinkPairing());

    
    for (int i = 0; i < ingredients.size(); i++) 
    {
      ingredientPanel.addItem(substitutions.get(i), ingredients.get(i));
    }
    
    for (Utensil utensil : utensils) 
    {
      utensilsPanel.addItem(utensil);
    }
    

    for (Recipe recipe : recipes) 
    {
      ingredientPanel.addRecipes(recipe);
    }
   
    
    if (doSteps) 
    {
      for (Step step : steps) 
      {
        stepsPanel.addItem(step.getUtensil(), 
              step.getIngredientUtensil(), step.getAction(), step.getDetails(), step.getTiming());
      }
    }
  }
  
  /**
   * Add all the recipes into this one.
   * 
   * @param parsedRecipe
   */
  public void addComonalities(final Recipe parsedRecipe)
  {
    addComonalities(parsedRecipe, false);
  }

  @Override
  public void actionPerformed(final ActionEvent e)
  {
    String command = e.getActionCommand();
    if (command.equals(close)) 
    {
      close();
    } else if (command.equals(newStr))
    {
      add();
      newButton.setEnabled(false);
    } else if(command.equals(open)) 
    {
      open();
    } else if (command.equals(save)) 
    {
      save();
    } else if (command.equals(saveAs)) 
    {
      saveAsDialog();
    }  else if (command.equals(pairing)) 
    {
      changePairing();
    }
  }
  
  /**
   * Allows the user to change the drink pairing.
   * 
   */
  public void changePairing() 
  {
    String returnStr = JOptionPane.showInputDialog(ingredientPanel, "Please Input Drink Pairing"
        + " OR Leave Blank to Set No Pairing.", null, JOptionPane.INFORMATION_MESSAGE);
    
    if (returnStr == null) 
      return;
    
    recipeDrinkPairingField.setText(returnStr);
    
    activateButtons();
  }

  /**
   * Add A Recipe into this recipe.
   */
  public void add() 
  {
    reset();
    deactivateButtons();
  }
  
  /**
   * Get utensils panel.
   * 
   * @return utensils panel
   */
  public UtensilsPanel getUtensilsPanel() 
  {
    return utensilsPanel;
  }

  /**
   * Get utensils panel.
   * 
   * @return utensils panel
   */
  public IngredientPanel getIngredientPanel() 
  {
    return ingredientPanel;
  }
  
  /**
   * Get utensils panel.
   * 
   * @return utensils panel
   */
  public StepsPanel getStepsPanel() 
  {
    return stepsPanel;
  }
  /**
   * Adds an ingredient into the editor frame.
   * 
   * @param ingredient Ingredient to be added
   */
  public void addIngredient(final Ingredient ingredient) 
  {
    getIngredientPanel().addItem(ingredient);
    if (!getIngredientPanel().getSavedState()) 
      activateButtons();
  }
  
  /**
   * Adds a utensil into the editor frame.
   * 
   * @param utensil Utensil to be added
   */
  public void addUtensil(final Utensil utensil) 
  {
    getUtensilsPanel().addItem(utensil);
    if (!getUtensilsPanel().getSavedState())
      activateButtons();
  }
  
  /**
   * Adds a Step into the editor frame.
   * 
   * @param sourceUtensil
   * @param destinationUtensil
   * @param action
   * @param details
   * @param timing
   */
  public void addStep(final Utensil sourceUtensil, final Utensil destinationUtensil,
      final String action, final String details, final int timing) 
  {
    getStepsPanel().addItem(sourceUtensil, destinationUtensil,   
        action, details, timing);
    
    if (!getStepsPanel().getSavedState())
      activateButtons();
  }

  @Override
  public void keyTyped(final KeyEvent e)
  {
    activateButtons();
  }

  @Override
  public void keyPressed(final KeyEvent e)
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void keyReleased(final KeyEvent e)
  {
    // TODO Auto-generated method stub
    
  }
}
