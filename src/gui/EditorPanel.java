package gui;

import java.awt.BorderLayout;

import javax.swing.ImageIcon;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 * EditorPanel Base Functionality.
 * 
 * @author Aiden Aquino
 * @version 10/24/2024
 */
public class EditorPanel extends JPanel
{
  private static final long serialVersionUID = 1L;
  
  /**
   * Default Ctor for EditorPanel.
   */
  public EditorPanel() 
  {
    super();
    
    // Border Layout To add menu bar
    setLayout(new BorderLayout());
    
    // Create the Menu Bar
    JMenuBar menuBar = new JMenuBar();
    
    // Create the New button
    ImageIcon imageicon = new ImageIcon();
    JMenuItem item = new JMenuItem();
  }
}
