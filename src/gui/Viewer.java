package gui;

/**
 * Interface for a viewer
 * 
 * @author Alston Knight
 */
public interface Viewer
{

  /**
   * Default setup method for initializing a Viewer
   * 
   * @param title
   *          Title to use for the viewer
   */
  default void setup(String title)
  {
    initializeFrame(title);
    initializeComponents();
    layoutComponents();
  }

  /**
   * Method for initializing the JFrame (To be implemented by subclass)
   * 
   * @param title
   *          title to use
   */
  private void initializeFrame(String title)
  {
  }

  /**
   * Method for initializing the components of the JFrame (To be implemented by subclass)
   */
  private void initializeComponents()
  {
  }

  /**
   * Method for laying out the components of the JFrame (To be implemented by the subclass)
   */
  private void layoutComponents()
  {
  }
}
