package gui;

import java.awt.Container;
import java.awt.Dimension;
import java.net.URL;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * EditorPanel Base Functionality.
 * 
 * @author Aiden Aquino
 * @version 10/24/2024
 */
public abstract class AbstractEditorFrame extends JFrame implements Editor
{
  private static final long serialVersionUID = 1L;
  
  /**
   * Default Ctor for EditorPanel.
   */
  public AbstractEditorFrame() 
  {
    super();
    
    // Border Layout To add menu icons
    JPanel menuPanel = makeBaseFunctionality();
    
  }
  
  private JPanel makeBaseFunctionality() 
  {
    JPanel basePanel = new JPanel();
    setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    
    Container buttonContainer = new Container(); // Container to hold buttons
    buttonContainer.setLayout(new BoxLayout(buttonContainer, BoxLayout.X_AXIS));
    
    // Create the add button
    URL iconURL = getClass().getResource("/icons/add_24dp_E8EAED.png");
    ImageIcon imageIcon = new ImageIcon(iconURL);
    JButton button = new JButton(imageIcon);
    button.setMaximumSize(new Dimension(10, 10));
    buttonContainer.add(button);
    
    // Create the file open button
    iconURL = getClass().getResource("/icons/file_open_24dp_E8EAED.png");
    imageIcon = new ImageIcon(iconURL);
    button = new JButton(imageIcon);
    buttonContainer.add(button);
    
    add(buttonContainer);
    return;
  }

  @Override
  public void reset()
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void saveAsDialog()
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void save()
  {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void close()
  {
    // TODO Auto-generated method stub
    
  }
}
