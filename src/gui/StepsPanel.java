package gui;

import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.net.URL;
import java.util.ArrayList;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import utilities.*;

/**
 * Steps Panel Used in RecipeEditor.
 * 
 * @author Aiden Aquino
 * @version 10/28/2024
 */
public class StepsPanel extends AbstractEditorPanel implements MouseListener
{

  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale LOCALE = Locale.getDefault();

  private static final long serialVersionUID = 1L;

  JComboBox<String> stepsActionCombo; // Steps Action input Box
  JComboBox<String> stepsOnCombo; // Steps "On" input box
  JComboBox<String> stepsUtensilCombo; // Steps Utensil Combo
  JTextField stepsDetailsTextField; // Steps Details input field
  JTextField stepsTimingTextField; // Steps Details input field

  JButton stepsAddButton; // Add Button
  JButton deleteButton; // Delete Button
  JScrollPane scrollPane; // Scroll Pane with elements
  JButton moveUpButton; // Button that indicates a step to move up
  JButton moveDownButton; // Button that indicates a step to move down

  JList<String> itemsList;
  Vector<String> items;

  ArrayList<Utensil> utensils;
  ArrayList<Step> steps;

  private RecipeEditorFrame frame;

  /*
   * Command Strings
   */
  private final String upStr = "Up";
  private final String downStr = "Down";

  // Repeat Strings
  private final String colonspace = ": ";
  private final String space = " ";
  private final String commaspace = ", ";

  private final String detailsStr = STRINGS.getString("Details");
  private final String addStr = STRINGS.getString("Add");
  private final String deleteStr = STRINGS.getString("Delete");
  private final String actionStr = STRINGS.getString("Action");
  private final String onStr = STRINGS.getString("On");
  private final String stepsStr = STRINGS.getString("Steps");
  private final String utensilStr = STRINGS.getString("Utensil");
  private final String valueStr = STRINGS.getString("Value");
  private final String timingStr = STRINGS.getString("Timing");
  private final String thecontentofStr = STRINGS.getString("the_contents_of");
  private final String intheStr = STRINGS.getString("in_the");
  private final String thecontentsoftheStr = STRINGS.getString("the_contents_of_the");

  private final String commaStr = ", ";
  private final String spaceStr = " ";
  private final String inThe = " in the ";

