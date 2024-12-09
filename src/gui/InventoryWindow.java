package gui;

import java.awt.BorderLayout;
import java.awt.FileDialog;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JComboBox;

import utilities.Cuisine;
import utilities.FileUtils;
import utilities.Ingredient;
import utilities.Inventory;
import utilities.Meal;
import utilities.Recipe;
import utilities.Unit;
import utilities.UnitConversion;

/**
 * @author Alston Knight
 * @version Sprint 3
 */
import javax.swing.*;

/**
 * Class for managing the inventory window
 * 
 * @author Alston Knight
 * @version Sprint 3
 */
public class InventoryWindow extends JFrame
{
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  
  private static final long serialVersionUID = 1L;
  private static InventoryWindow instance;
  private DefaultListModel<Inventory.Element> inventoryModel;
  private JList<Inventory.Element> inventoryList;
  private JTextField inputField;
  private JComboBox<Unit> unitComboBox;
  

  /**
   * Constructor
   */
  public InventoryWindow()
  {
    // Set up the main window
    setTitle(STRINGS.getString("Inventory_Manager"));
    setSize(400, 300);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLayout(new BorderLayout());

    // Initialize the inventory model and list
    inventoryModel = new DefaultListModel<>();
    inventoryList = new JList<>(inventoryModel);
    inventoryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    // Wrap the list in a scroll pane
    JScrollPane scrollPane = new JScrollPane(inventoryList);

    // Add a listener to handle selection changes
    inventoryList.addListSelectionListener(e -> {
      if (!e.getValueIsAdjusting())
      {
        int selectedIndex = inventoryList.getSelectedIndex();
        if (selectedIndex != -1)
        {
          Inventory.Element selectedItem = inventoryModel.getElementAt(selectedIndex);
          inputField.setText(String.valueOf(selectedItem.getValue()));
          unitComboBox.setSelectedItem(selectedItem.getUnit());
        }
      }
    });

    // Initialize the input field for modifying inventory
    inputField = new JTextField();
    inputField.setColumns(20);
    inputField.addActionListener(e -> modifySelectedItem());

    // Create the combo box for selecting units
    unitComboBox = new JComboBox<>(Unit.values());
    unitComboBox.addActionListener(e -> updateSelectedUnit());

    // Create the "Prepare" button
    JButton prepareButton = new JButton(STRINGS.getString("Prepare"));
    prepareButton.addActionListener(e -> prepareCuisine());

    // Create a panel for the button and add it to the top
    JPanel buttonPanel = new JPanel();
    buttonPanel.add(prepareButton);

    // Create an input panel for fields and combo box
    JPanel inputPanel = new JPanel();
    inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
    inputPanel.add(inputField);
    inputPanel.add(unitComboBox);

    // Add components to the main window
    add(buttonPanel, BorderLayout.NORTH); // Button panel at the top
    add(scrollPane, BorderLayout.CENTER); // Scroll pane in the center
    add(inputPanel, BorderLayout.SOUTH); // Input panel at the bottom

    // Load inventory data
    Inventory.load(inventoryModel);

    // Show the window
    setVisible(true);
  }

