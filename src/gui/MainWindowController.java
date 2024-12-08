package gui;

import java.awt.Desktop;
import java.awt.FileDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.ResourceBundle;

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;

import UserGuides.ResourceCopier;
import utilities.Cuisine;
import utilities.FileUtils;
import utilities.IngredientFile;
import utilities.Inventory;
import utilities.ShortcutFile;
import utilities.UnitTypeFile;

/**
 * The controller for the main window that handles all the action listeners
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 1
 */
public class MainWindowController implements ActionListener
{
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");

  ToolsFrame toolsFrame;
  private boolean exists;

  // Create the file Dialog for the viewers:
  FilenameFilter fileFilter;
  FileDialog fileDialog;

  JPanel mainWindowPanel;

  /**
   * The constructor for the controller.
   * 
   * @param mainWindowPanel the panel this controller controls
   */
  public MainWindowController(JPanel mainWindowPanel)
  {
    exists = false;
    fileFilter = new FilenameFilter()
    {
      @Override
      public boolean accept(final File dir, final String name)
      {
        return name.endsWith(".mel") || name.endsWith(".rcp"); // file filters
      }
    };
    fileDialog = new FileDialog((JFrame) null); // the file dialog

    this.mainWindowPanel = mainWindowPanel; // the main window instance
  }

