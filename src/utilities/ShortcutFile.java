package utilities;

import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

import gui.MainWindowController;

/**
 * Reads writes and creates shortcuts.
 * 
 * @author Patrick Jabalee and Sheldon Phillips
 */
public class ShortcutFile
{

  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  static final Locale LOCALE = Locale.getDefault();

  public static InputMap inputs = new InputMap();
  public static ActionMap actions = new ActionMap();

  private static MainWindowController control;

  /**
   * Creates a shortcut.
   * 
   * @param newKeyStroke
   *          the keystroke for the shortcut
   * @param shortcutCommand
   *          the functionality of the shortcut
   */
  public static void createShortcut(KeyStroke newKeyStroke, String shortcutCommand)
  {
    inputs.put(newKeyStroke, shortcutCommand);

    ShortcutFile.actions.put(shortcutCommand, new AbstractAction()
    {
      private static final long serialVersionUID = 1L;

      public void actionPerformed(ActionEvent e)
      {
        control.actionPerformed(new ActionEvent(e.getSource(), e.getID(), shortcutCommand));
      }
    });
  }

  /**
   * Writes the saved shortcuts to a file.
   * 
   * @param file
   *          the file to write to
   */
  public static void writeShortcutsToFile(File file)
  {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false)))
    {
      KeyStroke[] keys = inputs.keys();
      if (keys != null)
      { // keys can be null if no mappings exist
        for (KeyStroke key : keys)
        {
          String value = (String) inputs.get(key);
          writer.write(key + "|" + value);
          writer.newLine();
        }
      }
    }
    catch (IOException e)
    {
      System.out.println("Error saving shortcuts: " + e.getMessage());
    }
  }

  /**
   * Reads shortcuts from a file and loads them into the system.
   * 
   * @param file
   *          the file to read from
   * @param mainWindowPanel
   *          the mainwindow that the shortcuts work on
   * @param controller
   *          the action listener that the shortcuts work with
   * @throws IOException
   *           if there is an error reading
   */
  public static void readShortcutsToFile(File file, JPanel mainWindowPanel,
      MainWindowController controller) throws IOException
  {

    // set panel and controller
    control = controller;
    // Set the input and action map
    inputs = mainWindowPanel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
    actions = mainWindowPanel.getActionMap();

    BufferedReader reader = new BufferedReader(new FileReader(file));
    String line;
    while ((line = reader.readLine()) != null)
    {
      if (line.equals(""))
      {
        continue;
      }
      String[] info = line.split("\\|");
      KeyStroke newKeyStroke = KeyStroke.getKeyStroke(info[0]); // The key stroke
      String shortcutCommand = info[1]; // the shortcut command

      createShortcut(newKeyStroke, shortcutCommand);

    }
    reader.close();
  }
}
