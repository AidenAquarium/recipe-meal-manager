package testing;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;
import utilities.*;

public class MealTest
{

  private Meal meal1;
  private Meal meal2;
  private Recipe recipe1;
  private Recipe recipe2;


  @BeforeEach
  public void setUp()
  {
    meal1 = new Meal("Chicken Biryani");
    meal2 = new Meal("Chicken");
    recipe1 = new Recipe("Rice", 3, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    recipe2 = new Recipe("Chicken", 2, new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
    meal2.addCuisine(recipe1);    
    meal2.addCuisine(recipe2);

  }

  @Test
  public void testConstructor()
  {
    assertEquals("Chicken Biryani", meal1.getName(), "The name should be set correctly");
    assertEquals(0, meal1.getNumServes(), "Number of serves should initialize to zero");
    assertTrue(meal1.getCuisines().isEmpty(), "Cuisines list should be empty initially");
  }

  @Test
  public void testGetNameandSetName()
  {
    assertEquals("Chicken Biryani", meal1.getName());
    meal1.setName("Chicken");
    assertEquals("Chicken", meal1.getName());

  }

  @Test
  public void testAddCuisine()
  {
    meal1.addCuisine(meal2);
    assertEquals(5, meal1.getNumServes(),
        "Number of serves should increment with each added cuisine");
    assertEquals(1, meal1.getCuisines().size(),
        "Cuisines list should contain one item after addition");
    assertTrue(meal1.getCuisines().contains(meal2),
        "Cuisines list should contain the added cuisine");

    meal1.addCuisine(recipe1);
    assertEquals(8, meal1.getNumServes(), "Number of serves should reflect total cuisines added");
    assertEquals(2, meal1.getCuisines().size(),
        "Cuisines list should contain two items after adding second cuisine");
  }

  @Test
  public void testRemoveCuisine()
  {
    meal1.addCuisine(meal2);
    meal1.addCuisine(recipe2);
    assertEquals(7, meal1.getNumServes(), "Adding two cuisines should increment serves to two");

    assertTrue(meal1.removeCuisine(recipe2));
    assertFalse(meal1.removeCuisine(recipe2));
    assertEquals(5, meal1.getNumServes(),
        "Removing a cuisine should decrement the number of serves");
    assertFalse(meal1.getCuisines().contains(recipe2),
        "Removed cuisine should not be in the list");

    meal1.removeCuisine(meal2);
    assertEquals(0, meal1.getNumServes(),
        "Removing all cuisines should reset the number of serves to zero");
    assertTrue(meal1.getCuisines().isEmpty(),
        "Cuisines list should be empty after removing all items");
  }

  @Test
  public void testToString()
  {
    assertEquals("Chicken Biryani", meal1.toString(), "toString should return the meal1's name");
  }
}
