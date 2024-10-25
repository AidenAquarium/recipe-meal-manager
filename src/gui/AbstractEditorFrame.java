package gui;

import java.awt.Color;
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
    
    setPreferredSize(new Dimension(400, 500));
    // Container that holds all the GUI items
    Container allContainer = new Container();
    allContainer.setLayout(new BoxLayout(allContainer, BoxLayout.X_AXIS));
    
    // Border Layout To add menu icons
    JPanel menuPanel = createMenuBar();
    allContainer.add(menuPanel);
    
    add(menuPanel);
  }
  
  /**
   * Makes the menu bar to be added to the editor.
   * 
   * @return A panel with the icon menu
   */
  private JPanel createMenuBar() 
  {
    JPanel basePanel = new JPanel(); // Panel that holds menu bar
    
    Container buttonContainer = new Container(); // Container to hold buttons
    buttonContainer.setLayout(new BoxLayout(buttonContainer, BoxLayout.X_AXIS));
    
    // Create the add button
    URL iconURL = getClass().getResource("/icons/add_24dp_434343.png"); // Creating icon
    ImageIcon imageIcon = new ImageIcon(iconURL);
    
    JButton button = createButton(imageIcon); // Creating button
    buttonContainer.add(button);
    
    
    // Create the file open button
    iconURL = getClass().getResource("/icons/file_open_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    button = createButton(imageIcon);
    buttonContainer.add(button);
    
    
    // Create the save button
    iconURL = getClass().getResource("/icons/save_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    button = createButton(imageIcon);
    buttonContainer.add(button);
    
    
    // Create the save as button
    iconURL = getClass().getResource("/icons/close_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    button = createButton(imageIcon);
    buttonContainer.add(button);
    
    
    // Create the close button
    iconURL = getClass().getResource("/icons/save_as_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    button = createButton(imageIcon);
    buttonContainer.add(button);
    
    
    basePanel.add(buttonContainer);
    return basePanel;
  }
  
  /**
   * Creates a button.
   * 
   * @param icon Icon to be put into button
   * @return JButton Button with icon
   */
  public JButton createButton(final ImageIcon icon) 
  {
    JButton button = new JButton(icon);
    button.setBackground(Color.WHITE);
    button.setMaximumSize(new Dimension(icon.getIconWidth() + 5,
          icon.getIconHeight() + 5));
    return button;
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
