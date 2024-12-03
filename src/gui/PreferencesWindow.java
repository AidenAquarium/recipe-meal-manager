package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import utilities.UnitTypeFile;

/**
 * The preferences window.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 3
 */
public class PreferencesWindow extends JFrame
{
  
  private static final long serialVersionUID = 1L;
  
  private JLabel unitType;
  private JComboBox<String> unitDropDown;
  private JButton select;
  
  /**
   * The constructor.
   */
  public PreferencesWindow() {
    setTitle("Preferences Window");
    setSize(350, 90);
    setLayout(new BorderLayout());
    JPanel panel = createPanel();
    add(panel, BorderLayout.WEST);
  }
  
  /**
   * Creates the panel for the window.
   * 
   * @return the panel
   */
  private JPanel createPanel() {
    
    JPanel panel = new JPanel(); //create the panel
    panel.setLayout(new FlowLayout(FlowLayout.CENTER)); //set layout
    
    unitType = new JLabel("Preferred type of units: "); // create JLabel 
    
    unitDropDown = new JComboBox<>(); // create unit drop down
    unitDropDown.addItem("IMPERIAL");
    unitDropDown.addItem("METRIC");
    unitDropDown.setPreferredSize(new Dimension(100, 20)); // sets the size
    unitDropDown.setMaximumSize(new Dimension(100, 20));
    
    select = new JButton("Select"); //create select button
    select.setPreferredSize(new Dimension(80, 20)); // sets the size
    select.setMaximumSize(new Dimension(80, 20));
    
    select.addActionListener(new ActionListener() { //add action listener
      public void actionPerformed(ActionEvent e) {
        UnitTypeFile.type = (String) unitDropDown.getSelectedItem();
      }
    });
    
    panel.add(unitType); //adds label and drop down and button to panel and returns the panel
    panel.add(unitDropDown);
    panel.add(select);
    return panel;
  }
  
  /**
   * Sets the drop down to either Imperial or Metric depending on what is currently selected.
   */
  public void setDropDown() {
    
    unitDropDown.removeAllItems(); // remove all current items
    
    if (UnitTypeFile.type.equals("IMPERIAL")) { //add items in correct order
      unitDropDown.addItem("IMPERIAL");
      unitDropDown.addItem("METRIC");
    } else {
      unitDropDown.addItem("METRIC");
      unitDropDown.addItem("IMPERIAL");
    }
  }
}
