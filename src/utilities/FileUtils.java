package utilities;

import java.io.*;

/**
 * An assortment of static methods used for reading from and writing to files.
 */
public class FileUtils
{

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
    else if (cuisine instanceof Recipe)
    {
      saveRecipe(path + ".rcp", (Recipe) cuisine);
    }
    else if (cuisine instanceof Meal)
    {
      saveMeal(path + ".mel", (Meal) cuisine);
    }
    else
    {
      throw new IllegalArgumentException("Path must end with .mel for Meal or .rcp for Recipe.");
    }
  }

  private static void saveMeal(String path, Meal meal) throws IOException
  {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path)))
    {
      out.writeObject(meal);
    }
  }

  private static void saveRecipe(String path, Recipe recipe) throws IOException
  {
    try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path)))
    {
      out.writeObject(recipe);
    }
  }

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
      throw new IllegalArgumentException("Path must end with .mel for Meal or .rcp for Recipe.");
    }
  }

  private static Recipe readRecipe(String path) throws IOException, ClassNotFoundException
  {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path)))
    {
      return (Recipe) in.readObject();
    }
  }

  private static Meal readMeal(String path) throws IOException, ClassNotFoundException
  {
    try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path)))
    {
      return (Meal) in.readObject();
    }
  }
}
FileUtils 