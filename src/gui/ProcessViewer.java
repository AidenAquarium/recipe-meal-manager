package gui;

import utilities.Cuisine;
import utilities.GUIUtils;
import utilities.Ingredient;
import utilities.Meal;
import utilities.Recipe;
import utilities.Step;
import utilities.Unit;
import utilities.Utensil;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * ProcessViewer is a GUI component that displays the utensils and steps required
 * for a given Cuisine (either a Recipe or a Meal). It allows users to view the 
 * necessary utensils and steps, and also provides a print button to print the process.
 */
public class ProcessViewer extends AbstractViewer {

  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;
  private Cuisine cuisine;
  private JPanel topPanel;
  private JTextArea utensilsTextArea;
  private JScrollPane utensilsScrollPane;
  private JTextArea stepsTextArea;
  private JScrollPane stepsScrollPane;
  private JButton printButton;

  /**
   * Constructs a new ProcessViewer for the specified cuisine.
   * 
   * @param cuisine the cuisine (Recipe or Meal) whose utensils and steps are to be displayed.
   */
  public ProcessViewer(Cuisine cuisine) {
    this.cuisine = cuisine;
    setup(cuisine.getName());
  }

  /**
   * Initializes the GUI components including the utensils and steps text areas
   * and the print button.
   */
  @Override
  protected void initializeComponents() {
    // Initialize print button with icon
    ImageIcon printIcon = new ImageIcon(getClass().getResource("/icons/print_24dp_434343.png"));
    printButton = GUIUtils.createIconButton(printIcon);

    // Add action listener for the print button
    printButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        printProcess();
      }
    });

    topPanel = new JPanel(new BorderLayout());

    // Initialize utensils area
    utensilsTextArea = new JTextArea(3, 30);
    utensilsTextArea.setEditable(false);
    String utensilText = "";
    if (cuisine instanceof Recipe) {
      for (Utensil ut : ((Recipe) cuisine).getUtensils()) {
        utensilText += ut.toString() + "\n";
      }
    } else if (cuisine instanceof Meal) {
      for (Recipe recipe : ((Meal) cuisine).getCuisines()) {
        for (Utensil ut : recipe.getUtensils()) {
          utensilText += ut.toString() + "\n";
        }
      }
    }
    utensilsTextArea.setText(utensilText);
    utensilsScrollPane = createScrollPane(utensilsTextArea, STRINGS.getString("Utensils"));

    // Initialize steps area
    stepsTextArea = new JTextArea(6, 30);
    stepsTextArea.setEditable(false);
    String stepsText = "";
    if (cuisine instanceof Recipe) {
      for (Step step : ((Recipe) cuisine).getSteps()) {
        stepsText += step.toString() + "\n";
      }
    } else if (cuisine instanceof Meal) {
      for (Recipe recipe : ((Meal) cuisine).getCuisines()) {
        for (Step step : recipe.getSteps()) {
          stepsText += step.toString() + "\n";
        }
      }
    }
    stepsTextArea.setText(stepsText);
    stepsScrollPane = createScrollPane(stepsTextArea, STRINGS.getString("Steps"));
  }

  /**
   * Lays out the components on the GUI. The print button and utensils text area
   * are placed in the top panel, while the steps text area is added to the center.
   */
  @Override
  protected void layoutComponents() {
    // Create a top panel with a vertical layout
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttonPanel.add(printButton);

    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.add(buttonPanel, BorderLayout.NORTH);
    topPanel.add(utensilsScrollPane, BorderLayout.CENTER);

    add(topPanel, BorderLayout.NORTH);
    add(stepsScrollPane, BorderLayout.CENTER);
  }

  /**
   * Creates a scroll pane for displaying a given text area with a title.
   * 
   * @param textArea the text area to be displayed in the scroll pane
   * @param title the title to be shown in the border of the scroll pane
   * @return the created JScrollPane
   */
  private JScrollPane createScrollPane(JTextArea textArea, String title) {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  /**
   * Prints the process, such as steps or utensils. (Currently a placeholder function.)
   */
  private void printProcess() {
    // Logic to print process goes here
  }
  
  public static void main(String[] args) {
    List<Step> stepListEmpty = new ArrayList<Step>();
    List<Step> stepList1 = new ArrayList<Step>();
    List<Step> stepListOutOfOrder = new ArrayList<Step>();

    
    List<Utensil> utensilListEmpty = new ArrayList<Utensil>();
    List<Utensil> utensilList1 = new ArrayList<Utensil>();
    
    List<Ingredient> ingredientListEmpty = new ArrayList<Ingredient>();
    List<Ingredient> ingredientList1 = new ArrayList<Ingredient>();
    
    Utensil utensil1 = new Utensil("spoon");
    Utensil utensil2 = new Utensil("spatula");
    Utensil utensil3 = new Utensil("small bowl");
    Utensil utensil4 = new Utensil("grinder");
    Utensil utensil5 = new Utensil("ladle");
    Utensil utensil6 = new Utensil("colander");
    
    Ingredient ingredient1 = new Ingredient();
    Ingredient ingredient2 = new Ingredient("cinnamon", "ground", 0.25, Unit.TEASPOONS);
    Ingredient ingredient3 = new Ingredient("milk", "", 1.0, Unit.CUP);
    Ingredient ingredient4 = new Ingredient("butter", "melted", 8.0, Unit.TABLESPOONS);
    
    Step step1 = new Step(ingredient1, utensil1, "saute", "tender but not brown", 1);
    Step step2 = new Step (ingredient3, utensil3, "put", "", 2);
    Step step3 = new Step(ingredient2, utensil4, "grind", "until fine", 3);
    Step step4 = new Step (utensil3, utensil5, "slap", "until satisfied", 4);
    
    
    Recipe r1 = new Recipe();
    Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
    Recipe r3 = new Recipe("Pot Pie", 6, stepListOutOfOrder, ingredientList1, utensilList1);
    
    ProcessViewer v = new ProcessViewer(r3);
  }

}