  /**
   * Method called when Prepare button is clicked.
   */
  private void prepareCuisine()
  {
    FileDialog fileDialog = new FileDialog((JFrame) null);
    FilenameFilter fileFilter = new FilenameFilter()
    {
      @Override
      public boolean accept(final File dir, final String name)
      {
        return name.endsWith(".mel") || name.endsWith(".rcp"); // file filters
      }
    };
    fileDialog.setFilenameFilter(fileFilter); // pass the file filter to the file dialog

    fileDialog.setVisible(true); // Show the dialog

    // Get the selected file path
    String filePath = fileDialog.getDirectory() + File.separator + fileDialog.getFile();
    if (fileDialog.getFile() == null || fileDialog.getDirectory() == null)
    {
      return;
    }

    try
    {
      Cuisine c = FileUtils.read(filePath);
      List<Ingredient> allIngredients;
      if (c instanceof Recipe)
      {
        allIngredients = compileRecipes((Recipe) c);
        for (Ingredient i : allIngredients)
        {
          String formattedName = i.getName().toUpperCase().replace(" ", "_");
          double oldValue = Inventory.getAmount(formattedName);
          Unit oldUnit = Inventory.getUnit(formattedName);

          double newValue;

          if (i.getUnitOfMeasurement().equals(oldUnit))
          {
            newValue = oldValue - i.getIngredientAmount();
          }
          else if (!i.getUnitOfMeasurement().equals(Unit.INDIVIDUAL)
              && !oldUnit.equals(Unit.INDIVIDUAL))
          {
            double convertedInventory = UnitConversion.convert(oldUnit, oldValue,
                i.getUnitOfMeasurement(), formattedName);
            newValue = convertedInventory - i.getIngredientAmount();
          }
          else
          {
            newValue = 0.0;
          }
          Inventory.setUnit(formattedName, i.getUnitOfMeasurement());
          Inventory.updateAmount(formattedName, newValue);
        }
      }
      else if (c instanceof Meal)
      {
        allIngredients = compileMeal((Meal) c);
        for (Ingredient i : allIngredients)
        {
          String formattedName = i.getName().toUpperCase().replace(" ", "_");
          double oldValue = Inventory.getAmount(formattedName);
          Unit oldUnit = Inventory.getUnit(formattedName);

          double newValue;

          if (i.getUnitOfMeasurement().equals(oldUnit))
          {
            newValue = oldValue - i.getIngredientAmount();
          }
          else if (!i.getUnitOfMeasurement().equals(Unit.INDIVIDUAL)
              && !oldUnit.equals(Unit.INDIVIDUAL))
          {
            double convertedInventory = UnitConversion.convert(oldUnit, oldValue,
                i.getUnitOfMeasurement(), formattedName);
            newValue = convertedInventory - i.getIngredientAmount();
          }
          else
          {
            newValue = 0.0;
          }
          Inventory.setUnit(formattedName, i.getUnitOfMeasurement());
          Inventory.updateAmount(formattedName, newValue);
        }
      }
    }
    catch (ClassNotFoundException cnfe)
    {
      JOptionPane.showMessageDialog(null, STRINGS.getString("No_Such_File_Found"));
    }
    catch (IOException io)
    {
      JOptionPane.showMessageDialog(null, STRINGS.getString("No_Such_File_Found"));
    }
  }

  private List<Ingredient> compileRecipes(Recipe recipe)
  {
    Map<String, Ingredient> tempMap = new HashMap<String, Ingredient>();

    // Add ingredients from the current recipe
    for (Ingredient i : recipe.getIngredients())
    {
      tempMap.put(i.getName(), i);
      System.out.println(i.getName());
    }

    // Recursively process any recipes inside this recipe
    for (Recipe r : recipe.getRecipes())
    {
      // Compile ingredients from the nested recipe
      List<Ingredient> nestedIngredients = compileRecipes(r);

      // Add or update ingredients from the nested recipe
      for (Ingredient i : nestedIngredients)
      {
        if (tempMap.containsKey(i.getName()))
        {
          Ingredient old = tempMap.get(i.getName());
          double newAmount = UnitConversion.convert(i.getUnitOfMeasurement(),
              i.getIngredientAmount(), old.getUnitOfMeasurement(), i.getName())
              + old.getIngredientAmount();
          Ingredient newIng = new Ingredient(i.getName(), i.getDetails(), newAmount,
              old.getUnitOfMeasurement());
          tempMap.replace(i.getName(), newIng);
        }
        else
        {
          tempMap.put(i.getName(), i);
        }
      }
    }

    // Return the list of compiled ingredients
    return new ArrayList<>(tempMap.values());
  }

