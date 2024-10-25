package drivers;

import javax.swing.JFrame;
import gui.MealEditorFrame;

/**
 * Temp driver class to run editor panel.
 */
public class EditorPanelDriver
{
  /**
   * main.
   * 
   * @param args args
   */
  public static void main(final String[] args) 
  {
    JFrame frame = new MealEditorFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(200, 200);
    frame.setVisible(true);
  }
}
