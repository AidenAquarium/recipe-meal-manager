package gui;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Abstract class for a Viewer
 * 
 * @author Alston Knight
 */
public abstract class AbstractViewer extends JFrame implements Viewer
{
  static final Locale LOCALE = Locale.getDefault();
  static final ResourceBundle STRINGS = ResourceBundle.getBundle("gui.Language.Strings");
  private static final long serialVersionUID = 1L;

  /**
   * Method for setting up a viewer (Same as the interface but this one sets it visible) The
   * interface has the method calls for checkstyle
   */
  @Override
  public void setup(String title)
  {
    initializeFrame(title);
    initializeComponents();
    layoutComponents();
    setVisible(true);
  }

  /**
   * Initializes the frame with a title.
   * 
   * @param title
   *          The title of the viewer window.
   */
  protected void initializeFrame(String title)
  {
    setTitle(STRINGS.getString("KiLowBites_Viewer") + " - " + title);
    setSize(500, 400);
    setLayout(new BorderLayout());
  }

  /**
   * Initializes components. To be implemented by subclasses.
   */
  protected abstract void initializeComponents();

  /**
   * Lays out the components. To be implemented by subclasses.
   */
  protected abstract void layoutComponents();
}
