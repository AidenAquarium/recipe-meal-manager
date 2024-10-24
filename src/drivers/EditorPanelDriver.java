package drivers;

import javax.swing.JFrame;

import gui.EditorPanel;

/**
 * Editor Panel Driver Class.
 * 
 * @author Aiden Aquino
 * @version 10/24/2024
 */
public class EditorPanelDriver
{
  /**
   * Main For driver.
   * 
   * @param args
   */
  public static void main(final String[] args) 
  {
    JFrame frame = new JFrame();
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    EditorPanel editPanel = new EditorPanel();
    frame.add(editPanel);
    frame.setSize(300,300);
    frame.setVisible(true);
  }
}
