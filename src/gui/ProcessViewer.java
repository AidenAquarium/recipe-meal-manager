package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;

import utilities.Cuisine;
import utilities.FileUtils;
import utilities.Ingredient;
import utilities.Recipe;
import utilities.Step;
import utilities.Unit;
import utilities.Utensil;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
      initializeComponents((Recipe) cuisine);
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

  private void initializeComponents(Recipe recipe)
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

  public static void main(String[] args) throws IOException
  {
    List<Step> stepList1 = new ArrayList<>();
    List<Utensil> utensilList1 = new ArrayList<>();
    List<Ingredient> ingredientList1 = new ArrayList<>();

    Utensil utensil1 = new Utensil("spoon");
    Utensil utensil2 = new Utensil("spatula");
    utensilList1.add(utensil1);
    utensilList1.add(utensil2);

    Ingredient ingredient1 = new Ingredient("cinnamon", "ground", 0.25, Unit.TEASPOONS);
    Ingredient ingredient3 = new Ingredient("milk", "", 1.0, Unit.CUP);
    ingredientList1.add(ingredient1);
    ingredientList1.add(ingredient3);

    Step step1 = new Step(ingredient1, utensil1, "saute", "tender but not brown", 1);
    Step step2 = new Step(ingredient3, utensil2, "put", "", 2);
    stepList1.add(step1);
    stepList1.add(step2);

    Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
    FileUtils.saveRecipe(r2);
    SwingUtilities.invokeLater(() -> {
      try
      {
        new ProcessViewer(FileUtils.readRecipe("Casserole.rcp"));
      }
      catch (ClassNotFoundException | IOException e)
      {
        e.printStackTrace();
      }
    });

  }
}
