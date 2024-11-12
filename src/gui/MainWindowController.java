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

import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.filechooser.FileSystemView;
import utilities.Cuisine;
import utilities.FileUtils;

/**
 * The controller for the main window that handles all the action listeners
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 1
 */
public class MainWindowController implements ActionListener
{
  ToolsFrame toolsFrame;
  private boolean exists = false;

  // Create the file Dialog for the viewers:
  FilenameFilter fileFilter = new FilenameFilter()
  {
    @Override
    public boolean accept(final File dir, final String name)
    {
      return name.endsWith(".mel") || name.endsWith(".rcp"); // file filters
    }
  };
  FileDialog fileDialog = new FileDialog((JFrame) null); // the file dialog

  public void actionPerformed(ActionEvent e)
  {

    String command = e.getActionCommand();

    if (command.equals("EXIT"))
    {
      System.exit(0);
    }
    else if (command.equals("RECIPE"))
    {
      AbstractEditorFrame recipeEditor = new RecipeEditorFrame();
      recipeEditor.setVisible(true);
    }
    else if (command.equals("MEAL"))
    {
      AbstractEditorFrame mealEditor = new MealEditorFrame();
      mealEditor.setVisible(true);
    }
    else if (command.equals("RECIPES"))
    {
      // Not this sprint
    }
    else if (command.equals("MEALS"))
    {
      // Not this sprint
    }
    else if (command.equals("SHOPPING"))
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
    else if (command.equals("CALCALC"))
    {
      toolsFrame = CalorieCalculatorWindow.createInstance();
      toolsFrame.setVisible(true);
    }
    else if (command.equals("UNITSCONV"))
    {
      toolsFrame = UnitConverterWindow.createInstance();
      toolsFrame.setVisible(true);
    }
    else if (command.equals("USERGUIDE"))
    {
      String htmlFilePath = "User_guide_en_US.html";
      File htmlFile = new File(htmlFilePath);
      try
      {
        Desktop.getDesktop().browse(htmlFile.toURI());//opens user guide in default web browser
      }
      catch (IOException e1)
      {
        e1.printStackTrace();
      }
    }
  }
}
