package gui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JComboBox;

import utilities.Inventory;
import utilities.Unit;

/**
 * @author Alston Knight
 * @version Sprint 3
 */
import javax.swing.*;
import java.awt.*;

public class InventoryWindow extends JFrame
{
  private static final long serialVersionUID = 1L;
  private DefaultListModel<Inventory.Element> inventoryModel;
  private JList<Inventory.Element> inventoryList;
  private JTextField inputField;
  private JComboBox<Unit> unitComboBox;

  public InventoryWindow() {
      // Set up the main window
      setTitle("Inventory Manager");
      setSize(400, 300);
      setLayout(new BorderLayout());

      // Initialize the inventory model and list
      inventoryModel = new DefaultListModel<>();
      inventoryList = new JList<>(inventoryModel);
      inventoryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

      // Wrap the list in a scroll pane
      JScrollPane scrollPane = new JScrollPane(inventoryList);

      // Add a listener to handle selection changes
      inventoryList.addListSelectionListener(e -> {
          // Only update if the selection is complete (not being actively selected)
          if (!e.getValueIsAdjusting()) {
              int selectedIndex = inventoryList.getSelectedIndex();
              if (selectedIndex != -1) {
                  // Get the selected element
                  Inventory.Element selectedItem = inventoryModel.getElementAt(selectedIndex);

                  // Update the JTextField and JComboBox with the selected item’s details
                  inputField.setText(String.valueOf(selectedItem.getValue()));
                  unitComboBox.setSelectedItem(selectedItem.getUnit());
              }
          }
      });

      // Initialize the input field for modifying inventory
      inputField = new JTextField();
      inputField.setColumns(20);
      inputField.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
              modifySelectedItem();
          }
      });

      // Create the combo box for selecting units
      unitComboBox = new JComboBox<>(Unit.values());
      unitComboBox.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
              updateSelectedUnit();
          }
      });

      // Create the menu bar
      createMenuBar();

      // Add components to the main window
      JPanel inputPanel = new JPanel();
      inputPanel.add(inputField);
      inputPanel.add(unitComboBox);

      add(scrollPane, BorderLayout.CENTER);
      add(inputPanel, BorderLayout.SOUTH);

      // Load inventory data
      Inventory.load(inventoryModel);

      // Show the window
      setVisible(true);
  }

  // Create the menu bar with File and Save options
  private void createMenuBar() {
      JMenuBar menuBar = new JMenuBar();

      // Create the 'File' menu
      JMenu fileMenu = new JMenu("File");

      // Create the 'Save' menu item
      JMenuItem saveItem = new JMenuItem("Save");
      saveItem.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
              Inventory.save();
          }
      });

      // Add the 'Save' item to the 'File' menu
      fileMenu.add(saveItem);

      // Add the 'File' menu to the menu bar
      menuBar.add(fileMenu);

      // Set the menu bar for the frame
      setJMenuBar(menuBar);
  }

  private void modifySelectedItem() {
      int selectedIndex = inventoryList.getSelectedIndex();
      if (selectedIndex != -1) {
          Inventory.Element selectedItem = inventoryModel.getElementAt(selectedIndex);
          String newValue = inputField.getText();
          if (!newValue.isEmpty()) {
              try {
                  double newQuantity = Double.parseDouble(newValue);
                  selectedItem.setValue(newQuantity); // Update the value
                  inventoryModel.setElementAt(selectedItem, selectedIndex); // Reflect changes in the list
                  inputField.setText("");
              } catch (NumberFormatException ex) {
                  JOptionPane.showMessageDialog(this, "Please enter a valid number.");
              }
          }
      } else {
          JOptionPane.showMessageDialog(this, "No item selected.");
      }
  }

  private void updateSelectedUnit() {
      int selectedIndex = inventoryList.getSelectedIndex();
      if (selectedIndex != -1) {
          Inventory.Element selectedItem = inventoryModel.getElementAt(selectedIndex);
          Unit selectedUnit = (Unit) unitComboBox.getSelectedItem();
          selectedItem.setUnit(selectedUnit); // Update the unit
          inventoryModel.setElementAt(selectedItem, selectedIndex); // Reflect changes in the list
      }
  }
}
