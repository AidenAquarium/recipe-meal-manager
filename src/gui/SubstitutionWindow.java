package gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import utilities.Ingredient;
import utilities.IngredientFile;
import utilities.Substitution;
import utilities.Unit;

/**
 * The window for adding a substitute ingredient
 * 
 * @author Alston Knight
 * @version Sprint 3
 */
public class SubstitutionWindow extends JFrame
{
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale LOCALE = Locale.getDefault();

  private static final long serialVersionUID = 1L;

  private Substitution substitution;
  private DefaultListModel<Ingredient> listModel;
  private JList<Ingredient> ingredientList;
  private ActionListener listener;

  public SubstitutionWindow(Substitution substitution, ActionListener listener)
  {
    this.substitution = substitution;
    this.listener = listener;
    initializeFrame();
  }

  /**
   * Puts all parts of the window together.
   */
  private void initializeFrame()
  {
    setTitle(STRINGS.getString("Substitution"));
    setSize(400, 300);
    setLayout(new BorderLayout());
    add(createPanel(), BorderLayout.CENTER);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
  }

  /**
   * Creates the panel with which to add all the information to.
   */
  private JPanel createPanel()
  {
    JPanel panel = new JPanel();
    panel.setLayout(new BorderLayout());

    // Center Panel for the List
    listModel = new DefaultListModel<>();
    updateListModel();
    ingredientList = new JList<>(listModel);
    JScrollPane scrollPane = new JScrollPane(ingredientList);
    panel.add(scrollPane, BorderLayout.CENTER);

    // Bottom Panel for buttons
    JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

    // Add Ingredient Button
    JButton addButton = new JButton(STRINGS.getString("AddIngredient"));
    addButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        addIngredient();
      }
    });

    // Set Primary Button
    JButton setPrimaryButton = new JButton(STRINGS.getString("SetPrimary"));
    setPrimaryButton.setActionCommand("newPrimary");
    setPrimaryButton.addActionListener(listener);
    setPrimaryButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        setPrimaryIngredient();
      }
    });

    // Remove Ingredient Button
    JButton removeButton = new JButton(STRINGS.getString("RemoveIngredient"));
    removeButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        removeSelectedIngredient();
      }
    });

    bottomPanel.add(addButton);
    bottomPanel.add(setPrimaryButton);
    bottomPanel.add(removeButton); // Add the new button to the bottom panel
    panel.add(bottomPanel, BorderLayout.SOUTH);

    return panel;
  }

  /**
   * Updates the list model to reflect the current state of ingredients and the primary.
   */
  private void updateListModel()
  {
    listModel.clear();
    listModel.addElement(substitution.getPrimary()); // Primary ingredient comes first.
    for (Ingredient i : substitution.getIngredients())
    {
      if (!i.equals(substitution.getPrimary()))
      {
        listModel.addElement(i);
      }
    }
  }

  /**
   * Adds an ingredient to the list model and substitution.
   */
  private void addIngredient()
  {
    String name = JOptionPane.showInputDialog(this, STRINGS.getString("EnterIngredientName"));
    if (name != null && !name.isBlank())
    {
      name = name.toUpperCase().replace(" ", "_");
      if (!IngredientFile.ingredients.keySet().contains(name))
      {
        AddIngredientWindow ingredientWindow = new AddIngredientWindow();
        ingredientWindow.setName(name);
        ingredientWindow.setVisible(true);

        if (IngredientFile.ingredients.keySet().contains(name))
        {
          Ingredient ingredient = new Ingredient(name, substitution.getPrimary().getDetails(),
              substitution.getPrimary().getIngredientAmount(),
              substitution.getPrimary().getUnitOfMeasurement());
          substitution.addIngredient(ingredient);
          updateListModel();
        }
      }
      else
      {
        Ingredient ingredient = new Ingredient(name, substitution.getPrimary().getDetails(),
            substitution.getPrimary().getIngredientAmount(),
            substitution.getPrimary().getUnitOfMeasurement());
        substitution.addIngredient(ingredient);
        updateListModel();
      }
    }
  }

  /**
   * Sets the selected ingredient as the primary ingredient.
   */
  private void setPrimaryIngredient()
  {
    Ingredient selectedIngredient = ingredientList.getSelectedValue();
    if (selectedIngredient != null)
    {
      substitution.setPrimary(selectedIngredient);
      updateListModel(); // Update list to show the new primary at the top.
    }
    System.out.println("Primary is now: " + substitution.getPrimary().getName());
  }
  
  /**
   * Removes the selected ingredient from the substitution.
   */
  private void removeSelectedIngredient() {
      Ingredient selectedIngredient = ingredientList.getSelectedValue();
      if (selectedIngredient != null) {
          if (selectedIngredient.equals(substitution.getPrimary())) {
              // Do nothing, cannot remove primary
          } else {
              substitution.remove(selectedIngredient);
              updateListModel(); // Update the list after removal
          }
      } else {
          JOptionPane.showMessageDialog(this, STRINGS.getString("NoIngredientSelected"), 
              STRINGS.getString("Error"), JOptionPane.ERROR_MESSAGE);
      }
  }


  // public static void main(String[] args)
  // {
  // // Create a sample substitution and show the window
  // Ingredient primary = new Ingredient("EGG", "", 1.0, Unit.INDIVIDUAL);
  // Substitution substitution = new Substitution(primary);
  // substitution.addIngredient(new Ingredient("SUGAR", "", 1.0, Unit.INDIVIDUAL));
  // SwingUtilities.invokeLater(() -> {
  // SubstitutionWindow window = new SubstitutionWindow(substitution);
  // window.setVisible(true);
  // });
  // }
}
