package utilities;

import java.io.*;

/**
 * An assortment of static methods used for reading from and writing to files.
 */
public class FileUtils
{

  public static void save(String path) {
    
  }
  
  public static void save(Cuisine cuisine) throws IOException
  {
    if (cuisine instanceof Recipe)
    {
      saveRecipe((Recipe) cuisine);
    }
    else if (cuisine instanceof Meal)
    {
      saveMeal((Meal) cuisine);
    }
  }

  public static void saveMeal(Meal meal) throws IOException
  {
    try (ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream(meal.getName() + ".mel")))
    {
      out.writeObject(meal);
    }
  }

  public static void saveRecipe(Recipe recipe) throws IOException
  {
    try (ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream(recipe.getName() + ".rcp")))
    {
      out.writeObject(recipe);
    }
  }
  
  public static Cuisine read(String path) {
    return new Recipe();
  }

  /**
   * Method for reading a recipe from a file
   * 
   * @return Recipe read from the file
   */
  public static Recipe readRecipe(String fileName) throws IOException, ClassNotFoundException
  {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName)))
    {
      return (Recipe) in.readObject();
    }
  }

  /**
   * Method for reading a meal from a file
   * 
   * @return Meal read from the file
   */
  public static Meal readMeal(String fileName) throws IOException, ClassNotFoundException
  {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName)))
    {
      return (Meal) in.readObject();
    }
  }
}
