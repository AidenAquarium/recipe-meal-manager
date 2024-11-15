package utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

/**
 * Holds all the prices and aisle values for all ingredients.
 * 
 * @author Aiden Aquino
 * @version 11/14/2024
 */
public class IngredientPrices
{
  /*
   * Hashmap holds ingredient name as the key
   * 
   * Value is double[2] {price, aisle}
   */
  private static HashMap<String, double[]> ingredients = new HashMap<String, double[]>();
  
  /**
   * Get all of the input ingredient prices and it's corresponding aisle.
   * 
   * Key: Ingredient
   * 
   * Value: double[2] {price, aisle}
   * 
   * 
   * @return A hashmap of ingredient prices.
   */
  public static HashMap<String, double[]> getIngredientPrices() 
  {
    return ingredients;
  }
  
  //***Map will initially hold these contents!!!
  static 
  {
    ingredients.put("ALCOHOL", new double[] {19.99, 13});
    ingredients.put("ALMOND", new double[] {5.99, 5});
    ingredients.put("AMERICAN_CHEESE", new double[] {2.00, 15});
    ingredients.put("APPLE", new double[] {1.30, 1});
    ingredients.put("APPLE_JUICE", new double[] {4.99, 8});
    ingredients.put("BANANA", new double[] {0.99, 1});
    ingredients.put("BEAN", new double[] {2.99, 4});
    ingredients.put("BEEF", new double[] {7.99, 21});
    ingredients.put("BLACKBERRY", new double[] {2.99, 1});
    ingredients.put("BLACK_PEPPER", new double[] {1.25, 3});
    ingredients.put("BREAD", new double[] {3.00, 8});
    ingredients.put("BROCCOLI", new double[] {3.99, 1});
    ingredients.put("BROWN_SUGAR", new double[] {1.25, 3});
    ingredients.put("BUTTER", new double[] {2.50, 15});
    ingredients.put("CABBAGE", new double[] {1.99, 1});
    ingredients.put("CARROT", new double[] {1.25, 1});
    ingredients.put("CASHEW", new double[] {5.00, 5});
    ingredients.put("CAULIFLOWER", new double[] {2.99, 1});
    ingredients.put("CELERY", new double[] {1.99, 1});
    ingredients.put("CHEDDAR_CHEESE", new double[] {3.00, 15});
    ingredients.put("CHERRY", new double[] {10.20, 1});
    ingredients.put("CHICKEN", new double[] {5.99, 21});
    ingredients.put("CHOCOLATE", new double[] {3.99, 4});
    ingredients.put("CINNAMON", new double[] {1.99, 3});
    ingredients.put("COD", new double[] {13.99, 21});
    ingredients.put("CORN", new double[] {5.00, 1});
    ingredients.put("CORNFLAKE", new double[] {2.99, 3});
    ingredients.put("COTTAGE_CHEESE", new double[] {4.00, 15});
    ingredients.put("CRAB", new double[] {11.20, 21});
    ingredients.put("CREME_DE_CACAO", new double[] {12.00, 13});
    ingredients.put("CUCUMBER", new double[] {1.50, 1});
    ingredients.put("EGG", new double[] {3.00, 15});
    ingredients.put("FLOUR", new double[] {2.99, 3});
    ingredients.put("GARLIC", new double[] {1.20, 1});
    ingredients.put("GRAPEFRUIT", new double[] {2.99, 1});
    ingredients.put("GRAPE", new double[] {5.50, 1});
    ingredients.put("GRAPE_JUICE", new double[] {5.66, 8});
    ingredients.put("GREEN_BEAN", new double[] {4.40, 1});
    ingredients.put("HADDOCK", new double[] {7.99, 21});
    ingredients.put("HAM", new double[] {4.55, 21});
    ingredients.put("HONEY", new double[] {6.99, 4});
    ingredients.put("ICE_CREAM", new double[] {3.99, 7});
    ingredients.put("KIDNEY_BEAN", new double[] {2.50, 4});
    ingredients.put("LAMB", new double[] {12.00, 21});
    ingredients.put("LEMON", new double[] {0.79, 1});
    ingredients.put("LENTIL", new double[] {1.99, 4});
    ingredients.put("LETTUCE", new double[] {1.50, 1});
    ingredients.put("MACARONI", new double[] {1.25, 3});
    ingredients.put("MILK", new double[] {3.50, 8});
    ingredients.put("MUSHROOM", new double[] {2.99, 1});
    ingredients.put("OIL", new double[] {5.00, 3});
    ingredients.put("OLIVE", new double[] {3.99, 3});
    ingredients.put("ONION", new double[] {0.99, 1});
    ingredients.put("ORANGE", new double[] {0.79, 1});
    ingredients.put("PAPRIKA", new double[] {2.50, 3});
    ingredients.put("PASTA", new double[] {1.99, 3});
    ingredients.put("PEACH", new double[] {0.89, 1});
    ingredients.put("PEANUT", new double[] {2.50, 5});
    ingredients.put("PEAR", new double[] {1.50, 1});
    ingredients.put("PEAS", new double[] {1.99, 4});
    ingredients.put("PEPPER", new double[] {1.99, 3});
    ingredients.put("PINEAPPLE", new double[] {3.00, 1});
    ingredients.put("PLUM", new double[] {2.00, 1});
    ingredients.put("PORK", new double[] {5.99, 21});
    ingredients.put("RUM", new double[] {20.00, 13});
    ingredients.put("SALMON", new double[] {8.50, 21});
    ingredients.put("SALT", new double[] {0.99, 3});
    ingredients.put("SALTINE_CRACKERS", new double[] {2.50, 3});
    ingredients.put("SPAGHETTI", new double[] {1.50, 3});
    ingredients.put("SPINACH", new double[] {1.99, 1});
    ingredients.put("STRAWBERRIES", new double[] {3.99, 1});
    ingredients.put("SUGAR", new double[] {2.50, 3});
    ingredients.put("SWEET_POTATO", new double[] {2.00, 1});
    ingredients.put("SYRUP", new double[] {4.99, 4});
    ingredients.put("THYME", new double[] {1.99, 3});
    ingredients.put("TOMATO", new double[] {1.50, 1});
    ingredients.put("WINE", new double[] {15.00, 13});
  }
  
  
  
  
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
  public static void readIngredients(final File file) 
  {
    
    ingredients = new HashMap<String, double[]>();
    
    try (BufferedReader reader = new BufferedReader(new FileReader(file))) 
    {
      String line;
      while ((line = reader.readLine()) != null) 
      {
        if (line.equals(""))
        {
          continue;
        }
        String[] info = line.split(" ");
        String ingredientName = info[0]; //The ingredient name
        double cals = 0; //The calories for the ingredient
        double density = 0; //The density for the ingredient
        
        try 
        {
          cals = Double.parseDouble(info[1]); //Parsing the doubles from strings to doubles
          density = Double.parseDouble(info[2]);
        } catch (NumberFormatException nfe)
        {
          System.out.println("Couldn't parse String to a double: " + nfe.getMessage());
        }
        double[] nums = {cals, density};
      //Adding the ingredient with its associated information
        ingredients.put(ingredientName, nums); 
      }
    }
    catch (IOException e) 
    {
      System.out.println("An error occurred while reading the file: " + e.getMessage());
    }
  }
  
  /**
   * Writes all the ingredients in the ingredients hash map to a .txt file.
   * 
   * Everything in the file must be formatted with the ingredient name, then a space,
   * then the calories, then a space, then the density. Example: Apple 45 0.34
   * Then a new line. 
   * All ingredient names must not have a space. Example: Cherry_pits 30 0.25
   * 
   * @param file the .txt file to write to
   */
  public static void writeIngredients(final File file) 
  {
    try 
    {
      FileWriter fileWriter = new FileWriter(file, false);
      ingredients.forEach((key, value) -> 
      {
        try
        {
          fileWriter.write(key + " " + value[0] + " " + value[1] + "\n");
        }
        catch (IOException e)
        {
          System.out.println("Error occurred using the fileWriter.write() method: " 
              + e.getMessage());
        }
      });
    } catch (IOException e)
    {
      System.out.println("Error occurred while trying to write to the file: " + e.getMessage());
    }
  }
}
