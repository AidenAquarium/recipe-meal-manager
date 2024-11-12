package gui;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import utilities.Cuisine;
import utilities.GUIUtils;
import utilities.Recipe;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShoppingListViewer extends AbstractViewer
{

  private static final long serialVersionUID = 1L;
  private Cuisine cuisine;
  private JTextField numberOfPeopleField;
  private JTextArea shoppingListTextArea;
  private JScrollPane shoppingListScrollPane;
  private JButton printButton;

  public ShoppingListViewer(Cuisine cuisine)
  {
    this.cuisine = cuisine;
    setup(cuisine.getName());
  }

  @Override
  protected void initializeComponents()
  {
    // Initialize print button with icon
    ImageIcon printIcon = new ImageIcon(getClass().getResource("/icons/print_24dp_434343.png"));
    printButton = GUIUtils.createIconButton(printIcon);

    // Add action listener for the print button (placeholder action)
    printButton.addActionListener(new ActionListener()
    {
      @Override
      public void actionPerformed(ActionEvent e)
      {
        printShoppingList();
      }
    });

    // Initialize number of people field and shopping list area
    numberOfPeopleField = new JTextField(5);
    shoppingListTextArea = new JTextArea(10, 30);
    shoppingListTextArea.setEditable(false);

    shoppingListScrollPane = createScrollPane(shoppingListTextArea, "Shopping List");
  }

  @Override
  protected void layoutComponents()
  {
    // Create a top panel with vertical layout
    JPanel topPanel = new JPanel();
    topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

    // Add print button at the top
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    buttonPanel.add(printButton);
    topPanel.add(buttonPanel);

    // Add "Number of People" label and field below the button, left-aligned
    JPanel peoplePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
    peoplePanel.add(new JLabel("Number of People:"));
    peoplePanel.add(numberOfPeopleField);
    topPanel.add(peoplePanel);

    // Add components to main layout
    add(topPanel, BorderLayout.NORTH);
    add(shoppingListScrollPane, BorderLayout.CENTER);
  }

  private JScrollPane createScrollPane(JTextArea textArea, String title)
  {
    JScrollPane scrollPane = new JScrollPane(textArea);
    scrollPane.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(Color.BLACK), title, TitledBorder.LEFT, TitledBorder.TOP));
    return scrollPane;
  }

  /**
   * Placeholder method for printing the shopping list.
   */
  private void printShoppingList()
  {
    // Here we can define actual printing logic
    System.out.println("Printing shopping list...");
  }

  public static void main(String[] args)
  {
    ShoppingListViewer v = new ShoppingListViewer(new Recipe());
  }
}
