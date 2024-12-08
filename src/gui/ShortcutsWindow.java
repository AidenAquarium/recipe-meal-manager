package gui;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

import utilities.ShortcutFile;

public class ShortcutsWindow extends JFrame
{

  /**
   * 
   */
  private static final long serialVersionUID = 1L;
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  public static InputMap inputs;
  public static ActionMap actions;
  
//  private JPanel panel;
  
  private JTextField shortcutKeyTextField;
  private JComboBox<String> shortcutCommandDropDown;
  
  private String shortcutKeys = null;
  private String shortcutCommand = null;
  

  /**
   * The constructor.
   */
  public ShortcutsWindow() 
  {
    super(STRINGS.getString("Shortcuts_Window"));
    setSize(850, 100);
    setLayout(new FlowLayout(FlowLayout.LEFT));
//    panel = new JPanel();
//    panel.setLayout(new FlowLayout(FlowLayout.LEFT));
    formatPanel();
  }
  
  /**
   * Creates the panel to put onto the frame.
   */
  private void formatPanel()
  {
    // do the stuff with the thing
    JLabel shortcutKeysText = new JLabel("Enter the keys for the shortcut: ");
    
    shortcutKeyTextField = new JTextField();
    shortcutKeyTextField.setPreferredSize(new Dimension(100, 20));
    shortcutKeyTextField.setMaximumSize(new Dimension(100, 20));
    shortcutKeyTextField.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent e) {
        updateShortcutKeys();
      }
    });
    
    JLabel commandDropDownText = new JLabel("Enter the function for the shortcut: ");
    
    // TODO add an empty selection to this
    String[] commandOptions = {
        "",
        STRINGS.getString("Exit_Program"),
        STRINGS.getString("Open_Recipe_Editor"),
        STRINGS.getString("Open_Meal_Editor"),
        STRINGS.getString("Open_Recipe_Searcher"),
        STRINGS.getString("Open_Meal_Searcher"),
        STRINGS.getString("Open_Shopping_List_Viewer"),
        STRINGS.getString("Open_Process_Viewer"),
        STRINGS.getString("Open_Calorie_Calculator"),
        STRINGS.getString("Open_Units_Converter"),
        STRINGS.getString("Open_Preferences_Window"),
        STRINGS.getString("Open_Shortcuts_Window"),
        STRINGS.getString("Open_User_Guide")
    };
    HashMap<String, String> commandActions = new HashMap<>();
    commandActions.put("", null);
    commandActions.put(STRINGS.getString("Exit_Program"), "EXIT");
    commandActions.put(STRINGS.getString("Open_Recipe_Editor"), "RECIPE");
    commandActions.put(STRINGS.getString("Open_Meal_Editor"), "MEAL");
    commandActions.put(STRINGS.getString("Open_Recipe_Searcher"), "RECIPES");
    commandActions.put(STRINGS.getString("Open_Meal_Searcher"), "MEALS");
    commandActions.put(STRINGS.getString("Open_Shopping_List_Viewer"), "SHOPPING");
    commandActions.put(STRINGS.getString("Open_Process_Viewer"), "PROCESS");
    commandActions.put(STRINGS.getString("Open_Calorie_Calculator"), "CALCALC");
    commandActions.put(STRINGS.getString("Open_Units_Converter"), "UNITSCONV");
    commandActions.put(STRINGS.getString("Open_Preferences_Window"), "PREFERENCES");
    commandActions.put(STRINGS.getString("Open_Shortcuts_Window"), "SHORTCUTS");
    commandActions.put(STRINGS.getString("Open_User_Guide"), "USERGUIDE");
    
    
    shortcutCommandDropDown = new JComboBox<>(commandOptions);
    shortcutCommandDropDown.setPreferredSize(new Dimension(200, 20));
    shortcutCommandDropDown.setMaximumSize(new Dimension(200, 20));
    shortcutCommandDropDown.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent e)
      {
        shortcutCommand = commandActions.get((String) shortcutCommandDropDown.getSelectedItem());
      }
    });
    
    JButton addShortcutButton = new JButton("Create Shortcut");
    addShortcutButton.addActionListener(new ActionListener() 
    {
      public void actionPerformed(ActionEvent e)
      {
        KeyStroke tempKey = KeyStroke.getKeyStroke(shortcutKeyTextField.getText());
        if (shortcutKeyTextField.getText().equals("") || tempKey == null)
        {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Enter_A_Valid_Keystroke"));
          return;
        }
        else if (shortcutCommandDropDown.getSelectedItem().equals(""))
        {
          JOptionPane.showMessageDialog(null, STRINGS.getString("Shortcut_Command_Cannot_Be_Null"));
          return;
        }
        
        ShortcutFile.createShortcut(tempKey, commandActions.get((String) shortcutCommandDropDown.getSelectedItem()));
        dispose();
      }
    });
    
    
    
    add(shortcutKeysText);
    add(shortcutKeyTextField);
    add(commandDropDownText);
    add(shortcutCommandDropDown);
    add(addShortcutButton);
  }
  
  /**
   * Updates the shortcutKeys.
   */
  private void updateShortcutKeys()
  {
    shortcutKeys = shortcutKeyTextField.getText();
  }
  
  /**
   * Returns the inputMap.
   * 
   * @return the input map
   */
  public InputMap getInputMap()
  {
    return inputs;
  }
  
  /**
   * Returns the action map.
   * 
   * @return the acion map
   */
  public ActionMap getActionMap()
  {
    return actions;
  }
  
}
