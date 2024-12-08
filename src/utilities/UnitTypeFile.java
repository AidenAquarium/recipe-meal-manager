package utilities;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Creates the list of units to be used throughout KiLowBites and stores the selected option
 * to be used.
 * 
 * @author Patrick Jabalee
 * @version sprint 3
 */
public class UnitTypeFile
{

  //the type of units to be used
  public static String type = "IMPERIAL";
  
  private static ArrayList<String> unitStrings = new ArrayList<>();
  private static ArrayList<Unit> units = new ArrayList<>();
  private static ArrayList<Unit> unitsSpecial = new ArrayList<>();
  
  /**
   * Sets the type of unit that they want to be used.
   */
  public void setType(String type) {
    UnitTypeFile.type = type;
  }
  
  /**
   * Returns a list of the correct units as strings EXCLUDING special units.
   * 
   * @return the list of units
   */
  public static ArrayList<String> getUnitStrings() {
    
    ArrayList<String> tempUnitStrings = new ArrayList<>();
    //If the unit type selected is US units add all US units to the list
    if (type.equals("IMPERIAL")) {
      for (Unit unit : Unit.values()) {
        if (unit.getType().equals(type) || unit.getType().equals("BOTH")) {
          tempUnitStrings.add(unit.toString());
        }
      }
      //If the unit type selected is UK units add all UK units to the list
    } else {
      for (Unit unit : Unit.values()) {
        if (unit.getType().equals(type) || unit.getType().equals("BOTH")) {
          tempUnitStrings.add(unit.toString());
        }
      }
    }
    
    //return the list of units
    return tempUnitStrings;
  }
  
  /**
   * Returns a list of correct units EXCLUDING special units.
   * 
   * @return the list of correct units
   */
  public static ArrayList<Unit> getUnits() {
    //If the unit type selected is US units add all US units to the list
    ArrayList<Unit> tempUnits = new ArrayList<>();
    
    if (type.equals("IMPERIAL")) {
      for (Unit unit : Unit.values()) {
        if (unit.getType().equals(type) || unit.getType().equals("BOTH")) {
          tempUnits.add(unit);
        }
      }
      //If the unit type selected is UK units add all UK units to the list
    } else {
      for (Unit unit : Unit.values()) {
        if (unit.getType().equals(type) || unit.getType().equals("BOTH")) {
          tempUnits.add(unit);
        }
      }
    }
    
    //return the list of units
    return tempUnits;
  }
  
  /**
   * Returns the correct list of units INCLUDING all special units.
   * 
   * @return the list of units including special units
   */
  public static ArrayList<Unit> getUnitsSpecial() {
    ArrayList<Unit> tempUnitsSpecial = new ArrayList<>();
    //If the unit type selected is US units add all US units to the list
    if (type.equals("IMPERIAL")) {
      for (Unit unit : Unit.values()) {
        if (unit.getType().equals(type) || unit.getType().equals("BOTH") || unit.getType().equals("SPECIAL")) {
          tempUnitsSpecial.add(unit);
        }
      }
      //If the unit type selected is UK units add all UK units to the list
    } else {
      for (Unit unit : Unit.values()) {
        if (unit.getType().equals(type) || unit.getType().equals("BOTH") || unit.getType().equals("SPECIAL")) {
          tempUnitsSpecial.add(unit);
        }
      }
    }
    
    //return the list of units
    return tempUnitsSpecial;
  }
  
  
  /**
   * Reads the correct type of units from the Units.txt.
   * 
   * @return file Units.txt the file to read from
   */
  @SuppressWarnings("resource")
  public static void readUnits(File file) throws IOException {
    
    BufferedReader reader = new BufferedReader(new FileReader(file));
    
    String line = reader.readLine();
    
    type = line;
  }
  
  /**
   * Writes the correct type of units back to the Units.txt.
   * 
   * @param file Units.txt to write back to
   */
  public static void writeUnits(File file) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
      writer.write(type);
    } catch (IOException e) {
      System.out.println("Error saving units: " + e.getMessage());
    }
  }
}



