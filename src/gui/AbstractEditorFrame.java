package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.net.URL;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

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
    
    setPreferredSize(new Dimension(500, 300)); // Set the size of the frame    
    
    
    // Create the elements in the Frame
    Container allContainer = new Container(); // Container that holds all the GUI items
    allContainer.setLayout(new BorderLayout());
    
    // Create the Container that holds the menuContainer
    Container menuContainer = new Container(); 
    menuContainer.setLayout(new FlowLayout(FlowLayout.LEFT)); // Needs to align left
    JPanel menuPanel = createMenuBar();
    menuContainer.add(menuPanel);
    // Add the menu container to the all container
    allContainer.add(menuContainer, BorderLayout.NORTH);
    
    
    add(allContainer);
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
    
    
    // Create the close button
    iconURL = getClass().getResource("/icons/save_as_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    button = createButton(imageIcon);
    buttonContainer.add(button);
    
    
    // Create the save as button
    iconURL = getClass().getResource("/icons/close_24dp_434343.png");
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
    Image scaledImage = icon.getImage().getScaledInstance(20, 20, Image.SCALE_FAST);
    ImageIcon scaledIcon = new ImageIcon(scaledImage);
    
    JButton button = new JButton(scaledIcon);
    button.setHorizontalAlignment(SwingConstants.CENTER);
    button.setVerticalAlignment(SwingConstants.CENTER);
    button.setContentAreaFilled(false);
    button.setFocusable(false);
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
