package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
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
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

import utilities.*;


/**
 * MealEditorFrame Class.
 * 
 * @author Aiden Aquino
 * @version 10/27/2024
 */
public class MealEditorFrame extends AbstractEditorFrame implements MouseListener
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  private static final long serialVersionUID = 1L;
  
  /*
   * Important GUI Elements.
   */
  private JButton deleteButton; // Delete Button
  private JTextField nameTextField; // Text Field where name is inserted
  private JButton openRecipe;
  
  /*
   * Elements List GUI elements.
   */
  private JList<String> itemsList; // Shows items
  private Vector<String> items; // Holds all the elements added to the panel
  private ArrayList<Recipe> recipes; // Holds the recipes added to the panel
  
  /*
   * Repeat Strings
   */
  private final String close = "Close";
  private final String newStr = "New";
  private final String save = "Save";
  private final String saveAs = "Save_As";
  private final String open = "Open";
  private final String delete = STRINGS.getString("Delete");
  private final String add = "Add";
  private final String noSuch = STRINGS.getString("No_Such_File_Found");
  private final String nameStr = "Name";
  private final String rcp = "rcp";
  private final String mel = "mel";
  private final String mealFiles = ".mel";
  private final String colonStr = ": "; 
  private final String dot = ".";
  
  private final String openRecipeCommand = "openRecipe";
  
  /**
   * Ctor.
   * 
   */
  public MealEditorFrame() 
  {
    super(); // Call "Base Functionality"
    setTitle(STRINGS.getString("KiLowBites_Meal_Editor"));

    // Instantiate element GUI elements
    recipes = new ArrayList<Recipe>();
    items = new Vector<String>();
    itemsList = new JList<String>(items);
    itemsList.addMouseListener(this);
    
    Container centerContainer = new Container();
    centerContainer.setLayout(new BoxLayout(centerContainer, BoxLayout.Y_AXIS));
    allContainer.add(centerContainer, BorderLayout.CENTER);
    centerContainer.add(Box.createVerticalGlue());
    
    // Create name container
    JLabel nameLabel = new JLabel(STRINGS.getString(nameStr) + colonStr);
    nameTextField = new JTextField();
    nameTextField.setPreferredSize(new Dimension(300, nameLabel.getPreferredSize().height));
    nameTextField.addKeyListener(this);
    Container nameContainer = formatTextInputContainer(nameLabel, nameTextField);
    centerContainer.add(nameContainer);
    
   
    // Create Recipe Elements Border that holds all the corresponding GUI elements
    JPanel recipeBorder = new JPanel();
    recipeBorder.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
    centerContainer.add(recipeBorder);
    
    // Create recipe container
    Container recipeContainer = createRecipeContainer();
    recipeBorder.add(recipeContainer);

    // allContainer sides formatting
    allContainer.add(Box.createHorizontalStrut(10), BorderLayout.WEST);
    allContainer.add(Box.createHorizontalStrut(10), BorderLayout.EAST);
    allContainer.add(Box.createVerticalStrut(10), BorderLayout.SOUTH);
 
    
    // Sets the minimum size of MealFrameEditor
    setMinimumSize(new Dimension(recipeBorder.getPreferredSize().width
        + deleteButton.getPreferredSize().width, allContainer.getPreferredSize().height
        + deleteButton.getPreferredSize().height * 2));
    setPreferredSize(getMinimumSize()); // Set the size of the frame
  }
  
  
  /**
   * Creates the recipe container in the meal editor.
   * 
   * @return recipe container
   */
  private Container createRecipeContainer() 
  {
    // Holds the addRecipe Button, the scrollable interface with recipes and delete button
    Container recipeContainer = new Container();
    recipeContainer.setLayout(new BoxLayout(recipeContainer, BoxLayout.Y_AXIS));
    recipeContainer.add(Box.createVerticalStrut(10));
    
    /*
     * Create + format recipe button
     */
    Container recipeButtonContainer = new Container(); // Container formats button to the left
    recipeButtonContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    JButton addRecipeButton = new JButton(STRINGS.getString("Add_Recipe")); // Add Recipe Button
    addRecipeButton.setActionCommand(add);
    addRecipeButton.addActionListener(this);
    formatButton(addRecipeButton);
    
    recipeButtonContainer.add(addRecipeButton); // Add the recipe button to it's formated container
    recipeContainer.add(recipeButtonContainer); // Add the formated button to the recipe container
    
    /*
     * Create + format the scrollable interface and the delete button
     */
    deleteButton = new JButton(delete); // Delete Button
    deleteButton.setActionCommand(delete);
    deleteButton.addActionListener(this);
    JScrollPane scrollPane = new JScrollPane(itemsList); // Placeholder Scrollable
    scrollPane.setPreferredSize(new Dimension(400, 200));
    
    
    // Creates the container that has the scrollable interface with elements and delete button
    Container scrollableDeleteContainer = createScrollDeleteContainer(scrollPane, deleteButton);
    openRecipe = new JButton("Open Recipe");
    openRecipe.setEnabled(false);
    openRecipe.setActionCommand(openRecipeCommand);
    openRecipe.addActionListener(this);
    formatButton(openRecipe);
    ((Container) scrollableDeleteContainer.getComponent(1)).add(openRecipe, 0);
    recipeContainer.add(scrollableDeleteContainer);
    
    
    return recipeContainer;
  }
  
  
  @Override
  public void reset()
  {
    items.clear();
    itemsList.updateUI();
    nameTextField.setText(null);
  }

  
  @Override
  public void saveAsDialog()
  {
    // Check to see if any of the needed fields are empty
    if (checkFieldsEmpty()) 
      return;
    
    
    // Create Dialog
    FileNameExtensionFilter filter = new FileNameExtensionFilter(mealFiles, mel);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
    fileChooser.setSelectedFile(new File(nameTextField.getText()));
    
    // Confirm a file was chosen
    int approved = fileChooser.showSaveDialog(fileChooser);
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    // Save to path
    String path = fileChooser.getCurrentDirectory().getAbsolutePath() 
          + File.separator + fileChooser.getSelectedFile().getName() + dot + mel;
    saveCurrent(path);
  }
  

  /**
   * Checks if the fields in this panel are empty and prompts if they are.
   * 
   * @return if any of the important fields are empty
   */
  private boolean checkFieldsEmpty() 
  {
    String invalid = "";
    
    if (nameTextField.getText().strip().length() == 0) 
      invalid += nameStr;
    
    if (invalid.length() != 0) 
      JOptionPane.showMessageDialog(this, 
            STRINGS.getString("Please_Input_a_Valid") + colonStr + invalid);

    return invalid.length() != 0;
  }
  
  
  /**
   * Saves the elements in the panel to the path.
   * 
   * @param path
   */
  private void saveCurrent(final String path)
  {
    // Create Recipe
    String name = nameTextField.getText();
    Meal saveMeal = new Meal(name);
    for (Recipe recipe : recipes) 
      saveMeal.addCuisine(recipe);
    
    // Save it
    try
    {
      FileUtils.save(path, saveMeal);
      deactivateButtons();
    }
    catch (IOException e)
    { }
  }

  
  @Override
  public void save()
  {
    // Create a file chooser
    FileNameExtensionFilter filter = new FileNameExtensionFilter(mealFiles, mel);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
    
    // Check to see if there is a file saved under the recipe name
    String path = fileChooser.getCurrentDirectory().getAbsolutePath() 
          + File.separator + nameTextField.getText() + dot + mel;
    try
    {
      FileUtils.read(path);
      saveCurrent(path);
    }
    // Run Save as if there isn't
    catch (IOException | ClassNotFoundException e)
    {
      saveAsDialog();
    }
  }
  
  
  @Override
  public void open()
  {
    // Create the file dialog
    FileNameExtensionFilter filter = new FileNameExtensionFilter(mealFiles, mel);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.OPEN_DIALOG);
    
    // Confirm a file was chosen
    int approved = fileChooser.showOpenDialog(fileChooser);
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    String path = fileChooser.getSelectedFile().getAbsolutePath();

    Cuisine importedMeal = null;    
    try
    {
      importedMeal = FileUtils.read(path);
    }
    catch (ClassNotFoundException | IOException e)
    {
      JOptionPane.showMessageDialog(this, noSuch);
      return;
    }
   
    Meal parsedMeal = (Meal) importedMeal;
    
    nameTextField.setText(parsedMeal.getName());
    List<Recipe> cuisines =  parsedMeal.getCuisines();
    for (Recipe recipe : cuisines) 
    {
      items.add(recipe.getName());
    }
    itemsList.updateUI();
  }
  
  /**
   * opens a file and fully resets it when added.
   */
  public void openReset() 
  {
    /**
     * File
     */
    FileNameExtensionFilter filter = new FileNameExtensionFilter(mealFiles, mel);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.OPEN_DIALOG);
    int approved = fileChooser.showOpenDialog(fileChooser);
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    String path = fileChooser.getSelectedFile().getAbsolutePath();

    Cuisine importedMeal = null;
    
    try
    {
      importedMeal = FileUtils.read(path);
    }
    catch (ClassNotFoundException | IOException e)
    {
      e.printStackTrace();
      JOptionPane.showMessageDialog(this, noSuch);
      return;
    }
    
    reset();
   
    Meal parsedMeal = (Meal) importedMeal;
    
    nameTextField.setText(parsedMeal.getName());
    List<Recipe> cuisines =  parsedMeal.getCuisines();
    for (Recipe recipe : cuisines) 
    {
      items.add(recipe.getName());
      recipes.add(recipe);
    }
    newButton.setEnabled(true);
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
      reset();
      deactivateButtons();
      newButton.setEnabled(false);
    } else if(command.equals(open)) 
    {
      openReset();
    } else if (command.equals(save)) 
    {
      save();
    } else if (command.equals(saveAs)) 
    {
      saveAsDialog();
    }
    
    if (command.equals(add)) 
    {
      add();
      itemsList.updateUI();
    } else if (command.equals(delete)) 
    {
      int[] indices = itemsList.getSelectedIndices();
      
      if (indices.length == 0 || items.size() == 0) 
      {
        JOptionPane.showMessageDialog(this, STRINGS.getString("No_Selected_Items_to_Delete"));
        return;
      }
      
      for (int index : indices) 
      {
        items.remove(index);
        recipes.remove(index);
      }
      
      activateButtons();
      itemsList.setSelectedValue(null, rootPaneCheckingEnabled);
      itemsList.updateUI();
    } else if (command.equals(openRecipeCommand)) 
    {
      openRecipe();
    }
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
  
  private void add() 
  {
    /**
     * File
     */
    FileNameExtensionFilter filter = new FileNameExtensionFilter(".rcps", rcp);
    JFileChooser fileChooser = new JFileChooser();
    fileChooser.setFileFilter(filter);
    fileChooser.setDialogType(JFileChooser.OPEN_DIALOG);
    int approved = fileChooser.showOpenDialog(fileChooser);
    if (approved != JFileChooser.APPROVE_OPTION) 
    {
      return;
    }
    
    String path = fileChooser.getSelectedFile().getAbsolutePath();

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
    
    Recipe parsedRecipe = (Recipe) importedRecipe;
    
    
    if (items.contains(parsedRecipe.getName())) 
    {
      JOptionPane.showMessageDialog(this,
            STRINGS.getString("Recipe_Already_Inserted_or_Equivalent"));
      return;
    }
    recipes.add(parsedRecipe);
    items.add(parsedRecipe.getName());
    activateButtons();
    itemsList.updateUI();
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


  @Override
  public void mouseClicked(MouseEvent e)
  {
    checkRecipeIsSelected();
  }


  @Override
  public void mousePressed(MouseEvent e)
  {

    
  }


  @Override
  public void mouseReleased(MouseEvent e)
  {
    // TODO Auto-generated method stub
    
  }


  @Override
  public void mouseEntered(MouseEvent e)
  {
    checkRecipeIsSelected();
    
  }


  @Override
  public void mouseExited(MouseEvent e)
  {
    // TODO Auto-generated method stub
    
  }
  
  private void checkRecipeIsSelected() 
  {
    if (items.size() > 0 && itemsList.getSelectedIndex() != -1)
    {
      openRecipe.setEnabled(true);
    } else 
    {
      openRecipe.setEnabled(false);
    }
  }
}
