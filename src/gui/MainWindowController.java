package gui;

import java.awt.FileDialog;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

  private boolean exists = false;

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
      // Not this sprint
    }
    else if (command.equals("PROCESS"))
    {
      FilenameFilter fileFilter = new FilenameFilter() {
        @Override
        public boolean accept(final File dir, final String name) {
            return name.endsWith(".mel") || name.endsWith(".rcp"); // Example filters
        }
    };
    FileDialog fileDialog = new FileDialog((JFrame) null);
    fileDialog.setFilenameFilter(fileFilter); // Optional
    fileDialog.setVisible(true); // Show the dialog
      
    // Get the selected file path
    String filePath = fileDialog.getDirectory() + File.separator + fileDialog.getFile();
    
    try {
          Cuisine c = FileUtils.read(filePath);
          @SuppressWarnings("unused")
          ProcessViewer processViewer = new ProcessViewer(c);
        } catch (ClassNotFoundException cnfe) {
          JOptionPane.showMessageDialog(null, "Couldn't find file");
        } catch (IOException io) {
          JOptionPane.showMessageDialog(null, "Invalid file");
         }
    
    
    //***OLD CODE JUST KEEPING HERE FOR NOW!!!***
    //  String path;
      // create an object of JFileChooser class
    //  JFileChooser j = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());

      // restrict the user to select files of all types
    //  j.setAcceptAllFileFilterUsed(false);

      // set a title for the dialog
    //  j.setDialogTitle("Select a .mel or .rcp file");
      
      // only allow files of .mel and .rcp extension
    //  FileNameExtensionFilter restrict = new FileNameExtensionFilter("Only .mel or .rcp files", "mel", "rcp");
    //  j.addChoosableFileFilter(restrict);
      
   // invoke the showsOpenDialog function to show the save dialog
    //  int r = j.showOpenDialog(null);

      // if the user selects a file
   //   if (r == JFileChooser.APPROVE_OPTION) {
          // set the label to the path of the selected file
    //      path = j.getSelectedFile().getAbsolutePath();
      //    try {
       //     Cuisine c = FileUtils.read(path);
       //     @SuppressWarnings("unused")
       ///     ProcessViewer processViewer = new ProcessViewer(c);
       //   } catch (ClassNotFoundException cnfe) {
       //     JOptionPane.showMessageDialog(null, "Couldn't find file");
       //   } catch (IOException io) {
       //     JOptionPane.showMessageDialog(null, "Invalid file");
       //   }
    }
    else if (command.equals("CALCALC"))
    {
      // Not this sprint
    }
    else if (command.equals("UNITSCONV"))
    {
      if (!exists) {
        ToolsFrame frame = new UnitConverterWindow();
        frame.setVisible(true);
        exists = true;
      } else {
        JOptionPane.showMessageDialog(null, "Only one unit converter can be open at a time");
      }
    }
  }
}
