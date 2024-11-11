package utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * Controls the file containing all ingredients.
 * 
 * @author Patrick Jabalee-Farrell
 * @version sprint 2
 */
public class IngredientFile
{
  //*Ingredients stores the ingredient name as the key.
  //*Then it stores the calories as the first thing in the double[]
  //*And then the density as the second thing in the double[]
  public static HashMap<String, double[]> ingredients = new HashMap<String, double[]>();
  
  /**
   * Reads the ingredients from a .txt file and stores them in the ingredients hash map.
   * 
   * Everything in the file must be formatted with the ingredient name, then a space,
   * then the calories, then a space, then the density. Example: Apple 45 0.34
   * Then a new line. 
   * All ingredient names must not have a space. Example: Cherry_pits 30 0.25
   * 
   * @param file the .txt file
   */
  public static void readIngredients(File file) {
    
    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
      String line;
      while ((line = reader.readLine()) != null) {
          if (line.equals("")) {
            continue;
          }
          String[] info = line.split(" ");
          String ingredientName = info[0]; //The ingredient name
          double cals = 0; //The calories for the ingredient
          double density = 0; //The density for the ingredient
          
          try {
            cals = Double.parseDouble(info[1]); //Parsing the doubles from strings to doubles
            density = Double.parseDouble(info[2]);
          } catch (NumberFormatException nfe){
            System.out.println("Couldn't parse String to a double: " + nfe.getMessage());
          }
          double[] nums = {cals, density};
          ingredients.put(ingredientName, nums); //Adding the ingredient with its associated information
      }
  } catch (IOException e) {
      System.out.println("An error occurred while reading the file: " + e.getMessage());
  }
  }
  
  /**
   * Writes all the ingredients in the ingredients hash map into a .txt file.
   * 
   * Everything in the file must be formatted with the ingredient name, then a space,
   * then the calories, then a space, then the density. Example: Apple 45 0.34
   * Then a new line. 
   * All ingredient names must not have a space. Example: Cherry_pits 30 0.25
   * 
   * @param file the .txt file to write to
   */
  public static void writeIngredients(File file) {
    try {
      FileWriter fileWriter = new FileWriter(file, false);
      ingredients.forEach((key, value) -> {
        try
        {
          fileWriter.write(key + " " + value[0] + " " + value[1] + "\n");
        }
        catch (IOException e)
        {
          System.out.println("Error occurred using the fileWriter.write() method: " + e.getMessage());
        }
      });
    } catch (IOException e) {
      System.out.println("Error occurred while trying to write to the file: " + e.getMessage());
    }
  }
}
