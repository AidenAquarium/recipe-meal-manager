package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import utilities.Cuisine;
import utilities.Meal;
import utilities.Recipe;
import utilities.Step;
import utilities.Utensil;

import java.awt.*;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Class for handling viewing information of a Cuisine. Which can be either a Meal or a Recipe
 * 
 * @author Alston Knight
 * @version Sprint 1
 */
public class ProcessViewer extends JFrame implements Viewer
{
  
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();

  private static final long serialVersionUID = 1L;

  @SuppressWarnings("unused")
  private Cuisine cuisine;

  private JPanel topPanel;
  private JTextArea utensilsTextArea;
  private JScrollPane utensilsScrollPane;
  private JTextArea stepsTextArea;
  private JScrollPane stepsScrollPane;

  private String utensilText;
  private String stepsText;

  /**
   * Constructor for a process viewer. Requires a cuisine to be displayed
   * 
   * @param cuisine
   *          The cuisine to be displayed
   */
  public ProcessViewer(Cuisine cuisine)
  {
    if (cuisine == null)
    {
      return;
    }
    this.cuisine = cuisine;
    initializeFrame(cuisine.getName());
    if (cuisine instanceof Recipe)
    {
      initializeComponentsRecipe((Recipe) cuisine);
    }
    else if (cuisine instanceof Meal)
    {
      initializeComponentsMeal((Meal) cuisine);
    }
    layoutComponents();
    setVisible(true);
  }

  /**
   * Helper method for initializing JFrame with the correct title
   * 
   * @param title
   *          The title to use for the JFrame
   */
  private void initializeFrame(String title)
  {
    setTitle(STRINGS.getString("KiLowBites_Process_Viewer") + title);
    setSize(500, 400);
    setLayout(new BorderLayout());
  }

  /**
   * Method for initializing the components of the JFrame for a recipe.
   * 
   * @param recipe
   *          The recipe to use
   */
  private void initializeComponentsRecipe(Recipe recipe)
  {
    topPanel = new JPanel(new BorderLayout());

    // Initialize utensils area
    utensilsTextArea = new JTextArea(3, 30);
    utensilsTextArea.setEditable(false);
    utensilText = "";
    for (Utensil ut : recipe.getUtensils())
    {
      utensilText += ut.toString() + "\n";
    }
    utensilsTextArea.setText(utensilText);
    utensilsScrollPane = createScrollPane(utensilsTextArea, "Utensils");

    // Initialize steps area
    stepsTextArea = new JTextArea(6, 30);
    stepsTextArea.setEditable(false);
    stepsText = "";
    for (Step step : recipe.getSteps())
    {
      stepsText += step.toString() + "\n";
    }
    stepsTextArea.setText(stepsText);
    stepsScrollPane = createScrollPane(stepsTextArea, "Steps");
  }

  /**
   * Method for initializing JFrame components for a meal.
   * 
   * @param meal
   *          The meal to use for initialization
   */
  private void initializeComponentsMeal(Meal meal)
  {
    topPanel = new JPanel(new BorderLayout());

    // Initialize utensils area
    utensilsTextArea = new JTextArea(3, 30);
    utensilsTextArea.setEditable(false);
    utensilText = "";

    // Initialize steps area
    stepsTextArea = new JTextArea(6, 30);
    stepsTextArea.setEditable(false);
    stepsText = "";

    for (Recipe recipe : meal.getCuisines())
    {
      for (Utensil ut : recipe.getUtensils())
      {
        utensilText += ut.toString() + "\n";
      }

      for (Step step : recipe.getSteps())
      {
        stepsText += step.toString() + "\n";
      }
    }
    utensilsTextArea.setText(utensilText);
    utensilsScrollPane = createScrollPane(utensilsTextArea, "Utensils");

    stepsTextArea.setText(stepsText);
    stepsScrollPane = createScrollPane(stepsTextArea, "Steps");
  }

  /**
   * Method for laying out the components. TODO: This is useful for when the printing button is
   * added right now unneeded.
   */
  private void layoutComponents()
  {
    topPanel.add(utensilsScrollPane, BorderLayout.SOUTH);

    add(topPanel, BorderLayout.NORTH);
    add(stepsScrollPane, BorderLayout.CENTER);
  }

  /**
   * Helper method for creating a JScrollPane with a label and text area.
   * 
   * @param textArea
   *          The text area to use
   * @param title
   *          The title to show in the border
   * @return The constructed JScrollPane
   */
  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  // public static void main(String[] args)
  // {
  // List<Step> stepList1 = new ArrayList<>();
  // List<Utensil> utensilList1 = new ArrayList<>();
  // List<Ingredient> ingredientList1 = new ArrayList<>();
  //
  // Utensil utensil1 = new Utensil("spoon");
  // Utensil utensil2 = new Utensil("spatula");
  // utensilList1.add(utensil1);
  // utensilList1.add(utensil2);
  //
  // Ingredient ingredient1 = new Ingredient("cinnamon", "ground", 0.25, Unit.TEASPOONS);
  // Ingredient ingredient3 = new Ingredient("milk", "", 1.0, Unit.CUP);
  // ingredientList1.add(ingredient1);
  // ingredientList1.add(ingredient3);
  //
  // Step step1 = new Step(ingredient1, utensil1, "saute", "tender but not brown", 1);
  // Step step2 = new Step(ingredient3, utensil2, "put", "", 2);
  // stepList1.add(step1);
  // stepList1.add(step2);
  //
  // Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
  //
  // Meal m1 = new Meal("Casserole");
  // m1.addCuisine(r2);
  // m1.addCuisine(r2);
  //
  // // Prompt for save location
  // String filePath = chooseFile();
  // if (filePath != null)
  // {
  // try
  // {
  // FileUtils.save(filePath, m1);
  // System.out.println("File saved to " + filePath);
  // }
  // catch (IOException e)
  // {
  // e.printStackTrace();
  // }
  // }
  // else
  // {
  // System.out.println("Save operation canceled.");
  // }
  //
  // SwingUtilities.invokeLater(() -> {
  // try
  // {
  // new ProcessViewer(FileUtils.read(chooseFile()));
  // }
  // catch (ClassNotFoundException | IOException e)
  // {
  // e.printStackTrace();
  // }
  // });
  // }

}
