package gui;

import javax.swing.*;
import java.awt.*;

public abstract class AbstractViewer extends JFrame implements Viewer
{

  private static final long serialVersionUID = 1L;

  @Override
  public void setup(String title)
  {
    initializeFrame(title);
    initializeComponents();
    layoutComponents();
    setVisible(true); // Make the frame visible
  }

  /**
   * Initializes the frame with a title.
   * 
   * @param title
   *          The title of the viewer window.
   */
  protected void initializeFrame(String title)
  {
    setTitle("KiLowBites Viewer - " + title);
    setSize(500, 400);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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
