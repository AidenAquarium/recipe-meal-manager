package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import utilities.Cuisine;
import utilities.GUIUtils;
import utilities.Ingredient;
import utilities.Meal;
import utilities.Recipe;
import utilities.Step;
import utilities.Unit;
import utilities.Utensil;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class ShoppingListViewer extends AbstractViewer
{
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;
  private Cuisine cuisine;
  private JTextField numberOfPeopleField;
  private JTextArea shoppingListTextArea;
  private JScrollPane shoppingListScrollPane;
  private JButton printButton;

  public ShoppingListViewer(Cuisine cuisine)
  {
    this.cuisine = cuisine;
    setup(cuisine.getName());
  }

  // TODO: Handle location and prices
  private void updateShoppingListTextArea(int numServes)
  {
    StringBuilder shoppingListText = new StringBuilder();
    double scaleFactor = numServes / (double) cuisine.getNumServes();

    DecimalFormat numberFormat = new DecimalFormat("#.00");

    if (cuisine instanceof Recipe)
    {
      for (Ingredient i : ((Recipe) cuisine).getIngredients())
      {
        Double scaledAmount = i.getIngredientAmount() * scaleFactor;
        shoppingListText.append(numberFormat.format(scaledAmount)).append(" ")
            .append(i.getUnitOfMeasurement().toString().toLowerCase()).append(" ")
            .append(i.getDetails().isEmpty() ? "" : "(" + i.getDetails() + ") ").append(i.getName())
            .append("\n");
      }
    }
    else if (cuisine instanceof Meal)
    {
      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        for (Ingredient i : recipe.getIngredients())
        {
          double scaledAmount = i.getIngredientAmount() * scaleFactor;
          shoppingListText.append(scaledAmount).append(" ")
              .append(i.getUnitOfMeasurement().toString().toLowerCase()).append(" ")
              .append(i.getDetails().isEmpty() ? "" : "(" + i.getDetails() + ") ")
              .append(i.getName()).append("\n");
        }
      }
    }
    shoppingListTextArea.setText(shoppingListText.toString());
  }

  @Override
  protected void initializeComponents()
  {
    // Initialize print button with icon
    ImageIcon printIcon = new ImageIcon(getClass().getResource("/icons/print_24dp_434343.png"));
    printButton = GUIUtils.createIconButton(printIcon);

    // Add action listener for the print button (placeholder action)
    printButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        printShoppingList();
      }
    });

    // Initialize number of people field and shopping list area
    numberOfPeopleField = new JTextField(5);
    numberOfPeopleField.setText(cuisine.getNumServes() + "");

    numberOfPeopleField.addKeyListener(new KeyAdapter()
    {
      @Override
      public void keyPressed(KeyEvent e)
      {
        if (e.getKeyCode() == KeyEvent.VK_ENTER)
        {
          try
          {
            int numServes = Integer.parseInt(numberOfPeopleField.getText().trim());
            if (numServes > 0)
            {
              updateShoppingListTextArea(numServes);
            }
            else
            {
              JOptionPane.showMessageDialog(null, STRINGS.getString("Number_of_people_must_be_at_least_1"));
            }

          }
          catch (NumberFormatException ex)
          {
            JOptionPane.showMessageDialog(null, STRINGS.getString("Field_must_be_a_number"));
          }
        }
      }
    });
    shoppingListTextArea = new JTextArea(10, 30);
    shoppingListTextArea.setEditable(false);

    String shoppingListText = "";
    if (cuisine instanceof Recipe)
    {
      for (Ingredient i : ((Recipe) cuisine).getIngredients())
      {
        shoppingListText += i.toString() + "\n";
      }
    }
    else if (cuisine instanceof Meal)
    {
      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        for (Ingredient i : recipe.getIngredients())
        {
          shoppingListText += i.toString() + "\n";
        }
      }
    }
    shoppingListTextArea.setText(shoppingListText);

    shoppingListScrollPane = createScrollPane(shoppingListTextArea, STRINGS.getString("Shopping_List"));
    System.out.println("Working Initialize");
  }

  @Override
  protected void layoutComponents()
  {
    // Create a top panel with vertical layout
    JPanel topPanel = new JPanel();
    topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

    // Add print button at the top
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttonPanel.add(printButton);
    topPanel.add(buttonPanel);

    // Add "Number of People" label and field below the button, left-aligned
    JPanel peoplePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    peoplePanel.add(new JLabel(STRINGS.getString("Number_of_People") + ":"));
    peoplePanel.add(numberOfPeopleField);
    topPanel.add(peoplePanel);

    // Add components to main layout
    add(topPanel, BorderLayout.NORTH);
    add(shoppingListScrollPane, BorderLayout.CENTER);
    System.out.println("Working Layout");
  }

  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  /**
   * Placeholder method for printing the shopping list.
   */
  private void printShoppingList()
  {
    System.out.println("Printing shopping list...");
    // FileUtils.print(this);
  }

  public static void main(String[] args)
  {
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
    Step step2 = new Step(ingredient3, utensil3, "put", "", 2);
    Step step3 = new Step(ingredient2, utensil4, "grind", "until fine", 3);
    Step step4 = new Step(utensil3, utensil5, "slap", "until satisfied", 4);

    Recipe r1 = new Recipe();
    Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
    Recipe r3 = new Recipe("Pot Pie", 6, stepListOutOfOrder, ingredientList1, utensilList1);
    ShoppingListViewer v = new ShoppingListViewer(r3);
  }
}
