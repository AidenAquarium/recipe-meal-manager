package gui;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ShortcutsWindow extends JFrame
{

  /**
   * 
   */
  private static final long serialVersionUID = 1L;
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  
//  private JPanel panel;
  
  private JTextField shortcutKeyTextField;
  private JComboBox<String> shortcutCommandDropDown;
  
  private String shortcutKeys = null;
  private String shortcutCommand = null;
  
  private JPanel mainWindowPanel;
  
  public ShortcutsWindow(JPanel mainWindowPanel) 
  {
    super(STRINGS.getString("Shortcuts_Window"));
    setSize(750, 100);
    setLayout(new FlowLayout(FlowLayout.LEFT));
//    panel = new JPanel();
//    panel.setLayout(new FlowLayout(FlowLayout.LEFT));
    formatPanel();
    this.mainWindowPanel = mainWindowPanel;
  }
  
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
        STRINGS.getString("Exit_Program"),
        STRINGS.getString("Open_Recipe_Editor"),
        STRINGS.getString("Open_Meal_Editor"),
        STRINGS.getString("Open_Recipe_Searcher"),
        STRINGS.getString("Open_Meal_Searcher"),
        STRINGS.getString("Open_Shopping_List_Viewer"),
        STRINGS.getString("Open_Process_Viewer"),
        STRINGS.getString("Open_Calorie_Calculator"),
        STRINGS.getString("Open_Units_Converter"),
        // uncomment this when preferences window is done
        // STRINGS.getString("Open_Preferences_Window"),
        STRINGS.getString("Open_Shortcuts_Window"),
        STRINGS.getString("Open_User_Guide")
    };
    HashMap<String, String> commandActions = new HashMap<>();
    commandActions.put(STRINGS.getString("Exit_Program"), "EXIT");
    commandActions.put(STRINGS.getString("Open_Recipe_Editor"), "RECIPE");
    commandActions.put(STRINGS.getString("Open_Meal_Editor"), "MEAL");
    commandActions.put(STRINGS.getString("Open_Recipe_Searcher"), "RECIPES");
    commandActions.put(STRINGS.getString("Open_Meal_Searcher"), "MEALS");
    commandActions.put(STRINGS.getString("Open_Shopping_List_Viewer"), "SHOPPING");
    commandActions.put(STRINGS.getString("Open_Process_Viewer"), "PROCESS");
    commandActions.put(STRINGS.getString("Open_Calorie_Calculator"), "CALCALC");
    commandActions.put(STRINGS.getString("Open_Units_Converter"), "UNITSCONV");
    // uncomment this when preferences window is done
    // commandActions.put(STRINGS.getString("Open_Preferences_Window"), );
    commandActions.put(STRINGS.getString("Open_Shortcuts_Window"), "SHORTCUTS");
    commandActions.put(STRINGS.getString("Open_User_Guide"), "USERGUIDE");
    
    
    shortcutCommandDropDown = new JComboBox<>(commandOptions);
    shortcutCommandDropDown.setPreferredSize(new Dimension(100, 20));
    shortcutCommandDropDown.setMaximumSize(new Dimension(100, 20));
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
        updateShortcutKeys();

        InputMap inputs = mainWindowPanel.getInputMap();
        ActionMap actions = mainWindowPanel.getActionMap();
      }
    });
    
    add(shortcutKeysText);
    add(shortcutKeyTextField);
    add(commandDropDownText);
    add(shortcutCommandDropDown);
    add(addShortcutButton);
  }
  
  // TODO add a call to this method when whatever button makes the shortcut is pressed
  private void updateShortcutKeys()
  {
    shortcutKeys = shortcutKeyTextField.getText();
  }

}
