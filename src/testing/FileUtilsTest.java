package testing;

import org.junit.jupiter.api.*;
import utilities.Cuisine;
import utilities.FileUtils;
import utilities.Meal;
import utilities.Recipe;
import java.io.*;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for FileUtils.
 * 
 * Author: Alston Knight
 */
public class FileUtilsTest
{

  private static final String MEAL_PATH = "test_meal.mel";
  private static final String RECIPE_PATH = "test_recipe.rcp";
  private static final String TEST_RECIPE_PATH = "test_recipe";
  private static final String TEST_MEAL_PATH = "test_meal";
  private static final String BAD_PATH = "badpath.test";

  private Meal testMeal;
  private Recipe testRecipe;

  @BeforeEach
  public void setUp() throws IOException
  {
    testMeal = new Meal("Chicken Biryani");
    testRecipe = new Recipe("Rice", 3, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    testMeal.addCuisine(testRecipe);
    
    FileUtils.save(MEAL_PATH, testMeal);
    FileUtils.save(RECIPE_PATH, testRecipe);
  }

  @AfterEach
  public void tearDown()
  {
    deleteFile(MEAL_PATH);
    deleteFile(RECIPE_PATH);
    deleteFile(TEST_MEAL_PATH + ".mel");
    deleteFile(TEST_RECIPE_PATH + ".rcp");
    deleteFile(BAD_PATH);
  }

  private void deleteFile(String path)
  {
    File file = new File(path);
    if (file.exists())
      file.delete();
  }

  @Test
  public void testSave() throws IOException
  {
    // Save files with specified extensions
    FileUtils.save(RECIPE_PATH, testRecipe);
    assertTrue(new File(RECIPE_PATH).exists(), "Recipe file should exist after saving.");

    FileUtils.save(MEAL_PATH, testMeal);
    assertTrue(new File(MEAL_PATH).exists(), "Meal file should exist after saving.");

    // Save files without extensions
    FileUtils.save(TEST_RECIPE_PATH, testRecipe);
    assertTrue(new File(TEST_RECIPE_PATH + ".rcp").exists(),
        "Recipe file should be saved with .rcp extension.");

    FileUtils.save(TEST_MEAL_PATH, testMeal);
    assertTrue(new File(TEST_MEAL_PATH + ".mel").exists(),
        "Meal file should be saved with .mel extension.");

    // Unsupported extensions and null objects
    assertThrows(IllegalArgumentException.class, () -> FileUtils.save(BAD_PATH, testMeal),
        "Should throw IllegalArgumentException for unsupported file extension.");
    assertThrows(IllegalArgumentException.class, () -> FileUtils.save("bad_path", null),
        "Should throw IllegalArgumentException for null cuisine object.");
  }

  @Test
  public void testReadMeal() throws IOException, ClassNotFoundException
  {
    Cuisine cuisine = FileUtils.read(MEAL_PATH);
    assertNotNull(cuisine, "Read meal should not be null.");
    assertTrue(cuisine instanceof Meal, "Expected a Meal object.");
    assertEquals("Chicken Biryani", ((Meal) cuisine).getName(),
        "Meal name should match the saved meal.");
  }

  @Test
  public void testReadRecipe() throws IOException, ClassNotFoundException
  {
    Cuisine cuisine = FileUtils.read(RECIPE_PATH);
    assertNotNull(cuisine, "Read recipe should not be null.");
    assertTrue(cuisine instanceof Recipe, "Expected a Recipe object.");
    assertEquals("Rice", ((Recipe) cuisine).getName(),
        "Recipe name should match the saved recipe.");
  }

  @Test
  public void testReadInvalidPath()
  {
    assertThrows(IllegalArgumentException.class, () -> FileUtils.read(BAD_PATH),
        "Expected IllegalArgumentException for invalid path.");
  }

  @Test
  public void testReadWithoutExtension()
  {
    assertThrows(IllegalArgumentException.class, () -> FileUtils.read("test_meal"),
        "Expected IllegalArgumentException for path without extension.");
  }

  @Test
  public void testReadUnsupportedExtension()
  {
    assertThrows(IllegalArgumentException.class, () -> FileUtils.read("test_file.txt"),
        "Expected IllegalArgumentException for unsupported file extension.");
  }
}
