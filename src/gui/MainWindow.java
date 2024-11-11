package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Image;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import utilities.IngredientFile;


/**
 * Class for creating the main menu for KILow Bites.
 * 
 * @author Patrick Jabalee-Farrell
 * @version Sprint 1
 */
public class MainWindow implements Runnable
{
  
  @SuppressWarnings("unused")
  private String[] args;
  
  private JMenuBar menuBar;
  
  private JMenu file;
  private JMenu edit;
  private JMenu search;
  private JMenu view;
  private JMenu tools;
  //private JMenu configure; **Later sprint
  //private JMenu help; **Later sprint
  
  /**
   * Stores the command line arguments if needed.
   * 
   * @param args command line arguments
   */
  public MainWindow(final String[] args) {
    this.args = args;
  }
  
  /**
   * The entry point of the application.
   * 
   * @param args  The command-line arguments (which are ignored)
   * @throws InterruptedException If the system is interrupted
   * @throws InvocationTargetException If there is a problem starting the system
   */
  public static void main(final String[] args) throws InterruptedException, 
    InvocationTargetException
  {
    // Perform all of the setup activities in the event dispatch thread
    SwingUtilities.invokeAndWait(new MainWindow(args));
  }
  
  /**
   * Runs the program and creates the main window for KiLowBites.
   */
  public void run() {
    File ingredientFile = new File("Ingredients.txt");
    IngredientFile.readIngredients(ingredientFile);
    
    //Set up the frame
    JFrame frame = new JFrame("KiLowBites Main Window");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    JPanel contentPane = (JPanel)frame.getContentPane();
    contentPane.setLayout(new BorderLayout());
    
    //Create the Menu Bar
    menuBar = new JMenuBar();
    menuBar.setBackground(Color.GRAY);
    frame.setJMenuBar(menuBar);
    
    //create action listener controller
    MainWindowController control = new MainWindowController();
 
    //Add file to the menu bar
    file = new JMenu("File");
    JMenuItem exit = new JMenuItem("Exit"); // all windows are closed
    exit.setActionCommand("EXIT");
    exit.addActionListener(control);;
    file.add(exit);
    menuBar.add(file);
    
    //add Edit to the menu bar
    edit = new JMenu("Edit");
    JMenuItem recipe = new JMenuItem("Recipe"); // opens RecipeEditor
    JMenuItem meal = new JMenuItem("Meal"); // opens MealEditor
    
    //adds action listener to recipe
    recipe.setActionCommand("RECIPE");
    recipe.addActionListener(control);
    
    //adds the action listener to meal
    meal.setActionCommand("MEAL");
    meal.addActionListener(control);
    
    edit.add(recipe);
    edit.add(meal);
    menuBar.add(edit);
    
    //add Search to the menu bar
    search = new JMenu("Search"); 
    JMenuItem recipes = new JMenuItem("Recipes"); // The user is prompted for the ingredients of interest
    JMenuItem meals = new JMenuItem("Meals"); // The user is prompted for the ingredients of interest
    
    //adds action listener to recipes
    recipes.setActionCommand("RECIPES");
    recipes.addActionListener(control);
    
    //adds action listener to meals
    meals.setActionCommand("MEALS");
    meals.addActionListener(control);
    
    search.add(recipes);
    search.add(meals);
    //menuBar.add(search);
    
    //add View to the menu bar
    view = new JMenu("View");
    JMenuItem shoppingList = new JMenuItem("Shopping List"); // A ShoppingListViewer is opened
    JMenuItem process = new JMenuItem("Process"); // A ProcessViewer is opened
    
    //adds action listener to shoppingList
    shoppingList.setActionCommand("SHOPPING");
    shoppingList.addActionListener(control);
    
    //adds action listener to process
    process.setActionCommand("PROCESS");
    process.addActionListener(control);
    
    //view.add(shoppingList);
    view.add(process);
    menuBar.add(view);
    
    //add Tools to the menu bar
    tools = new JMenu("Tools");
    JMenuItem calorieCalc = new JMenuItem("Calorie Calculator"); //The CalorieCalculatorWindow is opened
    JMenuItem unitsConv = new JMenuItem("Units Converter"); //The UnitsConverterWindow is opened
    
    //adds action listener to calorieCalc
    calorieCalc.setActionCommand("CALCALC");
    calorieCalc.addActionListener(control);
    
    //adds action listener to unitsConv
    unitsConv.setActionCommand("UNITSCONV");
    unitsConv.addActionListener(control);
    
    //tools.add(calorieCalc);
    tools.add(unitsConv);
    menuBar.add(tools);
  
    // *NOT FOR THIS SPRINT* Configure button
    //Preferences The PreferencesWindow is opened
    //Shortcuts The ShortcutsWindow is opened
    
    // *NOT FOR THIS SPRINT* Help button
    //About The AboutDialog is opened
    //User Guide A browser containing the user guide is opened
    
    //add the KiLowBites image
    ImageIcon logo = new ImageIcon(this.getClass().getResource("../icons/KILowBites_Logo.png"));
    
    Image orgImg = logo.getImage();
    Image newImg = orgImg.getScaledInstance(orgImg.getWidth(contentPane), orgImg.getHeight(contentPane), java.awt.Image.SCALE_SMOOTH);
    
    JLabel icon = new JLabel(new ImageIcon(newImg));
    contentPane.add(icon);
    contentPane.setBackground(Color.WHITE);
    
    frame.setSize(500, 300);
    frame.setVisible(true);
  }
  
  
}
