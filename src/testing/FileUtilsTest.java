package testing;

import org.junit.jupiter.api.*;
import utilities.Cuisine;
import utilities.FileUtils;
import utilities.Ingredient;
import utilities.Meal;
import utilities.Recipe;
import utilities.Unit;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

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
  private Recipe testRecipe2;

  @BeforeEach
  public void setUp() throws IOException
  {
    testMeal = new Meal("Chicken Biryani");
    testRecipe = new Recipe("Rice", 3, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    testRecipe2 = new Recipe("Rice", 3, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    testRecipe.addIngredient(new Ingredient("egg", "egg", 2.0, Unit.OUNCE));
    testRecipe2.addIngredient(new Ingredient("flour", "powder", 1.0, Unit.POUND));
    testMeal.addCuisine(testRecipe);
    testMeal.addCuisine(testRecipe2);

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
    FileUtils.save(BAD_PATH, testMeal);
    FileUtils.save("bad_path", null);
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
  public void testReadInvalidPath() throws ClassNotFoundException, IOException
  {
    FileUtils.read(BAD_PATH);
  }

  @Test
  public void testReadWithoutExtension() throws ClassNotFoundException, IOException
  {
    FileUtils.read("test_meal");
  }

  @Test
  public void testReadUnsupportedExtension() throws ClassNotFoundException, IOException
  {
    FileUtils.read("test_file.txt");
  }
  
  @Test
  public void testSearchRecipe() throws IOException {
    List<Cuisine> results = FileUtils.searchRecipe(RECIPE_PATH, "egg", true);
    assertTrue(results.size() == 1);
  }
  
  @Test
  public void testSearchRecipeFalse() throws IOException {
    List<Cuisine> results = FileUtils.searchRecipe(RECIPE_PATH, "egg", false);
    assertTrue(results.size() == 0);
  }
  
  @Test
  public void testSearchMeal() throws IOException {
    List<Cuisine> results = FileUtils.searchMeal(MEAL_PATH, "egg", true);
    assertTrue(results.size() == 1);
  }
  
  @Test
  public void testSearchMealFalse() throws IOException {
    List<Cuisine> results = FileUtils.searchMeal(MEAL_PATH, "egg", false);
    assertTrue(results.size() == 0);
  }
  
  @Test
  public void testSearchMealOneWithOneWithout() throws IOException {
    List<Cuisine> results = FileUtils.searchMeal(MEAL_PATH, "egg", true);
    assertTrue(results.size() == 1);
  }
  
  @Test
  public void testSearchMealOneWithOneWithoutFalse() throws IOException {
    List<Cuisine> results = FileUtils.searchMeal(MEAL_PATH, "egg", false);
    assertTrue(results.size() == 0);
  }
  
  @Test
  public void testSearchMealBothFalse() throws IOException {
    List<Cuisine> results = FileUtils.searchMeal(MEAL_PATH, "sugar", false);
    assertTrue(results.size() == 1);
  }
}
