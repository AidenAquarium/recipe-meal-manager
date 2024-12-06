package gui;

import utilities.Cuisine;
import utilities.FileUtils;
import utilities.GUIUtils;
import utilities.Meal;
import utilities.Recipe;
import utilities.Step;
import utilities.Time;
import utilities.Utensil;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Vector;

import javax.swing.JOptionPane;

/**
 * ProcessViewer Class for displaying utensils and steps in a Cuisine (Meal or Recipe)
 * 
 * @author Alston Knight
 */
public class ProcessViewer extends AbstractViewer implements MouseListener
{

  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;
  private Cuisine cuisine;
  @SuppressWarnings("unused")
  private JPanel topPanel;
  private JTextArea utensilsTextArea;
  private JScrollPane utensilsScrollPane;
  private JTextArea stepsTextArea;
  private JList<String> itemsList;
  private Vector<String> items;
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
    
    items = new Vector<String>();
    itemsList = new JList<String>(items);
    itemsList.addMouseListener(this);
    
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
    stepsText = stepCreation(false, -1);
    stepsTextArea.setText(stepsText);
    stepsScrollPane = createScrollPane(itemsList, STRINGS.getString("Steps"));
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
    JLabel desiredFinishTime = new JLabel(STRINGS.getString("Desired_Finish_Time"));
    JTextField inputFinishTime = new JTextField();
    inputFinishTime.setPreferredSize(new Dimension(75, 35));
    JButton updateFinishTime = new JButton(STRINGS.getString("Update"));
    buttonPanel.add(desiredFinishTime);
    buttonPanel.add(inputFinishTime);
    buttonPanel.add(updateFinishTime);
    updateFinishTime.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        stepsTextArea.setText(update(inputFinishTime.getText()));
      }
    });

    JPanel topPanel = new JPanel(new BorderLayout());
    topPanel.add(buttonPanel, BorderLayout.NORTH);
    topPanel.add(utensilsScrollPane, BorderLayout.CENTER);

    add(topPanel, BorderLayout.NORTH);
    add(stepsScrollPane, BorderLayout.CENTER);
  }

  public String update(final String timeStr)
  {
    Time time = new Time(timeStr);
    if (time.getMinutes() == -1)
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("Please_Input_a_valid") + ": "
          + STRINGS.getString("usegoodinputtiming"));
      return stepsTextArea.getText();
    }
    else
    {
      return stepCreation(true, time.getMinutes());
    }

  }

  private String stepCreation(final boolean times, final int finishTimeMinutes)
  {
    String stepsText = "";
    if (times)
    {
      if (cuisine instanceof Recipe)
      {
        for (Step step : ((Recipe) cuisine).getSteps())
        {
          String itemString = step.toString();
          
          if (step.getTiming() != -1)
          {
            Time tmp = new Time(finishTimeMinutes - step.getTiming());
            itemString += " - " + STRINGS.getString("start_at");
            itemString += tmp.getTime();
          }
          
          items.add(itemString);        
        }
      }
      else if (cuisine instanceof Meal)
      {
        for (Recipe recipe : ((Meal) cuisine).getCuisines())
        {
          for (Step step : recipe.getSteps())
          {
            items.add(step.toString());

          }
        }
      }
    }
    else
    {
      if (cuisine instanceof Recipe)
      {
        for (Step step : ((Recipe) cuisine).getSteps())
        {
          items.add(step.toString());
        }
      }
      else if (cuisine instanceof Meal)
      {
        for (Recipe recipe : ((Meal) cuisine).getCuisines())
        {
          for (Step step : recipe.getSteps())
          {
            items.add(step.toString());
          }
        }
      }
    }

    return stepsText;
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
   * Prints the process, such as steps or utensils.
   */
  private void print()
  {
    FileUtils.print(this, cuisine.getName());
  }
  
  private JScrollPane createScrollPane(JList<String> items, String title) 
  {
    JScrollPane scrollPane = new JScrollPane(items);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  private void openRecipe() 
  {
    if (cuisine instanceof Recipe) 
    {
      Recipe rcpCast = (Recipe) cuisine;
      
      RecipeEditorFrame rep = new RecipeEditorFrame();
      int recipeIndex = findRecipe(itemsList.getSelectedValue(), rcpCast.getRecipes());
      rep.addComonalities(rcpCast.getRecipes().get(recipeIndex), true);
      
      rep.setVisible(true);
    } else if (cuisine instanceof Meal) 
    {
      
      Meal mealCast = (Meal) cuisine;
      
      if (itemsList.getSelectedValue().contains("RECIPE")) 
      {
        int selectedIndex = itemsList.getSelectedIndex();
        int calcIndex = 0;
        
        
        /**
         * This will make selectedIndex the index in the steps list of the recipe in calcIndex
         */
        // While the selected index is less than the size of the recipes' steps size
        while (mealCast.getCuisines().get(calcIndex).getSteps().size() < selectedIndex)
        {
          // subtract from the selected index and move the calcIndex down
          selectedIndex -= mealCast.getCuisines().get(calcIndex).getSteps().size();
          calcIndex++;
        }
        
        int recipeIndex = findRecipe(itemsList.getSelectedValue(), 
              mealCast.getCuisines().get(calcIndex).getRecipes());
        
        RecipeEditorFrame rep = new RecipeEditorFrame();
        rep.addComonalities(mealCast.getCuisines().get(calcIndex).getRecipes().get(recipeIndex),
              true);
        
        rep.setVisible(true);
      }
      
    }
  }
  
  private int findRecipe(final String selected, final java.util.List<Recipe> recipes) 
  {
    String splitStr = selected.split("RECIPE")[0];
    
    int indexFromEnd = splitStr.length() - 2;
    
    while (indexFromEnd >= 0 && (Character.isUpperCase(splitStr.charAt(indexFromEnd))
          || splitStr.charAt(indexFromEnd) == ' ')) 
    {
      indexFromEnd--;
    }
    indexFromEnd++;
    
    String name = splitStr.substring(indexFromEnd,splitStr.length() - 2).strip();
    
    for (int i = 0; i < recipes.size(); i++) 
    {
      if (recipes.get(i).getName().toLowerCase().equals(name.toLowerCase())) 
      {
        return i;
      }
    }
    return -1;
  }
  
  @Override
  public void mouseClicked(MouseEvent e)
  {
    if (e.getClickCount() >= 2) 
    {
      openRecipe();
    }
    
  }


  @Override
  public void mousePressed(MouseEvent e)
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void mouseReleased(MouseEvent e)
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void mouseEntered(MouseEvent e)
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void mouseExited(MouseEvent e)
  {
    // TODO Auto-generated method stub
    
  }

}
