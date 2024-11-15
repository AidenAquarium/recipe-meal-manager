package utilities;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * An assortment of static methods used for reading from and writing to files.
 * 
 * @authoer Alston Knight
 * @version Sprint 1
 */
public class FileUtils
{
  /**
   * Empty constructor (Static class)
   */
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

  /**
   * Method for searching for recipes
   * 
   * @param path
   *          Path to search
   * @param ingredient
   *          String name of ingredient to search for
   * @param include
   *          Boolean for whether to check for if it includes or not
   * @return A list of recipes
   * @throws IOException
   *           If failed to read for any reason
   */
  public static List<Cuisine> searchRecipe(String path, String ingredient, boolean include)
      throws IOException
  {
    List<Cuisine> recipes = new ArrayList<>();
    Files.walk(Paths.get(path)).filter(Files::isRegularFile)
        .filter(file -> file.toString().endsWith(".rcp")).forEach(file -> {
          try
          {
            String filePath = file.toString();
            Recipe recipe = readRecipe(filePath);

            boolean found = false;
            for (Ingredient i : recipe.getIngredients())
            {
              boolean hasIngredient = i.getName().equalsIgnoreCase(ingredient);

              if (include && hasIngredient)
              {
                found = true;
                break;
              }
              else if (!include && hasIngredient)
              {
                found = false;
                break;
              }
              else if (!include)
              {
                found = true;
              }
            }
            if (found)
            {
              recipes.add(recipe);
            }
          }
          catch (IOException | ClassNotFoundException e)
          {
            e.printStackTrace();
          }
        });

    return recipes;
  }

  /**
   * Method for searching for meals
   * 
   * @param path
   *          Path to search
   * @param ingredient
   *          String name of ingredient to search for
   * @param include
   *          Boolean for whether to check for if it includes or not
   * @return A list of meals
   * @throws IOException
   *           If failed to read for any reason
   */
  public static List<Cuisine> searchMeal(String path, String ingredient, boolean include)
      throws IOException
  {
    List<Cuisine> meals = new ArrayList<>();
    Files.walk(Paths.get(path)).filter(Files::isRegularFile)
        .filter(file -> file.toString().endsWith(".mel")).forEach(file -> {
          try
          {
            String filePath = file.toString();
            Meal meal = readMeal(filePath);

            boolean found = false;
            outerLoop: for (Recipe recipe : meal.getCuisines())
            {
              for (Ingredient i : recipe.getIngredients())
              {
                boolean hasIngredient = i.getName().equalsIgnoreCase(ingredient);

                if (include && hasIngredient)
                {
                  found = true;
                  break outerLoop;
                }
                else if (!include && hasIngredient)
                {
                  found = false;
                  break outerLoop;
                }
                else if (!include)
                {
                  found = true;
                }
              }
            }

            if (found)
            {
              meals.add(meal);
            }
          }
          catch (IOException | ClassNotFoundException e)
          {
            e.printStackTrace();
          }
        });

    return meals;
  }

  /**
   * Method for printing a JFrame
   * 
   * @param frame
   *          The frame to print
   * @param name
   *          The name to use for the job (usually cuisine's name)
   */
  public static void print(JFrame frame, String name)
  {
    PrinterJob job = PrinterJob.getPrinterJob();
    job.setJobName(name);

    job.setPrintable((graphics, pageFormat, pageIndex) -> {
      if (pageIndex > 0)
      {
        return Printable.NO_SUCH_PAGE;
      }

      // FACTOR FOR RESOLUTION (HIGHER NUMBER = HIGHER RESOLUTION) - (NOTE: EXPONENTIALLY SCALES
      // FILE SIZE FOR PDF)
      double resolutionScale = 4.0;

      Dimension frameSize = frame.getContentPane().getSize();
      int width = (int) (frameSize.width * resolutionScale);
      int height = (int) (frameSize.height * resolutionScale);

      BufferedImage buffer = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
      Graphics2D g2d = buffer.createGraphics();
      g2d.scale(resolutionScale, resolutionScale);
      frame.getContentPane().printAll(g2d);

      // Calculate scale factor based on scaled image
      double scaleX = pageFormat.getImageableWidth() / width;
      double scaleY = pageFormat.getImageableHeight() / height;
      double fitScale = Math.min(scaleX, scaleY);

      // Calculator Center of screen
      double x = (pageFormat.getImageableWidth() - fitScale * width) / 2;
      double y = (pageFormat.getImageableHeight() - fitScale * height) / 2;

      // Translate, scale and draw image
      Graphics2D g = (Graphics2D) graphics;
      g.translate(pageFormat.getImageableX() + x, pageFormat.getImageableY() + y);
      g.scale(fitScale, fitScale);
      g.drawImage(buffer, 0, 0, null);

      g2d.dispose();
      return Printable.PAGE_EXISTS;
    });

    if (job.printDialog())
    {
      try
      {
        job.print();
      }
      catch (PrinterException e)
      {
        e.printStackTrace();
      }
    }
  }

}