  public List<Ingredient> compileMeal(Meal meal)
  {
    Map<String, Ingredient> tempMap = new HashMap<>();

    // Loop through each recipe in the meal
    for (Recipe recipe : meal.getCuisines())
    {
      // Compile ingredients for each recipe
      List<Ingredient> recipeIngredients = compileRecipes(recipe);

      // Add or update ingredients in the tempMap
      for (Ingredient ingredient : recipeIngredients)
      {
        if (tempMap.containsKey(ingredient.getName()))
        {
          Ingredient existing = tempMap.get(ingredient.getName());
          double newAmount = UnitConversion.convert(ingredient.getUnitOfMeasurement(),
              ingredient.getIngredientAmount(), existing.getUnitOfMeasurement(),
              ingredient.getName()) + existing.getIngredientAmount();

          Ingredient updated = new Ingredient(ingredient.getName(), ingredient.getDetails(),
              newAmount, existing.getUnitOfMeasurement());

          tempMap.replace(ingredient.getName(), updated);
        }
        else
        {
          tempMap.put(ingredient.getName(), ingredient);
        }
      }
    }

    // Return the list of compiled ingredients
    return new ArrayList<>(tempMap.values());
  }

  /**
   * Override dispose to reset the instance when the window is closed.
   */
  @Override
  public void dispose()
  {
    super.dispose();
    Inventory.save(); // Automatically save when closed
    instance = null;
  }

  /**
   * Returns the single instance of InventoryWindow, creating it if necessary.
   * 
   * @return The single InventoryWindow instance.
   */
  public static InventoryWindow createInstance()
  {
    if (instance == null)
    {
      instance = new InventoryWindow();
      instance.requestFocus();
    }
    instance.requestFocus();
    return instance;
  }

  // // Create the menu bar with File and Save options
  // private void createMenuBar()
  // {
  // JMenuBar menuBar = new JMenuBar();
  //
  // // Create the 'File' menu
  // JMenu fileMenu = new JMenu("File");
  //
  // // Create the 'Save' menu item
  // JMenuItem saveItem = new JMenuItem("Save");
  // saveItem.addActionListener(new ActionListener()
  // {
  // @Override
  // public void actionPerformed(ActionEvent e)
  // {
  // Inventory.save();
  // }
  // });
  //
  // // Add the 'Save' item to the 'File' menu
  // fileMenu.add(saveItem);
  //
  // // Add the 'File' menu to the menu bar
  // menuBar.add(fileMenu);
  //
  // // Set the menu bar for the frame
  // setJMenuBar(menuBar);
  // }

  private void modifySelectedItem()
  {
    int selectedIndex = inventoryList.getSelectedIndex();
    if (selectedIndex != -1)
    {
      Inventory.Element selectedItem = inventoryModel.getElementAt(selectedIndex);
      String newValue = inputField.getText();
      if (!newValue.isEmpty())
      {
        try
        {
          double newQuantity = Double.parseDouble(newValue);
          selectedItem.setValue(newQuantity); // Update the value
          inventoryModel.setElementAt(selectedItem, selectedIndex); // Reflect changes in the list
          inputField.setText("");
        }
        catch (NumberFormatException ex)
        {
          // TODO: add language support
          JOptionPane.showMessageDialog(this, STRINGS.getString("Please_enter_a_valid"));
        }
      }
    }
    else
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("No_item_selected"));
    }
  }

  private void updateSelectedUnit()
  {
    int selectedIndex = inventoryList.getSelectedIndex();
    if (selectedIndex != -1)
    {
      Inventory.Element selectedItem = inventoryModel.getElementAt(selectedIndex);
      Unit selectedUnit = (Unit) unitComboBox.getSelectedItem();
      selectedItem.setUnit(selectedUnit); // Update the unit
      inventoryModel.setElementAt(selectedItem, selectedIndex); // Reflect changes in the list
    }
  }
}
