package utilities;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;

public class Inventory {
    // Static list to hold inventory elements
    public static java.util.List<Element> items = new java.util.ArrayList<>();
    
    public static Double getAmount(String name) {
      Double returnValue = -1.0;
      for (Element e : items) {
        if (e.getName().equals(name)) {
          returnValue =  e.getValue();
        }
      }
      return returnValue;
    }
    
    public static Unit getUnit(String name) {
      Unit returnValue = null;
      for (Element e : items) {
        if (e.getName().equals(name)) {
          returnValue =  e.getUnit();
        }
      }
      return returnValue;
    }

    // Method to load inventory from file
    public static void load(DefaultListModel<Element> model) {
        try (BufferedReader reader = new BufferedReader(new FileReader("Inventory.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                if (parts.length == 3) {
                    String name = parts[0];
                    try {
                        double value = Double.parseDouble(parts[1]);
                        Unit unit = Unit.valueOf(parts[2]);
                        Element element = new Element(name, value, unit);
                        items.add(element);
                        model.addElement(element);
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
            for (Element element : items) {
                // Ensure value is written correctly, may consider rounding or formatting if required
                writer.write(element.getName() + " " + element.getValue() + " " + element.getUnit());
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
