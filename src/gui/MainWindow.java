package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIDefaults;
import javax.swing.UIManager;

import utilities.GUIUtils;
import utilities.IngredientFile;
import utilities.Inventory;
import utilities.ShortcutFile;
import utilities.UnitTypeFile;

/**
 * Class for creating the main menu for KILow Bites.
 * 
 * @author Patrick Jabalee-Farrell
 * @version Sprint 1
 */
public class MainWindow implements Runnable
{
  
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");

  @SuppressWarnings("unused")
  private String[] args;

  private JMenuBar menuBar;

  private JMenu file;
  private JMenu edit;
  private JMenu search;
  private JMenu view;
  private JMenu tools;
  private JMenu configure;
  private JMenu help;
  UIDefaults defaults = UIManager.getDefaults();


  /**
   * Stores the command line arguments if needed.
   * 
   * @param args
   *          command line arguments
   */
  public MainWindow(final String[] args)
  {
    defaults.put("Panel.background", new Color(0, 135, 62));

    defaults.put("MenuBar.background", new Color(255, 255, 255));
    defaults.put("Menu.foreground", new Color(214, 0, 28));
    // defaults.put("Label.background", new Color(0, 135, 62));
    defaults.put("Label.foreground", new Color(214, 0, 28));

    defaults.put("ComboBox.background", new Color(255, 255, 255));
    defaults.put("ComboBox.foreground", new Color(214, 0, 28));
    defaults.put("ScrollPane.background", new Color(0, 135, 62));
    defaults.put("Button.foreground", new Color(214, 0, 28));
    this.args = args;
  }

  /**
   * The entry point of the application.
   * 
   * @param args
   *          The command-line arguments (which are ignored)
   * @throws InterruptedException
   *           If the system is interrupted
   * @throws InvocationTargetException
   *           If there is a problem starting the system
   */
  public static void main(final String[] args)
      throws InterruptedException, InvocationTargetException
  {
    // Perform all of the setup activities in the event dispatch thread
    SwingUtilities.invokeAndWait(new MainWindow(args));
  }

