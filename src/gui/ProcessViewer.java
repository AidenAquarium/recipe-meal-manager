package gui;

import utilities.Cuisine;
import utilities.FileUtils;
import utilities.GUIUtils;
import utilities.Meal;
import utilities.Recipe;
import utilities.Step;
import utilities.Utensil;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * ProcessViewer is a GUI component that displays the utensils and steps required for a given
 * Cuisine (either a Recipe or a Meal). It allows users to view the necessary utensils and steps,
 * and also provides a print button to print the process.
 * @author Alston Knight
 */
public class ProcessViewer extends AbstractViewer
{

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
   * @param cuisine
   *          the cuisine (Recipe or Meal) whose utensils and steps are to be displayed.
   */
  public ProcessViewer(Cuisine cuisine)
  {
    this.cuisine = cuisine;
    setup(cuisine.getName());
  }

  /**
   * Initializes the GUI components including the utensils and steps text areas and the print
   * button.
   */
  @Override
  protected void initializeComponents()
  {
    // Initialize print button with icon
    ImageIcon printIcon = new ImageIcon(getClass().getResource("/icons/print_24dp_434343.png"));
    printButton = GUIUtils.createIconButton(printIcon);

    // Add action listener for the print button
    printButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        print();
      }
    });

    topPanel = new JPanel(new BorderLayout());

    // Initialize utensils area
    utensilsTextArea = new JTextArea(3, 30);
    utensilsTextArea.setEditable(false);
    String utensilText = "";
    if (cuisine instanceof Recipe)
    {
      for (Utensil ut : ((Recipe) cuisine).getUtensils())
      {
        utensilText += ut.toString() + "\n";
      }
    }
    else if (cuisine instanceof Meal)
    {
      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        for (Utensil ut : recipe.getUtensils())
        {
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
    if (cuisine instanceof Recipe)
    {
      for (Step step : ((Recipe) cuisine).getSteps())
      {
        stepsText += step.toString() + "\n";
      }
    }
    else if (cuisine instanceof Meal)
    {
      for (Recipe recipe : ((Meal) cuisine).getCuisines())
      {
        for (Step step : recipe.getSteps())
        {
          stepsText += step.toString() + "\n";
        }
      }
    }
    stepsTextArea.setText(stepsText);
    stepsScrollPane = createScrollPane(stepsTextArea, STRINGS.getString("Steps"));
  }

  /**
   * Lays out the components on the GUI. The print button and utensils text area are placed in the
   * top panel, while the steps text area is added to the center.
   */
  @Override
  protected void layoutComponents()
  {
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
   * @param textArea
   *          the text area to be displayed in the scroll pane
   * @param title
   *          the title to be shown in the border of the scroll pane
   * @return the created JScrollPane
   */
  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  /**
   * Prints the process, such as steps or utensils. (Currently a placeholder function.)
   */
  private void print()
  {
    FileUtils.print(this, cuisine.getName());
  }

}
