package gui;

import java.awt.BorderLayout;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.KeyListener;
import java.awt.event.WindowEvent;
import java.beans.PropertyChangeListener;
import java.net.URL;
import java.util.ArrayList;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

/**
 * Editor FRAME base functionality.
 * 
 * This includes menu bar with file io.
 * 
 * @author Aiden Aquino
 * @version 10/27/2024
 */
public abstract class AbstractEditorFrame extends JFrame implements Editor, ActionListener, KeyListener
{
  private static final long serialVersionUID = 1L;
  
  protected ArrayList<AbstractEditorPanel> panels;
  protected final Container allContainer;
  
  protected JButton openButton;
  protected JButton newButton;
  protected JButton saveButton;
  protected JButton saveAsButton;
  protected JButton closeButton;
  
  /**
   * Default Ctor for EditorPanel.
   */
  public AbstractEditorFrame() 
  {
    super();
    panels = new ArrayList<AbstractEditorPanel>();
    
    // Laying out Frame
    setLayout(new GridLayout());
    URL iconURL = getClass().getResource("/icons/KILowBites_Logo.png");
    ImageIcon img = new ImageIcon(iconURL);
    setIconImage(img.getImage()); // Icon
    JFrame testFrame = new JFrame();
    testFrame.setTitle(""); // Title
    
    // Create the elements in the Frame
    allContainer = new Container(); // Container that holds all the GUI items
    allContainer.setLayout(new BorderLayout());
    
    // Create the Container that holds the menuContainer
    Container menuContainer = new Container(); 
    menuContainer.setLayout(new FlowLayout(FlowLayout.LEFT)); // Needs to align left
    JPanel menuPanel = createMenuBar();
    menuContainer.add(menuPanel);
    // Add the menu container to the all container
    allContainer.add(menuContainer, BorderLayout.NORTH);
    
    setFocusable(true);
    add(allContainer);
  }
  
  /**
   * Creates the name container in the meal editor.
   * 
   * @param textField TextField
   * @param label JLabel that the field refers to
   * 
   * @return name container
   */
  protected Container formatTextInputContainer(final JLabel label, final JTextField textField) 
  {
    // Container that holds the Name Label and Name Text Box
    Container nameContainer = new Container(); 
    nameContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
   
    nameContainer.add(label);
    nameContainer.add(textField);
    
    return nameContainer;
  }
  
  /**
   * Creates a Container that has a scrollable container + delete button.
   * 
   * @param scrollPane scroll pane to be added to the container
   * @param deleteButton delete button to be added
   * 
   * @return Container with scrollable container and delete button
   */
  protected Container createScrollDeleteContainer(final JScrollPane scrollPane, 
        final JButton deleteButton) 
  {
    Container scrollableDeleteContainer = new Container();
    scrollableDeleteContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    
    scrollableDeleteContainer.add(scrollPane);
    
    Container deleteButtonFormatted = new Container(); // Container formats the delete Button
    deleteButtonFormatted.setLayout(new BoxLayout(deleteButtonFormatted, BoxLayout.Y_AXIS));
    scrollableDeleteContainer.add(deleteButtonFormatted);
    
    formatButton(deleteButton);
    
    // Puts the delete button towards the bottom of the scrollable interface
    deleteButtonFormatted.add(Box.createVerticalStrut((int) scrollPane.getPreferredSize().height 
          - (int) deleteButton.getPreferredSize().getHeight()));     
    
    deleteButtonFormatted.add(deleteButton);
    
    return scrollableDeleteContainer;
  }
  
  /**
   * Format a button.
   * 
   * @param button Button to be formated
   */
  protected void formatButton(final JButton button)
  {
    //button.setContentAreaFilled(false);
    //button.setFocusable(false);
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
    
    newButton = createButton(imageIcon); // Creating button
    newButton.setActionCommand("New");
    newButton.setEnabled(false);
    buttonContainer.add(newButton);
    
    
    // Create the file open button
    iconURL = getClass().getResource("/icons/file_open_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    openButton = createButton(imageIcon);
    openButton.setActionCommand("Open");
    buttonContainer.add(openButton);
    
    
    // Create the save button
    iconURL = getClass().getResource("/icons/save_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    saveButton = createButton(imageIcon);
    saveButton.setActionCommand("Save");
    buttonContainer.add(saveButton);
    saveButton.setEnabled(false);
    
    
    // Create the save as button
    iconURL = getClass().getResource("/icons/save_as_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    saveAsButton = createButton(imageIcon);
    saveAsButton.setActionCommand("Save_As");
    saveAsButton.setEnabled(false);
    buttonContainer.add(saveAsButton);
    
    
    // Create the close button
    iconURL = getClass().getResource("/icons/close_24dp_434343.png");
    imageIcon = new ImageIcon(iconURL);
    
    closeButton = createButton(imageIcon);
    closeButton.setActionCommand("Close");
    buttonContainer.add(closeButton);
    
    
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
    button.setMinimumSize(new Dimension(icon.getIconWidth() + 5,
          icon.getIconHeight() + 5));
    
    button.addActionListener(this);
    return button;
  }

  @Override
  public abstract void reset();

  @Override
  public abstract void open();
  
  @Override
  public abstract void saveAsDialog();

  @Override
  public abstract void save();

  @Override
  public void close()
  {
    dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
  }
  
  
  protected void activateButtons()
  {
    newButton.setEnabled(true);
    saveButton.setEnabled(true);
    saveAsButton.setEnabled(true);
  }
  
  protected void deactivateButtons() 
  {
    saveButton.setEnabled(false);
    saveAsButton.setEnabled(false);
  }
  
}