  /**
   * Runs the program and creates the main window for KiLowBites.
   */
  public void run()
  {
    //Reads the .txt to the ingredients hashmap
    File path = new File("Ingredients.txt");
    try
    {
      IngredientFile.readIngredients(path);
    }
    catch (IOException e)
    {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
    
    //Reads the Units.txt to the UnitTypeFile
    File unitFile = new File("Units.txt");
    try
    {
      UnitTypeFile.readUnits(unitFile);
    }
    catch (IOException e)
    {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
    
    Inventory.loadIntoMap();

    // Set up the frame
    JFrame frame = new JFrame(STRINGS.getString("KiLowBites_Main_Window"));
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    JPanel contentPane = (JPanel) frame.getContentPane();
    contentPane.setLayout(new BorderLayout());
    
    
    
    //Add an window listener to the main window so all the ingredients are saved.
    frame.addWindowListener(new WindowAdapter() {
      @Override
      public void windowClosing(WindowEvent e) {
        // writes the saved units back to the Units.txt
        File file = new File("Ingredients.txt");
        IngredientFile.writeIngredients(file);
        
        // writes the saved units back to the Units.txt
        File unitFile = new File("Units.txt");
        UnitTypeFile.writeUnits(unitFile);
        
        File shortcutFile = new File("Shortcuts.txt");
        ShortcutFile.writeShortcutsToFile(shortcutFile);
        
        Inventory.save();
        System.exit(0);
      }
    });
    
    
    // Create the Menu Bar
    menuBar = new JMenuBar();
    menuBar.setBackground(new Color(0, 135, 62));
    frame.setJMenuBar(menuBar);

    // create action listener controller
    MainWindowController control = new MainWindowController(contentPane);
    
    //***possible shortcuts call
    File shortFile = new File("Shortcuts.txt");
    try
    {
      ShortcutFile.readShortcutsToFile(shortFile, contentPane, control);
    }
    catch (IOException e1)
    {
      // TODO Auto-generated catch block
      e1.printStackTrace();
    }

    // Add file to the menu bar
    file = new JMenu(STRINGS.getString("File"));
    JMenuItem exit = new JMenuItem(STRINGS.getString("Exit")); // all windows are closed
    exit.setActionCommand("EXIT");
    exit.addActionListener(control);
    file.add(exit);
    menuBar.add(file);

    // add Edit to the menu bar
    edit = new JMenu(STRINGS.getString("Edit"));
    JMenuItem recipe = new JMenuItem(STRINGS.getString("Recipe")); // opens RecipeEditor
    JMenuItem meal = new JMenuItem(STRINGS.getString("Meal")); // opens MealEditor

    // adds action listener to recipe
    recipe.setActionCommand("RECIPE");
    recipe.addActionListener(control);

    // adds the action listener to meal
    meal.setActionCommand("MEAL");
    meal.addActionListener(control);

    edit.add(recipe);
    edit.add(meal);
    menuBar.add(edit);

    // add Search to the menu bar
    search = new JMenu(STRINGS.getString("Search"));
    JMenuItem recipes = new JMenuItem(STRINGS.getString("Recipes"));
    // The user is prompted for the ingredients of interest
    JMenuItem meals = new JMenuItem(STRINGS.getString("Meals"));
    // The user is prompted for the ingredients of interest

    // adds action listener to recipes
    recipes.setActionCommand("RECIPES");
    recipes.addActionListener(control);

    // adds action listener to meals
    meals.setActionCommand("MEALS");
    meals.addActionListener(control);

    search.add(recipes);
    search.add(meals);
    menuBar.add(search);

    // add View to the menu bar
    view = new JMenu(STRINGS.getString("View"));
    JMenuItem shoppingList = new JMenuItem(STRINGS.getString("Shopping_List"));
    // A ShoppingListViewer is opened
    JMenuItem process = new JMenuItem(STRINGS.getString("Process"));
    // A ProcessViewer is opened
    
    JMenuItem inventory = new JMenuItem("Inventory");
    //An inventory view is opened
    
    // adds action listener to shoppingList
    shoppingList.setActionCommand("SHOPPING");
    shoppingList.addActionListener(control);

    // adds action listener to process
    process.setActionCommand("PROCESS");
    process.addActionListener(control);
    
    //adds action listener to inventory
    inventory.setActionCommand("INVENTORY");
    inventory.addActionListener(control);
    
    

    view.add(shoppingList);
    view.add(process);
    view.add(inventory);
    menuBar.add(view);

    // add Tools to the menu bar
    tools = new JMenu(STRINGS.getString("Tools"));
    JMenuItem calorieCalc = new JMenuItem(STRINGS.getString("Calorie_Calculator"));
    // The CalorieCalculatorWindow is opened
    JMenuItem unitsConv = new JMenuItem(STRINGS.getString("Units_Converter"));
    // The UnitsConverterWindow is opened

    // adds action listener to calorieCalc
    calorieCalc.setActionCommand("CALCALC");
    calorieCalc.addActionListener(control);

    // adds action listener to unitsConv
    unitsConv.setActionCommand("UNITSCONV");
    unitsConv.addActionListener(control);

    tools.add(calorieCalc);
    tools.add(unitsConv);
    menuBar.add(tools);

    // Add Configure to the menu bar
    configure = new JMenu(STRINGS.getString("Configure"));

    // Shortcuts The ShortcutsWindow is opened
    JMenuItem shortcuts = new JMenuItem(STRINGS.getString("Shortcuts"));
    shortcuts.setActionCommand("SHORTCUTS");
    shortcuts.addActionListener(control);
    
    // Preferences The PreferencesWindow is opened
    JMenuItem preferences = new JMenuItem("Preferences");
    preferences.setActionCommand("PREFERENCES");
    preferences.addActionListener(control);
    
    configure.add(shortcuts);
    configure.add(preferences);
    menuBar.add(configure);

    // add Tools to the menu bar
    help = new JMenu(STRINGS.getString("Help"));
    JMenuItem about = new JMenuItem(STRINGS.getString("About"));
    // The CalorieCalculatorWindow is opened
    JMenuItem userGuide = new JMenuItem(STRINGS.getString("User_Guide"));
    // The UnitsConverterWindow is opened

    // adds action listener to unitsConv
    userGuide.setActionCommand("USERGUIDE");
    userGuide.addActionListener(control);
    about.setActionCommand("ABOUT");
    about.addActionListener(control);

    help.add(about);
    help.add(userGuide);
    menuBar.add(help);

    // add the KiLowBites image
    ImageIcon logo = new ImageIcon(this.getClass().getResource("/icons/bernstein.png"));

    Image orgImg = logo.getImage();
    Image newImg = orgImg.getScaledInstance(orgImg.getWidth(contentPane),
        orgImg.getHeight(contentPane), java.awt.Image.SCALE_SMOOTH);

    JLabel icon = new JLabel(new ImageIcon(newImg));
    contentPane.add(icon);
    contentPane.setBackground(new Color(214, 0, 28));

    frame.setSize(500, 300);
    frame.setVisible(true);
  }

}
