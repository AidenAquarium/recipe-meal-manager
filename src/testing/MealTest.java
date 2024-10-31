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
    assertEquals("Chicken Biryani", meal1.getName());
    assertEquals(0, meal1.getNumServes());
    assertTrue(meal1.getCuisines().isEmpty());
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
    assertEquals(5, meal1.getNumServes());
    assertEquals(1, meal1.getCuisines().size());
    assertTrue(meal1.getCuisines().contains(meal2));

    meal1.addCuisine(recipe1);
    assertEquals(8, meal1.getNumServes());
    assertEquals(2, meal1.getCuisines().size());
  }

  @Test
  public void testRemoveCuisine()
  {
    meal1.addCuisine(meal2);
    meal1.addCuisine(recipe2);
    assertEquals(7, meal1.getNumServes());

    assertTrue(meal1.removeCuisine(recipe2));
    assertFalse(meal1.removeCuisine(recipe2));
    assertEquals(5, meal1.getNumServes());
    assertFalse(meal1.getCuisines().contains(recipe2));

    meal1.removeCuisine(meal2);
    assertEquals(0, meal1.getNumServes());
    assertTrue(meal1.getCuisines().isEmpty());
  }

  @Test
  public void testToString()
  {
    assertEquals("Chicken Biryani", meal1.toString());
  }
  
  
  @Test
  void testCompareTo()
  {
    List<Step> stepList1 = new ArrayList<Step>();

    Meal test1 = new Meal("test1");
    Recipe rDiff1 = new Recipe("Casserole", 4, new ArrayList<>(), 
          new ArrayList<>(), new ArrayList<>());
    Meal test1Diff = new Meal("test1");
    Meal test2 = new Meal("test2");
    test1.addCuisine(rDiff1);
    Recipe rDiff1Diff = new Recipe("Chicken", 4, new ArrayList<>(), 
        new ArrayList<>(), new ArrayList<>());

    assertEquals(1, test1.compareTo(test2));
    assertEquals(1, test1.compareTo(test1Diff));
    test1Diff.addCuisine(rDiff1Diff);
    assertEquals(1, test1.compareTo(test1Diff));

  }
}
