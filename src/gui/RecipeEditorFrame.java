package gui;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FilenameFilter;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * RecipeEditorFrame Class.
 * 
 * @author Aiden Aquino
 * @version 10/27/2024
 */
public class RecipeEditorFrame extends AbstractEditorFrame
{
  private static final long serialVersionUID = 1L;
  
  // Panels 
  private UtensilsPanel utensilsPanel;
  private IngredientPanel ingredientPanel;
  private StepsPanel stepsPanel;
  
  // Important GUI elements
  private JTextField recipeNameTextField; // Where the user inputs the recipe name
  
  // Where the user inputs the number of people recipe is serving
  private JTextField recipeServesTextField;
  
  private final String close = "Close";
  private final String newStr = "New";
  private final String save = "Save";
  private final String saveAs = "Save_As";
  private final String open = "Open";
  
  private final String rcp = ".rcp";
  private final String mel = ".mel";
  /**
   * Constructs a recipe editor frame.
   */
  public RecipeEditorFrame() 
  {
    super();
    
    setTitle("KiLowBites Recipe Editor");

    // Formatting all of the center elements.
    setPreferredSize(new Dimension(650, 650));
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
    stepsPanel = new StepsPanel(getPreferredSize());
    centerContainer.add(stepsPanel);

    // allContainer sides formatting
    allContainer.add(Box.createHorizontalStrut(10), BorderLayout.WEST);
    allContainer.add(Box.createHorizontalStrut(10), BorderLayout.EAST);
    allContainer.add(Box.createVerticalStrut(10), BorderLayout.SOUTH);
  }

  private Container createRecipeInfoContainer()
  {
    /*
     * Create Container that has "Name:" and "Serves:" + their Fields
     */
    Container recipeInfoContainer = new Container();
    recipeInfoContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    // Recipe Name Container
    JLabel recipeNameLabel = new JLabel("Name: "); // Recipe Name Label
    recipeNameTextField = new JTextField(); // Field where user inputs recipe name label
    recipeNameTextField.setPreferredSize(new Dimension(getPreferredSize().width/2,
          recipeNameLabel.getPreferredSize().height)); // Set the size of the text field
    recipeInfoContainer.add(formatTextInputContainer(recipeNameLabel,
        recipeNameTextField)); // add the name and its field container
    
    // Recipe Serves Container
    JLabel recipeServesLabel = new JLabel("Serves: "); // Recipe Name Label
    // Field where user inputs recipe name label
    recipeServesTextField = new JTextField();
    recipeServesTextField.setPreferredSize(new Dimension(getPreferredSize().width/12,
          recipeNameLabel.getPreferredSize().height)); // Set the size of the text field
    recipeInfoContainer.add(formatTextInputContainer(recipeServesLabel,
          recipeServesTextField));
    
    return recipeInfoContainer;
  }
  
  @Override
  public void reset()
  {
    utensilsPanel.reset();
    ingredientPanel.reset();
    stepsPanel.reset();
    
    recipeNameTextField.setText(null);
    recipeServesTextField.setText(null);
  }

  @Override
  public void saveAsDialog()
  {
    FilenameFilter fileFilter = new FilenameFilter()
    {

      @Override
      public boolean accept(final File dir, final String name)
      {
        // TODO Auto-generated method stub
        return name.endsWith(rcp) || name.endsWith(mel);
      }
      
    };
    
    FileDialog fileDialog = new FileDialog(this);
    
    fileDialog.setFilenameFilter(fileFilter);
    fileDialog.setMode(FileDialog.SAVE);
    fileDialog.setVisible(true);
    
  }

  @Override
  public void save()
  {
    // TODO Auto-generated method stub
    
  }
  
  @Override
  public void open()
  {
    
    FilenameFilter fileFilter = new FilenameFilter()
    {

      @Override
      public boolean accept(final File dir, final String name)
      {
        // TODO Auto-generated method stub
        return name.endsWith(rcp) || name.endsWith(mel);
      }
      
    };
    
    FileDialog fileDialog = new FileDialog(this);
    fileDialog.setFilenameFilter(fileFilter);
    fileDialog.setMode(FileDialog.LOAD);
    fileDialog.setVisible(true);
    
    String filePath = fileDialog.getDirectory() + File.separator + fileDialog.getFile();
    System.out.println(filePath);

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
    } else if(command.equals(open)) 
    {
      open();
    } else if (command.equals(save)) 
    {
      save();
    } else if (command.equals(saveAs)) 
    {
      saveAsDialog();
    }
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
}
