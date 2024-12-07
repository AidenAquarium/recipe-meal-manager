package utilities;

import java.awt.event.ActionEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.AbstractAction;
import javax.swing.InputMap;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import gui.ShortcutsWindow;

public class ShortcutFile
{
  
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale         LOCALE  = Locale.getDefault();
  
  private static InputMap inputs = 
  
  public static void createShortcut(KeyStroke newKeyStroke, String shortcutCommand)
  {
    if (newKeyStroke == null)
    {
      JOptionPane.showMessageDialog(null, STRINGS.getString("Enter_A_Valid_Keystroke"));
    }
    else if (shortcutCommand == null)
    {
      JOptionPane.showMessageDialog(null, STRINGS.getString("Shortcut_Command_Cannot_Be_Null"));
    }
    else
    {
      inputs.put(newKeyStroke, shortcutCommand);
      //System.out.println(newKeyStroke + shortcutCommand);
      actions.put(shortcutCommand, new AbstractAction()
      {
        private static final long serialVersionUID = 1L;

        public void actionPerformed(ActionEvent e)
        {
          controller.actionPerformed(new ActionEvent(e.getSource(), e.getID(), shortcutCommand));
        }
      });
      //System.out.println("should be added");
      
    }
  }
  
  public void writeShortcutsToFile(File file)
  {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
      
    }
    catch (IOException e)
    {
      System.out.println("Error writing shortcuts");
      e.printStackTrace();
    }
  }
}
