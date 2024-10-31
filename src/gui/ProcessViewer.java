package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import utilities.Cuisine;
import utilities.Meal;
import utilities.Recipe;
import utilities.Step;
import utilities.Utensil;

import java.awt.*;

public class ProcessViewer extends JFrame implements Viewer
{

  private static final long serialVersionUID = 1L;

  private Cuisine cuisine;

  private JPanel topPanel;
  private JTextArea utensilsTextArea;
  private JScrollPane utensilsScrollPane;
  private JTextArea stepsTextArea;
  private JScrollPane stepsScrollPane;

  private String utensilText;
  private String stepsText;

  public ProcessViewer(Cuisine cuisine)
  {
    this.cuisine = cuisine;
    initializeFrame(cuisine.getName());
    if (cuisine instanceof Recipe)
    {
      initializeComponentsRecipe((Recipe) cuisine);
    } else if (cuisine instanceof Meal) {
      initializeComponentsMeal((Meal) cuisine);
    }
    layoutComponents();
    setVisible(true);
  }

  private void initializeFrame(String title)
  {
    setTitle("KiLowBites Process Viewer   " + title);
    setSize(500, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout());
  }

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
    
    
    for (Recipe recipe : meal.getCuisines()) {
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

  private void layoutComponents()
  {
    topPanel.add(utensilsScrollPane, BorderLayout.SOUTH);

    add(topPanel, BorderLayout.NORTH);
    add(stepsScrollPane, BorderLayout.CENTER);
  }

  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

//  public static void main(String[] args) throws IOException
//  {
//    List<Step> stepList1 = new ArrayList<>();
//    List<Utensil> utensilList1 = new ArrayList<>();
//    List<Ingredient> ingredientList1 = new ArrayList<>();
//
//    Utensil utensil1 = new Utensil("spoon");
//    Utensil utensil2 = new Utensil("spatula");
//    utensilList1.add(utensil1);
//    utensilList1.add(utensil2);
//
//    Ingredient ingredient1 = new Ingredient("cinnamon", "ground", 0.25, Unit.TEASPOONS);
//    Ingredient ingredient3 = new Ingredient("milk", "", 1.0, Unit.CUP);
//    ingredientList1.add(ingredient1);
//    ingredientList1.add(ingredient3);
//
//    Step step1 = new Step(ingredient1, utensil1, "saute", "tender but not brown", 1);
//    Step step2 = new Step(ingredient3, utensil2, "put", "", 2);
//    stepList1.add(step1);
//    stepList1.add(step2);
//
//    Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
//    
//    Meal m1 = new Meal("Casserole");
//    m1.addCuisine(r2);
//    m1.addCuisine(r2);
//    
//    
//    FileUtils.save("C:\\Users\\alkn4\\OneDrive\\Documents\\CS-345-Github\\Sprint1\\Casserole.mel", m1);
//    SwingUtilities.invokeLater(() -> {
//      try
//      {
//        new ProcessViewer(FileUtils.read("C:\\Users\\alkn4\\OneDrive\\Documents\\CS-345-Github\\Sprint1\\Casserole.mel"));
//      }
//      catch (ClassNotFoundException | IOException e)
//      {
//        e.printStackTrace();
//      }
//    });
//
//  }
}