  /**
   * Deals with all actions performed on the main window.
   */
  public void actionPerformed(ActionEvent e)
  {

    String command = e.getActionCommand();

    // Deals with the exit button
    if (command.equals("EXIT"))
    {
      // writes the saved ingredients back to the Ingredients.txt
      File file = new File("Ingredients.txt");
      IngredientFile.writeIngredients(file);

      // writes the saved units back to the Units.txt
      File unitFile = new File("Units.txt");
      UnitTypeFile.writeUnits(unitFile);
      
      Inventory.save();
      
      File shortcutFile = new File("Shortcuts.txt");
      ShortcutFile.writeShortcutsToFile(shortcutFile);
      System.exit(0);

    }

    // Deals with the recipe button
    else if (command.equals("RECIPE"))
    {
      AbstractEditorFrame recipeEditor = new RecipeEditorFrame();
      recipeEditor.setVisible(true);
    }

    // Deals with the meal button
    else if (command.equals("MEAL"))
    {
      AbstractEditorFrame mealEditor = new MealEditorFrame();
      mealEditor.setVisible(true);
    }

    // Deals with the recipes button
    else if (command.equals("RECIPES"))
    {
      // Create a file chooser instance
      JFileChooser directoryChooser = new JFileChooser();

      // Set the file selection mode to directories only
      directoryChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

      // Optionally, disable the selection of the 'All Files' option
      directoryChooser.setAcceptAllFileFilterUsed(false);

      // Show the dialog and wait for the user to select a directory
      int returnValue = directoryChooser.showOpenDialog(null);
      if (returnValue == JFileChooser.APPROVE_OPTION)
      {
        File selectedDirectory = directoryChooser.getSelectedFile();
        AbstractSearchWindow recipeWindow;
        try
        {
          recipeWindow = new RecipeSearch(selectedDirectory.getAbsolutePath());
          recipeWindow.setVisible(true);
        }
        catch (IOException e1)
        {
          // TODO Auto-generated catch block
          e1.printStackTrace();
        }
        // recipeWindow.setVisible(true);
      }
      else
      {
        if (returnValue == JFileChooser.APPROVE_OPTION)
        {
          File selectedDirectory = directoryChooser.getSelectedFile();
          AbstractSearchWindow recipeWindow;
          try
          {
            recipeWindow = new RecipeSearch(selectedDirectory.getAbsolutePath());
            recipeWindow.setVisible(true);
          }
          catch (IOException e1)
          {
            // TODO Auto-generated catch block
            e1.printStackTrace();
          }
        }
      }
    }

    // Deals with the meals button
    else if (command.equals("MEALS"))
    {
      // Create a file chooser instance
      JFileChooser directoryChooser = new JFileChooser();

      // Set the file selection mode to directories only
      directoryChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

      // Optionally, disable the selection of the 'All Files' option
      directoryChooser.setAcceptAllFileFilterUsed(false);

      // Show the dialog and wait for the user to select a directory
      int returnValue = directoryChooser.showOpenDialog(null);
      if (returnValue == JFileChooser.APPROVE_OPTION)
      {
        File selectedDirectory = directoryChooser.getSelectedFile();
        AbstractSearchWindow mealWindow;
        try
        {
          mealWindow = new MealSearch(selectedDirectory.getAbsolutePath());
          mealWindow.setVisible(true);
        }
        catch (IOException e1)
        {
          // TODO Auto-generated catch block
          e1.printStackTrace();
        }
        // mealWindow.setVisible(true);
      }
      else
      {
        if (returnValue == JFileChooser.APPROVE_OPTION)
        {
          File selectedDirectory = directoryChooser.getSelectedFile();
          AbstractSearchWindow mealWindow;
          try
          {
            mealWindow = new MealSearch(selectedDirectory.getAbsolutePath());
            mealWindow.setVisible(true);
          }
          catch (IOException e1)
          {
            // TODO Auto-generated catch block
            e1.printStackTrace();
          }
        }
      }
    }

    // Deals with the shopping button
    else if (command.equals("SHOPPING"))
    {
      fileDialog.setFilenameFilter(fileFilter); // pass the file filter to the file dialog
      fileDialog.setVisible(true); // Show the dialog

      // Get the selected file path
      String filePath = fileDialog.getDirectory() + File.separator + fileDialog.getFile();
      System.out.println(filePath);
      if (fileDialog.getFile() == null || fileDialog.getDirectory() == null)
      {
        return;
      }

      try
      {
        Cuisine c = FileUtils.read(filePath);
        @SuppressWarnings("unused")
        ShoppingListViewer shoppingViewer = new ShoppingListViewer(c);
        shoppingViewer.requestFocus();
      }
      catch (ClassNotFoundException cnfe)
      {
        JOptionPane.showMessageDialog(null, "Couldn't find file");
      }
      catch (IOException io)
      {
        JOptionPane.showMessageDialog(null, "Invalid file");
      }
    }

    // Deals with the process button
    else if (command.equals("PROCESS"))
    {

      fileDialog.setFilenameFilter(fileFilter); // pass the file filter to the file dialog
      fileDialog.setVisible(true); // Show the dialog

      // Get the selected file path
      String filePath = fileDialog.getDirectory() + File.separator + fileDialog.getFile();
      if (fileDialog.getFile() == null || fileDialog.getDirectory() == null)
      {
        return;
      }

      try
      {
        Cuisine c = FileUtils.read(filePath);
        @SuppressWarnings("unused")
        ProcessViewer processViewer = new ProcessViewer(c);
        processViewer.requestFocus();
      }
      catch (ClassNotFoundException cnfe)
      {
        JOptionPane.showMessageDialog(null, "Couldn't find file");
      }
      catch (IOException io)
      {
        JOptionPane.showMessageDialog(null, "Invalid file");
      }
    }
    else if (command.equals("INVENTORY"))
    {
      InventoryWindow inventoryWindow = InventoryWindow.createInstance();
      inventoryWindow.setFocusable(true);

    }

    // Deals with the calorie calculator button
    else if (command.equals("CALCALC"))
    {
      toolsFrame = CalorieCalculatorWindow.createInstance();
      toolsFrame.setIngredientDropDown();
      toolsFrame.setUnitDropDowns();
      toolsFrame.setVisible(true);
    }

    // Deals with the unit converter button
    else if (command.equals("UNITSCONV"))
    {
      toolsFrame = UnitConverterWindow.createInstance();
      toolsFrame.setIngredientDropDown();
      toolsFrame.setUnitDropDowns();
      toolsFrame.setVisible(true);
    }

    // Deals with the shortcuts button
    else if (command.equals("SHORTCUTS"))
    {
      ShortcutsWindow shortWin = new ShortcutsWindow();
      shortWin.setVisible(true);
    }
    else if (command.equals("PREFERENCES"))
    {
      PreferencesWindow preferenceWindow = new PreferencesWindow();
      preferenceWindow.setDropDown();
      preferenceWindow.setVisible(true);
    }

    // Deals with the user guide button
    else if (command.equals("USERGUIDE"))
    {
      String htmlFilePath = "User_guide_en_US.html";
      Locale defaultLocale = Locale.getDefault();
      String languageCode = defaultLocale.getLanguage();
      if (languageCode.equals("es"))
      {
        htmlFilePath = "User_guide_es_MX.html";

      }
      else if (languageCode.equals("it"))
      {
        htmlFilePath = "User_guide_it_IT.html";
      }

      try
      {
        Path tempDirectory = ResourceCopier.copyResourcesToTemp("test", "Guides");
        Path htmlFile = tempDirectory.resolve(htmlFilePath);

        if (Files.exists(htmlFile))
        {
          Desktop desktop = Desktop.getDesktop();
          desktop.browse(htmlFile.toUri());
        }
      }
      catch (IOException | URISyntaxException e11)
      {
        e11.printStackTrace();
      }
    }
    else if (command.equals("ABOUT"))
    {
      JOptionPane.showMessageDialog(null, STRINGS.getString("names"));
    }
  }

  public void keyCommands()
  {

  }
}
