package gui;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
/**
 * Editor SUBPANELS base functionality.
 * 
 * This includes formating methods, and container building methods.
 * 
 * @author Aiden Aquino
 * @version 10/28/2024
 */
public abstract class AbstractEditorPanel extends JPanel implements ActionListener
{
  private static final long serialVersionUID = 1L;

  AbstractEditorFrame frame;
  
  /*
   * Saving
   */
  private boolean savedState;

  /**
   * Resets the Panel.
   */
  public abstract void reset();
  
  
  /**
   * Formats containers that have text with textfields next to it.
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
   * Creates a container that has a label and a combo box next to it.
   * 
   * @param label Label that says what the comboBox does
   * @param comboBox Combobox that refers to the label
   * @return A formatted container with a label and a combo box
   */
  protected Container formatTextComboBox(final JLabel label, final JComboBox<?> comboBox) 
  {
    Container comboContainer = new Container();
    comboContainer.setLayout(new FlowLayout(FlowLayout.LEFT));
    comboContainer.setFocusable(false);
    comboContainer.add(label);
    comboContainer.add(comboBox);
    
    return comboContainer;
  }
  
  
  /**
   * Format a button (kinda).
   * 
   * it just sets ContentAreaFilled to false and makes it not focusable
   * 
   * @param button Button to be formated
   */
  protected void formatButton(final JButton button)
  {
    button.setContentAreaFilled(false);
    button.setFocusable(false);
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
   * Indicates whether this instance of Utensil's Panel has been saved or not.
   * 
   * @return whether this instance of Utensil's Panel has been saved or not.
   */
  public boolean getSavedState()
  {
    return savedState;
  }
  
  /**
   * Sets the save state of this panel.
   * 
   * @param savedState Save state of this panel to be set
   */
  public void setSavedState(final boolean savedState) 
  {
    this.savedState = savedState;
  }
  
}