  /**
   * Constructs a StepsPanel.
   * 
   * @param frameDimension
   *          dimension of the frame its getting added to.
   * @param frame
   *          frame this panel is on
   */
  public StepsPanel(final Dimension frameDimension, final RecipeEditorFrame frame)
  {
    this.frame = frame;

    utensils = new ArrayList<Utensil>();
    steps = new ArrayList<Step>();
    items = new Vector<String>();
    itemsList = new JList<String>(items);
    itemsList.addMouseListener(this);

    // Panel Layout Stuff
    setBorder(
        BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.BLACK), stepsStr));
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    // Create the Container that has Action, On, Utensil Details fields + add button
    Container topContainer = new Container();
    topContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    add(topContainer);

    // Creating the Action Container
    JLabel stepsLabelTemp = new JLabel(actionStr + colonspace);
    stepsActionCombo = new JComboBox<String>(); // Combo Box where the user inputs data
    populateActionCombo(stepsActionCombo);
    stepsActionCombo.setPreferredSize(
        new Dimension(frameDimension.width / 8, stepsLabelTemp.getPreferredSize().height));
    Container actionContainer = formatTextComboBox(stepsLabelTemp, stepsActionCombo);
    topContainer.add(actionContainer);
    
    // Creating the On Container
    stepsLabelTemp = new JLabel(onStr + colonspace);
    stepsOnCombo = new JComboBox<String>();
    stepsOnCombo.setPreferredSize(
        new Dimension(frameDimension.width / 10, stepsLabelTemp.getPreferredSize().height));
    Container onContainer = formatTextComboBox(stepsLabelTemp, stepsOnCombo);
    topContainer.add(onContainer);

    // Creating the Utensil Container
    stepsLabelTemp = new JLabel(utensilStr + colonspace);
    stepsUtensilCombo = new JComboBox<String>();
    stepsUtensilCombo.setPreferredSize(
        new Dimension(frameDimension.width / 9, stepsLabelTemp.getPreferredSize().height));
    Container utensilContainer = formatTextComboBox(stepsLabelTemp, stepsUtensilCombo);
    topContainer.add(utensilContainer);

    // Creating the Details Container
    stepsLabelTemp = new JLabel(detailsStr);
    stepsDetailsTextField = new JTextField();
    stepsDetailsTextField.setPreferredSize(
        new Dimension(frameDimension.width / 12, stepsLabelTemp.getPreferredSize().height));
    Container ingredientDetailsContainer = formatTextInputContainer(stepsLabelTemp,
        stepsDetailsTextField);
    topContainer.add(ingredientDetailsContainer);

    // Creating the Timing Container
    stepsLabelTemp = new JLabel(timingStr);
    stepsTimingTextField = new JTextField();
    stepsTimingTextField.setPreferredSize(
        new Dimension(frameDimension.width / 12, stepsLabelTemp.getPreferredSize().height));
    Container timingContainer = formatTextInputContainer(stepsLabelTemp, stepsTimingTextField);
    topContainer.add(timingContainer);

    // Creating the Add Button
    stepsAddButton = new JButton(addStr);
    stepsAddButton.setActionCommand(addStr);
    stepsAddButton.addActionListener(this);

    stepsAddButton.setPreferredSize(
        new Dimension(frameDimension.width / 10, stepsLabelTemp.getPreferredSize().height));
    formatButton(stepsAddButton);
    topContainer.add(stepsAddButton);

    // Creating the Container with the scrollable interface and delete button
    Container deleteReorderContainer = new Container();
    deleteReorderContainer.setLayout(new FlowLayout(FlowLayout.LEFT));

    URL iconURL = getClass().getResource("/icons/keyboard_arrow_up_24dp_434343.png");
    ImageIcon imageIcon = new ImageIcon(iconURL);
    Image scaledImage = imageIcon.getImage().getScaledInstance(20, 20, Image.SCALE_FAST);
    ImageIcon scaledIcon = new ImageIcon(scaledImage);
    moveUpButton = new JButton(scaledIcon);

    iconURL = getClass().getResource("/icons/keyboard_arrow_down_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    scaledImage = imageIcon.getImage().getScaledInstance(20, 20, Image.SCALE_FAST);
    scaledIcon = new ImageIcon(scaledImage);
    moveDownButton = new JButton(scaledIcon);

    Container buttonsContainer = new Container();
    buttonsContainer.setLayout(new BoxLayout(buttonsContainer, BoxLayout.Y_AXIS));
    deleteReorderContainer.add(buttonsContainer);
    moveUpButton.setActionCommand(upStr);
    moveDownButton.setActionCommand(downStr);

    moveUpButton.addActionListener(this);
    moveDownButton.addActionListener(this);

    deactivateMoveButtons();

    formatButton(moveUpButton);
    formatButton(moveDownButton);
    moveUpButton.setPreferredSize(new Dimension(25, 25));
    moveDownButton.setPreferredSize(new Dimension(25, 25));

    buttonsContainer.add(moveUpButton);
    buttonsContainer.add(moveDownButton);

    deleteButton = new JButton(deleteStr); // Delete Button
    deleteButton.setActionCommand(deleteStr);
    deleteButton.addActionListener(this);

    scrollPane = new JScrollPane(itemsList); // Placeholder Scrollable
    scrollPane.setPreferredSize(
        new Dimension(frameDimension.width - frameDimension.width / 3, frameDimension.height / 7));

    deleteReorderContainer.add(createScrollDeleteContainer(scrollPane, deleteButton));
    add(deleteReorderContainer);

  }

  /**
   * Adds an Ingredient to the combo box.
   * 
   * @param ingredient
   *          ingredient
   */
  public void addIngredient(final Ingredient ingredient)
  {
    Utensil utensil = new Utensil(ingredient.getName(), ingredient.getDetails());
    stepsOnCombo.addItem(utensil.toString());
    utensils.add(utensil);
    stepsOnCombo.setSelectedItem(null);

  }
  
  /**
   * Adds a Recipe to the combobox.
   * 
   * @param recipe
   */
  public void addRecipe(final Recipe recipe)
  {
    Utensil utensil = new Utensil(recipe.getName(), "Recipe");
    stepsOnCombo.addItem(utensil.toString());
    utensils.add(utensil);
    stepsOnCombo.setSelectedItem(null);
  }

  /**
   * Adds an Ingredient to the combo box.
   * 
   * @param utensil
   *          utensil
   */
  public void addUtensil(final Utensil utensil)
  {
    stepsOnCombo.addItem(utensil.toString());
    stepsUtensilCombo.addItem(utensil.toString());
    stepsUtensilCombo.setSelectedItem(null);
    stepsOnCombo.setSelectedItem(null);

    utensils.add(utensil);
  }

  /**
   * Deletes an Ingredient from the combo box.
   * 
   * @param ingredient
   *          ingredient
   */
  public void deleteIngredient(final Ingredient ingredient)
  {

    Utensil parsedIngredient = new Utensil(ingredient.getName(), ingredient.getDetails());

    deleteUtensil(parsedIngredient.toString());
    stepsOnCombo.setSelectedItem(null);
    stepsOnCombo.updateUI();
  }
  
  /**
   * Deletes a Recipe from the combo box.
   * 
   * @param recipe
   */
  public void deleteRecipe(final Recipe recipe) 
  {
    Utensil parsedRecipe = new Utensil(recipe.getName(), "Recipe");
    deleteUtensil(parsedRecipe.toString());
    stepsOnCombo.setSelectedItem(null);
    stepsOnCombo.updateUI();
  }

  /**
   * Deletes an Ingredient to the combo box.
   * 
   * @param utensil
   *          utensil
   */
  public void deleteUtensil(final String utensil)
  {
    stepsUtensilCombo.removeItem(utensil);
    stepsOnCombo.removeItem(utensil);
    frame.activateButtons();
    stepsUtensilCombo.updateUI();
  }

  private void populateActionCombo(final JComboBox<String> actionCombo)
  {
    String[] actionStuff = {STRINGS.getString("put"), STRINGS.getString("saute"),
        STRINGS.getString("melt"), STRINGS.getString("simer"), STRINGS.getString("heat"),
        STRINGS.getString("ignite"), STRINGS.getString("boil"), STRINGS.getString("drain"),
        STRINGS.getString("cook"), STRINGS.getString("bake"), STRINGS.getString("dip")};
    for (String currStr : actionStuff)
    {
      actionCombo.addItem(currStr);
    }
    actionCombo.setSelectedItem(null);
  }

  /**
   * If full is true it resets everything, if full is false, it resets only the text fields.
   * 
   * @param full
   *          whether it wants a full reset or not.
   */
  public void reset(final boolean full)
  {
    if (full)
    {
      items.clear();
      itemsList.updateUI();
      
      stepsOnCombo.removeAllItems();
      stepsOnCombo.updateUI();
      
      stepsUtensilCombo.removeAllItems();
      stepsUtensilCombo.updateUI();
      
      utensils.clear();
      steps.clear();
    }

    stepsActionCombo.setSelectedItem(null);
    stepsOnCombo.setSelectedItem(null);
    stepsUtensilCombo.setSelectedItem(null);

    
    stepsDetailsTextField.setText(null);
    stepsTimingTextField.setText(null);
    deactivateMoveButtons();
  }

  @Override
  public void reset()
  {
    reset(false);
  }

  private boolean checkInvalid()
  {
    String invalid = "";

    if (stepsActionCombo.getSelectedItem() == null)
      invalid += actionStr + space + valueStr;

    if (stepsOnCombo.getSelectedItem() == null)
    {
      if (invalid.length() != 0)
        invalid += commaspace;
      invalid += onStr + space + valueStr;
    }

    if (stepsUtensilCombo.getSelectedItem() == null)
    {
      if (invalid.length() != 0)
        invalid += commaspace;
      invalid += utensilStr + space + valueStr;
    }
    String timingTextFieldStr = stepsTimingTextField.getText();
    if (!timingTextFieldStr.equals("") && Integer.parseInt(timingTextFieldStr) <= 0)
    {
      if (invalid.length() != 0)
        invalid += commaspace;
      invalid += STRINGS.getString("timegreaterthan0");
    } 

    if (invalid.length() != 0)
    {
      JOptionPane.showMessageDialog(this,
          STRINGS.getString("Please_Input_a_valid") + colonspace + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }

  @Override
  public void actionPerformed(final ActionEvent e)
  {
    String command = e.getActionCommand();
    if (command.equals(addStr))
    {

      if (testInvalid())
        return;

      Utensil sourceUtensil = null;
      Utensil destinationUtensil = null;
      String action = (String) stepsActionCombo.getSelectedItem();
      String details = (String) stepsDetailsTextField.getText();
      String timing = (String) stepsTimingTextField.getText();

      for (Utensil currUtensil : utensils)
      {
        if (stepsOnCombo.getSelectedItem().equals(currUtensil.toString()))
        {
          sourceUtensil = currUtensil;
        }

        if (stepsUtensilCombo.getSelectedItem().equals(currUtensil.toString()))
        {
          destinationUtensil = currUtensil;
        }
      }

      String stepsStrTemp = "";
      String contents = space + thecontentofStr + space;
      if (sourceUtensil.toString().equals(destinationUtensil.toString()))
      {
        stepsStrTemp = action + contents + sourceUtensil.toString() + space + details + space
            + timing;
      }
      else
      {
        stepsStrTemp = action + contents + sourceUtensil.toString() + space + intheStr
            + destinationUtensil.toString() + space + details + space + timing;
      }

      if (items.contains(stepsStrTemp))
      {
        JOptionPane.showMessageDialog(this, STRINGS.getString("Item_Already_Inserted"));
        return;
      }

      stepsAdd();
    }
    else if (command.equals(deleteStr))
    {
      // Delete Item
      deleteItems();
    }
    else if (command.equals(upStr))
    {
      moveStepsUp();
    }
    else if (command.equals(downStr))
    {
      moveStepsDown();
    }
  }

  private void moveStepsUp()
  {
    int[] indices = itemsList.getSelectedIndices();

    for (int i = 0; i < indices.length; i++)
    {
      String currStep = items.get(indices[i]);
      items.remove(indices[i]);
      items.add(indices[i] - 1, currStep);
      indices[i]--;
    }

    itemsList.setSelectedIndices(indices);
    updateMoveButtons();
    itemsList.updateUI();
  }

  private void moveStepsDown()
  {
    int[] indices = itemsList.getSelectedIndices();

    for (int i = 0; i < indices.length; i++)
    {
      String currStep = items.get(indices[i]);
      items.remove(indices[i]);
      items.add(indices[i] + 1, currStep);
      indices[i]++;
    }

    itemsList.setSelectedIndices(indices);
    updateMoveButtons();
    itemsList.updateUI();
  }

  private void stepsAdd()
  {
    // Checks if all needed fields have a value
    if (checkInvalid())
      return;

    Utensil sourceUtensil = null;
    Utensil destinationUtensil = null;
    String action = (String) stepsActionCombo.getSelectedItem();
    String details = (String) stepsDetailsTextField.getText();
    int timing;
    if (stepsTimingTextField.getText().equals(""))
    {
      timing = -1;
    }
    else
    {
      timing = Integer.parseInt(stepsTimingTextField.getText());
    }

    /*
     * Get the destination utensil and source utensil.
     */
    for (Utensil currUtensil : utensils)
    {
      if (stepsOnCombo.getSelectedItem().equals(currUtensil.toString()))
      {
        sourceUtensil = currUtensil;
      }

      if (stepsUtensilCombo.getSelectedItem().equals(currUtensil.toString()))
      {
        destinationUtensil = currUtensil;
      }
    }

    /*
     * Format the string based on if the source and destination utensil are the same or not.
     */
    String stepsStr = "";
    String contents = " the contents of ";
    if (timing != -1)
    {

    }
    if (sourceUtensil.toString().equals(destinationUtensil.toString()))
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + details;

    }
    else
    {
      stepsStr = action + contents + sourceUtensil.toString() + spaceStr + inThe
          + destinationUtensil.toString() + spaceStr + details;
    }

    if (items.contains(stepsStr))
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("Item_Already_Inserted"));
      return;
    }

    // Add Item
    frame.addStep(sourceUtensil, destinationUtensil, action, details, timing);
  }

  /**
   * Adds an item to steps panel.
   * 
   * @param sourceUtensil
   * @param destinationUtensil
   * @param action
   * @param details
   * @param timing
   */
  public void addItem(final Utensil sourceUtensil, final Utensil destinationUtensil,
      final String action, final String details, final int timing)
  {

    // " the contents of the "
    String contents = space + thecontentsoftheStr + space;
    String stepsStrTemp = ""; // Holds the string to be added
    String tempTimingStr = "";
    if (timing != -1)
    {
      tempTimingStr += " " + timing;
    }

    if (sourceUtensil.toString().equals(destinationUtensil.toString()))
    {
      stepsStrTemp = action + contents + sourceUtensil.toString() + space + details + tempTimingStr;
    }
    else
    {
      stepsStrTemp = action + contents + sourceUtensil.toString() + space + intheStr + space
          + destinationUtensil.toString() + space + details + tempTimingStr;
    }

    Step addedStep = new Step(sourceUtensil, destinationUtensil,
          action, details, steps.size() + 1, timing);
    
    if (items.contains(stepsStrTemp))
      return;

    if (items.contains(stepsStrTemp))
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("Item_already_Inserted"));
      return;
    }

    steps.add(addedStep);
    items.add(stepsStrTemp);
    itemsList.setSelectedValue(null, getFocusTraversalKeysEnabled());
    reset();
    itemsList.updateUI();
  }

  /**
   * Gets the Steps currently input in this panel.
   * 
   * @return steps array
   */
  public ArrayList<Step> getSteps()
  {
    return steps;
  }

  private void deleteItems()
  {
    int[] indices = itemsList.getSelectedIndices();

    if (indices.length == 0 || items.size() == 0)
    {
      JOptionPane.showMessageDialog(this, STRINGS.getString("No_Selected_Items_to_Delete"));
      return;
    }
    for (int i = indices.length - 1; i >= 0; i--)
    {
      items.remove(indices[i]);
      steps.remove(indices[i]);
    }

    itemsList.setSelectedIndex(0);
    itemsList.updateUI();
    frame.activateButtons();
  }

  private boolean testInvalid()
  {
    String invalid = "";
    if (stepsActionCombo.getSelectedItem() == null)
    {
      invalid += actionStr;
    }

    if (stepsOnCombo.getSelectedItem() == null)
    {
      if (invalid.length() != 0)
        invalid += commaStr;
      invalid += onStr;
    }

    if (stepsUtensilCombo.getSelectedItem() == null)
    {
      if (invalid.length() != 0)
        invalid += commaStr;
      invalid += utensilStr;
    }
    String timingTestStr = stepsTimingTextField.getText();
    if (!timingTestStr.equals("") && Integer.parseInt(timingTestStr) <= 0)
    {
      if (invalid.length() != 0)
        invalid += commaStr;
      invalid += timingStr;
    }

    if (invalid.length() != 0)
    {
      JOptionPane.showMessageDialog(this,
          STRINGS.getString("Please_Input_Values_in") + colonspace + invalid);
      return invalid.length() != 0;
    }
    return invalid.length() != 0;
  }

  @Override
  public void mouseClicked(final MouseEvent e)
  {
    updateMoveButtons();
  }

  private void updateMoveButtons()
  {
    deactivateMoveButtons();
    int[] selectedIndices = itemsList.getSelectedIndices();
    if (selectedIndices.length > 0 && selectedIndices.length != items.size())
    {
      for (int index : selectedIndices)
      {
        if (index == 0)
        {
          moveDownButton.setEnabled(true);
          return;
        }

        if (index == items.size() - 1)
        {
          moveUpButton.setEnabled(true);
          return;
        }
      }
      activateMoveButtons();
    }
  }

  private void activateMoveButtons()
  {
    moveUpButton.setEnabled(true);
    moveDownButton.setEnabled(true);
  }

  private void deactivateMoveButtons()
  {
    moveUpButton.setEnabled(false);
    moveDownButton.setEnabled(false);
  }

  @Override
  public void mousePressed(final MouseEvent e)
  {
    return;
  }

  @Override
  public void mouseReleased(final MouseEvent e)
  {
    return;
  }

  @Override
  public void mouseEntered(final MouseEvent e)
  {
    return;
  }

  @Override
  public void mouseExited(final MouseEvent e)
  {
    return;

  }

}
