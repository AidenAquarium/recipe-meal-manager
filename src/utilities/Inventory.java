package utilities;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import java.util.HashMap;
import java.util.Map;

/**
 * Inventory class for managing the inventory, ie adding and removing
 * 
 * @author Alston Knight
 * @version Sprint 3
 */
public class Inventory
{

  /**
   * Empty constructor static class
   */
  private Inventory()
  {
  };

  // Static map to hold inventory elements, with name as key and Element as value
  public static Map<String, Element> items = new HashMap<>();
  
  /**
   * Method to update the amount of an ingredient in the inventory.
   * If the ingredient exists, the amount is updated; otherwise, a new entry is added.
   *
   * @param name  the name of the ingredient
   * @param newAmount the new amount to update
   */
  public static void updateAmount(String name, double newAmount)
  {
      if (newAmount < 0) {
          JOptionPane.showMessageDialog(null, "Amount cannot be negative.");
          return;
      }

      Element element = items.get(name);
      if (element != null) {
          // Element exists, update its value
          element.setValue(newAmount);
      } else {
          // Element doesn't exist, add a new one (prompt for unit)
          String unitInput = JOptionPane.showInputDialog("Enter unit for " + name + ":");
          try {
              Unit unit = Unit.valueOf(unitInput.toUpperCase());
              Element newElement = new Element(name, newAmount, unit);
              items.put(name, newElement);
              JOptionPane.showMessageDialog(null, "New item " + name + " added with " + newAmount + " " + unit);
          } catch (IllegalArgumentException e) {
              JOptionPane.showMessageDialog(null, "Invalid unit entered.");
          }
      }

      // Save inventory after update
      save();
  }
  
  /**
   * Method to update the unit of an ingredient in the inventory.
   * If the ingredient exists, the unit is updated; otherwise, a message is displayed.
   *
   * @param name   the name of the ingredient
   * @param newUnit the new unit to set
   */
  public static void setUnit(String name, Unit newUnit)
  {
      Element element = items.get(name);
      if (element != null)
      {
          // Element exists, update its unit
          element.setUnit(newUnit);
      }
      else
      {
          // Element doesn't exist
          JOptionPane.showMessageDialog(null, "Ingredient " + name + " not found in inventory.");
      }

      // Save inventory after updating unit
      save();
  }


  
  /**
   * Method for getting the inventory amount of a certain key
   * 
   * @param name
   *          key
   * @return the value of the key or null
   */
  public static Double getAmount(String name)
  {
    Element e = items.get(name);
    return e != null ? e.getValue() : -1.0;
  }

  /**
   * Method for getting the unit of a key
   * 
   * @param name
   *          the key
   * @return the unit or null
   */
  public static Unit getUnit(String name)
  {
    Element e = items.get(name);
    return e != null ? e.getUnit() : null;
  }

  /**
   * Method to load inventory from file into both HashMap and DefaultListModel
   * 
   * @param model
   *          The model the load into
   */
  public static void load(DefaultListModel<Element> model)
  {
    try (BufferedReader reader = new BufferedReader(new FileReader("Inventory.txt")))
    {
      String line;
      while ((line = reader.readLine()) != null)
      {
        String[] parts = line.split("\\|"); // Split by pipe
        if (parts.length == 3)
        {
          String name = parts[0];
          try
          {
            double value = Double.parseDouble(parts[1]);
            Unit unit = Unit.valueOf(parts[2]);
            Element element = new Element(name, value, unit);
            items.put(name, element); // Add to HashMap
            model.addElement(element); // Add to model for display
          }
          catch (IllegalArgumentException ex)
          {
            System.out.println("Invalid data for " + parts[0] + ": " + parts[1] + " " + parts[2]);
          }
        }
      }
    }
    catch (IOException e)
    {
      e.printStackTrace();
    }
  }

  /**
   * Method to load inventory data directly into the HashMap
   */
  public static void loadIntoMap()
  {
    try (BufferedReader reader = new BufferedReader(new FileReader("Inventory.txt")))
    {
      String line;
      while ((line = reader.readLine()) != null)
      {
        String[] parts = line.split("\\|"); // Split by pipe
        if (parts.length == 3)
        {
          String name = parts[0];
          try
          {
            double value = Double.parseDouble(parts[1]);
            Unit unit = Unit.valueOf(parts[2]);
            Element element = new Element(name, value, unit);
            items.put(name, element); // Add to HashMap directly
          }
          catch (IllegalArgumentException ex)
          {
            System.out.println("Invalid data for " + parts[0] + ": " + parts[1] + " " + parts[2]);
          }
        }
      }
    }
    catch (IOException e)
    {
      e.printStackTrace();
    }
  }

  /**
   * Method to save inventory to file
   */
  public static void save()
  {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("Inventory.txt")))
    {
      for (Element element : items.values())
      {
        // Ensure value is written correctly, may consider rounding or formatting if required
        writer.write(element.getName() + "|" + element.getValue() + "|" + element.getUnit());
        writer.newLine();
      }
    }
    catch (IOException e)
    {
      JOptionPane.showMessageDialog(null, "Error saving inventory: " + e.getMessage());
    }
  }

  /**
   * Class to represent an "Ingredient" in inventory, the ingredients class does not allow values of
   * 0.0 for the amount
   * 
   * @author Alston Knight
   * @version Sprint 3
   */
  public static class Element
  {
    String name;
    double value;
    Unit unit;

    /**
     * Constructor for an element
     * 
     * @param name
     *          the Name of the ingredient
     * @param value
     *          the amount of the ingredient
     * @param unit
     *          the unit of the ingredient
     */
    public Element(String name, double value, Unit unit)
    {
      this.name = name;
      this.value = value;
      this.unit = unit;
    }

    /**
     * Method to get the name of an element (ingredient)
     * 
     * @return the name of the element
     */
    public String getName()
    {
      return this.name;
    }

    /**
     * Method for getting the unit of an element
     * 
     * @return the unit
     */
    public Unit getUnit()
    {
      return this.unit;
    }

    /**
     * Method for getting the value of an element
     * 
     * @return the value
     */
    public double getValue()
    {
      return this.value;
    }

    /**
     * Method for setting the value of an element
     * 
     * @param value
     *          the value to use
     */
    public void setValue(double value)
    {
      if (value >= 0.0)
      {
        this.value = value;
      }
    }

    /**
     * Method for setting the unit of an element
     * 
     * @param unit
     *          The unit to set
     */
    public void setUnit(Unit unit)
    {
      this.unit = unit;
    }

    /**
     * toString method for the string representation of an element
     */
    @Override
    public String toString()
    {
      return name + ": " + value + " " + unit;
    }
  }
}
