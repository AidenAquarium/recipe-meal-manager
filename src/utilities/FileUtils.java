package utilities;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

/**
 * An assortment of static methods used for reading from and writing to files.
 * 
 * @authoer Alston Knight
 * @version Sprint 1
 */
public class FileUtils
{
  private FileUtils()
  {

  }

  /**
   * Determines the file type based on the path's extension (.mel or .rcp) and calls the appropriate
   * save method.
   *
   * @param path
   *          the path where the file will be saved
   * @param cuisine
   *          the Cuisine object to save
   * @throws IOException
   *           if an I/O error occurs
   */
  public static void save(String path, Cuisine cuisine) throws IOException
  {
    if (path.endsWith(".mel") && cuisine instanceof Meal)
    {
      saveMeal(path, (Meal) cuisine);
    }
    else if (path.endsWith(".rcp") && cuisine instanceof Recipe)
    {
      saveRecipe(path, (Recipe) cuisine);
    }
    else if (!path.contains("."))
    {
      // Add appropriate extension if no extension is provided
      if (cuisine instanceof Meal)
      {
        saveMeal(path + ".mel", (Meal) cuisine);
      }
      else if (cuisine instanceof Recipe)
      {
        saveRecipe(path + ".rcp", (Recipe) cuisine);
      }
      else
      {
        JOptionPane.showMessageDialog(null, "Path must end with .mel for Meal or .rcp for Recipe.");
      }
    }
    else
    {
      JOptionPane.showMessageDialog(null, "Path must end with .mel for Meal or .rcp for Recipe.");
    }
  }

  /**
   * Method for saving a meal using serialization.
   * 
   * @param path
   *          Where to save the file
   * @param meal
   *          The Meal to save
   * @throws IOException
   *           Exception for if the file cannot be saved.
   */
  private static void saveMeal(String path, Meal meal) throws IOException
  {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path)))
    {
      out.writeObject(meal);
    }
  }

  /**
   * Method for saving a Recipe.
   * 
   * @param path
   *          Where to save
   * @param recipe
   *          Recipe to save
   * @throws IOException
   *           Exception for if there is an error in saving
   */
  private static void saveRecipe(String path, Recipe recipe) throws IOException
  {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path)))
    {
      out.writeObject(recipe);
    }
  }

  /**
   * Method for reading a Cuisine from a specified path.
   * 
   * @param path
   *          Where to read from
   * @return An object of either Meal or Recipe
   * @throws IOException
   *           Exception for if the file could not be read
   * @throws ClassNotFoundException
   */
  public static Cuisine read(String path) throws IOException, ClassNotFoundException
  {
    if (path.endsWith(".mel"))
    {
      return readMeal(path);
    }
    else if (path.endsWith(".rcp"))
    {
      return readRecipe(path);
    }
    else
    {
      JOptionPane.showMessageDialog(null, "Path must end with .mel for Meal or .rcp for Recipe.");
      return null;
    }
  }

  /**
   * Helper method for reading a recipe from a file
   * 
   * @param path
   *          Where to read from
   * @return Recipe object from the file
   * @throws IOException
   *           Exception for if the reading failed
   * @throws ClassNotFoundException
   */
  private static Recipe readRecipe(String path) throws IOException, ClassNotFoundException
  {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path)))
    {
      return (Recipe) in.readObject();
    }
  }

  /**
   * Helper method for reading a Meal.
   * 
   * @param path
   *          Where to read from
   * @return Meal object from the file
   * @throws IOException
   *           Exception for failed to read file
   * @throws ClassNotFoundException
   */
  private static Meal readMeal(String path) throws IOException, ClassNotFoundException
  {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path)))
    {
      return (Meal) in.readObject();
    }
  }

  public static List<Recipe> searchRecipe(String path, String ingredient, boolean include)
      throws IOException
  {
    List<Recipe> recipes = new ArrayList<>();
    Files.walk(Paths.get(path)).filter(Files::isRegularFile)
        .filter(file -> file.toString().endsWith(".rcp")).forEach(file -> {
          try
          {
            String filePath = file.toString();
            Recipe recipe = readRecipe(filePath);
            for (Ingredient i : recipe.getIngredients())
            {
              boolean hasIngredient = i.getName().toLowerCase().equals(ingredient.toLowerCase());
              if (include && hasIngredient || !include && !hasIngredient)
              {
                recipes.add(recipe);
              }
            }
          }
          catch (IOException | ClassNotFoundException e)
          {
            e.printStackTrace();
          }
        });

    return recipes;
  }

  public static List<Meal> searchMeal(String path, String ingredient, boolean include)
      throws IOException
  {
    List<Meal> meals = new ArrayList<>();
    Files.walk(Paths.get(path)).filter(Files::isRegularFile)
        .filter(file -> file.toString().endsWith(".mel")).forEach(file -> {
          try
          {
            String filePath = file.toString();
            Meal meal = readMeal(filePath);
            for (Recipe recipe : meal.getCuisines())
            {
              for (Ingredient i : recipe.getIngredients())
              {
                boolean hasIngredient = i.getName().toLowerCase().equals(ingredient.toLowerCase());
                if (include && hasIngredient || !include && !hasIngredient)
                {
                  meals.add(meal);
                }
              }
            }
          }
          catch (IOException | ClassNotFoundException e)
          {
            e.printStackTrace();
          }
        });

    return meals;
  }

}
