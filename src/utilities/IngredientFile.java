package utilities;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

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
  
  //***Map will initially hold these contents!!!
  static {
  ingredients.put("ALCOHOL", new double[] {275, 0.79});
  ingredients.put("ALMOND", new double[] {601, 0.46});
  ingredients.put("AMERICAN_CHEESE", new double[] {440, 0.34});
  ingredients.put("APPLE", new double[] {44, 0.56});
  ingredients.put("APPLE_JUICE", new double[] {48, 1.04});
  ingredients.put("BANANA", new double[] {65, 0.56});
  ingredients.put("BEAN", new double[] {130, 0.77});
  ingredients.put("BEEF", new double[] {280, 1.05});
  ingredients.put("BLACKBERRY", new double[] {25, 0.53});
  ingredients.put("BLACK_PEPPER", new double[] {255, 1.01});
  ingredients.put("BREAD", new double[] {240, 0.42});
  ingredients.put("BROCCOLI", new double[] {32, 0.37});
  ingredients.put("BROWN_SUGAR", new double[] {380, 1.5});
  ingredients.put("BUTTER", new double[] {750, 0.91});
  ingredients.put("CABBAGE", new double[] {28, 0.36});
  ingredients.put("CARROT", new double[] {41, 0.64});
  ingredients.put("CASHEW", new double[] {553, 0.5});
  ingredients.put("CAULIFLOWER", new double[] {25, 0.27});
  ingredients.put("CELERY", new double[] {14, 0.61});
  ingredients.put("CHEDDAR_CHEESE", new double[] {440, 0.34});
  ingredients.put("CHERRY", new double[] {50, 1.02});
  ingredients.put("CHICKEN", new double[] {200, 1.04});
  ingredients.put("CHOCOLATE", new double[] {500, 1.33});
  ingredients.put("CINNAMON", new double[] {261, 0.45});
  ingredients.put("COD", new double[] {100, 0.58});
  ingredients.put("CORN", new double[] {130, 0.72});
  ingredients.put("CORNFLAKE", new double[] {370, 0.12});
  ingredients.put("COTTAGE_CHEESE", new double[] {98, 0.96});
  ingredients.put("CRAB", new double[] {110, 0.61});
  ingredients.put("CREME_DE_CACAO", new double[] {275, 0.79});
  ingredients.put("CUCUMBER", new double[] {10, 0.67});
  ingredients.put("EGG", new double[] {150, 0.6});
  ingredients.put("FLOUR", new double[] {364, 0.45});
  ingredients.put("GARLIC", new double[] {111, 0.32});
  ingredients.put("GRAPEFRUIT", new double[] {32, 0.33});
  ingredients.put("GRAPE", new double[] {62, 0.37});
  ingredients.put("GRAPE_JUICE", new double[] {60, 1.04});
  ingredients.put("GREEN_BEAN", new double[] {31, 0.53});
  ingredients.put("HADDOCK", new double[] {110, 0.58});
  ingredients.put("HAM", new double[] {240, 1.4});
  ingredients.put("HONEY", new double[] {280, 1.5});
  ingredients.put("ICE_CREAM", new double[] {180, 0.55});
  ingredients.put("KIDNEY_BEAN", new double[] {333, 0.79});
  ingredients.put("LAMB", new double[] {200, 1.3});
  ingredients.put("LEMON", new double[] {29, 0.77});
  ingredients.put("LENTIL", new double[] {116, 0.85});
  ingredients.put("LETTUCE", new double[] {15, 0.06});
  ingredients.put("MACARONI", new double[] {371, 1.31});
  ingredients.put("MILK", new double[] {70, 1.04});
  ingredients.put("MUSHROOM", new double[] {15, 1.17});
  ingredients.put("OIL", new double[] {900, 0.88});
  ingredients.put("OLIVE", new double[] {80, 0.65});
  ingredients.put("ONION", new double[] {22, 0.74});
  ingredients.put("ORANGE", new double[] {30, 0.77});
  ingredients.put("PAPRIKA", new double[] {282, 0.46});
  ingredients.put("PASTA", new double[] {371, 1.31});
  ingredients.put("PEACH", new double[] {30, 0.61});
  ingredients.put("PEANUT", new double[] {567, 0.53});
  ingredients.put("PEAR", new double[] {16, 0.61});
  ingredients.put("PEAS", new double[] {148, 0.73});
  ingredients.put("PEPPER", new double[] {20, 0.51});
  ingredients.put("PINEAPPLE", new double[] {40, 0.54});
  ingredients.put("PLUM", new double[] {39, 0.58});
  ingredients.put("PORK", new double[] {290, 0.7});
  ingredients.put("RUM", new double[] {275, 0.79});
  ingredients.put("SALMON", new double[] {180, 0.58});
  ingredients.put("SALT", new double[] {0, 1.38});
  ingredients.put("SALTINE_CRACKERS", new double[] {421, 0.43});
  ingredients.put("SPAGHETTI", new double[] {371, 1.31});
  ingredients.put("SPINACH", new double[] {8, 0.08});
  ingredients.put("STRAWBERRIES", new double[] {30, 0.58});
  ingredients.put("SUGAR", new double[] {400, 0.95});
  ingredients.put("SWEET_POTATO", new double[] {86, 0.65});
  ingredients.put("SYRUP", new double[] {260, 1.38});
  ingredients.put("THYME", new double[] {101, 0.46});
  ingredients.put("TOMATO", new double[] {20, 0.67});
  ingredients.put("WINE", new double[] {83, 0.99});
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
  public static void readIngredients(File file) throws IOException {
    
      ingredients = new HashMap<String, double[]>();
      BufferedReader reader = new BufferedReader(new FileReader(file));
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
      reader.close();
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
  public static void writeIngredients(File file) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
      ingredients.forEach((key, value) -> {
          try {
              writer.write(key + " " + value[0] + " " + value[1]);
              writer.newLine();
          } catch (IOException e) {
              System.out.println("Error writing ingredient: " + e.getMessage());
          }
      });
  } catch (IOException e) {
      System.out.println("Error saving ingredients: " + e.getMessage());
  }
}
//    FileWriter fileWriter = null;
//    try {
//        fileWriter = new FileWriter(path, false);
//        for (Map.Entry<String, double[]> entry : IngredientFile.ingredients.entrySet()) {
//            String key = entry.getKey();
//            double[] value = entry.getValue();
//            fileWriter.write(key + " " + value[0] + " " + value[1] + "\n");
//        }
//        fileWriter.close(); // Ensure all data is written to the file
//        System.out.println("Ingredients saved successfully.");
//    } catch (IOException e) {
//        System.out.println("Error occurred while trying to write to the file: " + e.getMessage());
//        e.printStackTrace();
//    }
//  }
}
