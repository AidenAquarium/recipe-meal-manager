package gui;

/**
 * Editor Interface for all editors.
 * 
 * @author Aiden Aquino
 * @version 10/25/2024
 */
public interface Editor
{
  /**
   * Resets the editor.
   */
  public void reset();
  
  /**
   * Creates a saveDialog.
   */
  public void saveAsDialog();
  
  /**
   * Looks for a file with the same name as the current meal or recipe.
   * 
   * If there isn't one, it calls save as.
   * 
   * If there is, it overrides the save.
   */
  public void save();
  
  /**
   * Closes the editor.
   */
  public void close();
  
  /**
   * Opens a file dialog to add in elements.
   */
  public void open();
}
