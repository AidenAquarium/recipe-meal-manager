package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
/**
 * MealEditorFrame Class.
 * 
 * @author Aiden Aquino
 * @version 10/27/2024
 */
public class MealEditorFrame extends AbstractEditorFrame
{
  private static final long serialVersionUID = 1L;
  
  
  private JButton deleteButton;
  private JScrollPane scrollPane;
  private JTextField nameTextField;
  
  private Vector<String> items;
  private JList<String> itemsList;
  private final String close = "Close";
  private final String newStr = "New";
  private final String save = "Save";
  private final String saveAs = "Save_As";
  private final String open = "Open";
  private final String delete = "Delete";
  private final String add = "Add";
  
  private final String rcp = ".rcp";
  private final String mel = ".mel";
  /**
   * Ctor.
   * 
   */
  public MealEditorFrame() 
  {
    super(); // Call "Base Functionality"
    
    setTitle("KiLowBites Meal Editor");
    items = new Vector<String>();
    itemsList = new JList<String>(items);
    
    Container centerContainer = new Container();
    centerContainer.setLayout(new BoxLayout(centerContainer, BoxLayout.Y_AXIS));
    allContainer.add(centerContainer, BorderLayout.CENTER);
    centerContainer.add(Box.createVerticalGlue());
    
    // Create name container
    JLabel nameLabel = new JLabel("Name: ");
    nameTextField = new JTextField();
    nameTextField.setPreferredSize(new Dimension(300, nameLabel.getPreferredSize().height));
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
    
    JButton addRecipeButton = new JButton("Add Recipe"); // Add Recipe Button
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
    scrollPane = new JScrollPane(itemsList); // Placeholder Scrollable
    scrollPane.setPreferredSize(new Dimension(400, 200));
    
    
    // Creates the container that has the scrollable interface with elements and delete button
    Container scrollableDeleteContainer = createScrollDeleteContainer(scrollPane, deleteButton);
    scrollableDeleteContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    recipeContainer.add(scrollableDeleteContainer);
    
    
    return recipeContainer;
  }
  
  @Override
  public void reset()
  {
    nameTextField.setText(null);
    
  }

  @Override
  public void saveAsDialog()
  {
    FilenameFilter fileFilter = new FilenameFilter()
    {

      @Override
      public boolean accept(final File dir, final String name)
      {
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
    
    if (command.equals(add)) 
    {
      if (testInvalid())
        return;
      items.add(nameTextField.getText());
      itemsList.updateUI();
      nameTextField.setText(null);

    } else if (command.equals(delete)) 
    {
      int[] indices = itemsList.getSelectedIndices();
      
      if (indices.length == 0) 
      {
        JOptionPane.showMessageDialog(this, "No Selected Item to Delete");
        return;
      }
      
      for (int index : indices) 
      {
        items.remove(index);
      }
      
      itemsList.updateUI();
    }
  }
  
  private boolean testInvalid() 
  {
    if (nameTextField.getText().strip().length() == 0) 
    {
      JOptionPane.showMessageDialog(this, "Please Input a Valid Name");
      return true;
    }
    return false;
  }
}
