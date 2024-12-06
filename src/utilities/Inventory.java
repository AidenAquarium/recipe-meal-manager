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

public class Inventory {
    // Static map to hold inventory elements, with name as key and Element as value
    public static Map<String, Element> items = new HashMap<>();

    public static Double getAmount(String name) {
        Element e = items.get(name);
        return e != null ? e.getValue() : -1.0;
    }

    public static Unit getUnit(String name) {
        Element e = items.get(name);
        return e != null ? e.getUnit() : null;
    }

    // Method to load inventory from file into both HashMap and DefaultListModel
    public static void load(DefaultListModel<Element> model) {
      try (BufferedReader reader = new BufferedReader(new FileReader("Inventory.txt"))) {
          String line;
          while ((line = reader.readLine()) != null) {
              String[] parts = line.split("\\|"); // Split by pipe
              if (parts.length == 3) {
                  String name = parts[0];
                  try {
                      double value = Double.parseDouble(parts[1]);
                      Unit unit = Unit.valueOf(parts[2]);
                      Element element = new Element(name, value, unit);
                      items.put(name, element);  // Add to HashMap
                      model.addElement(element);  // Add to model for display
                  } catch (IllegalArgumentException ex) {
                      System.out.println("Invalid data for " + parts[0] + ": " + parts[1] + " " + parts[2]);
                  }
              }
          }
      } catch (IOException e) {
          e.printStackTrace();
      }
  }


    // New method to load inventory data directly into the HashMap
    public static void loadIntoMap() {
      try (BufferedReader reader = new BufferedReader(new FileReader("Inventory.txt"))) {
          String line;
          while ((line = reader.readLine()) != null) {
              String[] parts = line.split("\\|"); // Split by pipe
              if (parts.length == 3) {
                  String name = parts[0];
                  try {
                      double value = Double.parseDouble(parts[1]);
                      Unit unit = Unit.valueOf(parts[2]);
                      Element element = new Element(name, value, unit);
                      items.put(name, element);  // Add to HashMap directly
                  } catch (IllegalArgumentException ex) {
                      System.out.println("Invalid data for " + parts[0] + ": " + parts[1] + " " + parts[2]);
                  }
              }
          }
      } catch (IOException e) {
          e.printStackTrace();
      }
  }


    // Method to save inventory to file
    public static void save() {
      try (BufferedWriter writer = new BufferedWriter(new FileWriter("Inventory.txt"))) {
          for (Element element : items.values()) {
              // Ensure value is written correctly, may consider rounding or formatting if required
              writer.write(element.getName() + "|" + element.getValue() + "|" + element.getUnit());
              writer.newLine();
          }
          JOptionPane.showMessageDialog(null, "Inventory saved successfully.");
      } catch (IOException e) {
          JOptionPane.showMessageDialog(null, "Error saving inventory: " + e.getMessage());
      }
  }


    // Inner class representing an inventory element
    public static class Element {
        String name;
        double value;
        Unit unit;

        public Element(String name, double value, Unit unit) {
            this.name = name;
            this.value = value;
            this.unit = unit;
        }

        public String getName() {
            return this.name;
        }

        public Unit getUnit() {
            return this.unit;
        }

        public double getValue() {
            return this.value;
        }

        public void setValue(double value) {
            this.value = value;
        }

        public void setUnit(Unit unit) {
            this.unit = unit;
        }

        @Override
        public String toString() {
            return name + ": " + value + " " + unit;
        }
    }
}
