package testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import utilities.*;

class UtensilTest
{

  private Utensil utensil;
  private Ingredient ingredient1;
  private Ingredient ingredient2;

  @BeforeEach
  void setUp()
  {
    utensil = new Utensil("Spoon", "Stainless Steel");
    ingredient1 = new Ingredient("Salt", "", 1.0, Unit.OUNCE);
    ingredient2 = new Ingredient("Pepper", "", 1.0, Unit.POUND);
  }

  @Test
  void testConstructorWithNameOnly()
  {
    Utensil utensilWithNameOnly = new Utensil("Fork");
    assertEquals("Fork", utensilWithNameOnly.getName());
    assertEquals("", utensilWithNameOnly.getDetails());
    assertTrue(utensilWithNameOnly.getIngredients().isEmpty());
  }

  @Test
  void testConstructorWithNameAndDetails()
  {
    assertEquals("Spoon", utensil.getName());
    assertEquals("Stainless Steel", utensil.getDetails());
    assertTrue(utensil.getIngredients().isEmpty());
  }

  @Test
  void testGetName()
  {
    assertEquals("Spoon", utensil.getName());
  }

  @Test
  void testGetDetails()
  {
    assertEquals("Stainless Steel", utensil.getDetails());
  }

  @Test
  void testGetIngredientsEmpty()
  {
    List<Ingredient> ingredients = utensil.getIngredients();
    assertNotNull(ingredients);
    assertTrue(ingredients.isEmpty());
  }

  @Test
  void testAddIngredient()
  {
    utensil.addIngredient(ingredient1);
    List<Ingredient> ingredients = utensil.getIngredients();
    assertEquals(1, ingredients.size());
    assertEquals(ingredient1, ingredients.get(0));
  }

  @Test
  void testRemoveIngredient()
  {
    utensil.addIngredient(ingredient1);
    utensil.addIngredient(ingredient2);
    assertTrue(utensil.removeIngredient(ingredient1));
    assertEquals(1, utensil.getIngredients().size());
    assertEquals(ingredient2, utensil.getIngredients().get(0));
  }

  @Test
  void testRemoveIngredientNotFound()
  {
    assertFalse(utensil.removeIngredient(ingredient1));
  }

  @Test
  void testToStringWithDetails()
  {
    assertEquals("Spoon (Stainless Steel)", utensil.toString());
  }

  @Test
  void testToStringWithoutDetails()
  {
    Utensil utensilWithoutDetails = new Utensil("Knife");
    assertEquals("Knife", utensilWithoutDetails.toString());
  }
  
  @Test
  void testCompareTo() 
  {
    // Normal Cases
    Utensil utensilFirst = new Utensil("Fork");
    Utensil utensilLast = new Utensil("Knife");
    assertEquals(1, utensilFirst.compareTo(utensilLast));
    assertEquals(utensilLast.compareTo(utensilFirst), -1);
    utensilLast = new Utensil("Fork");
    assertEquals(utensilFirst.compareTo(utensilLast), 0);
    
    // Different type of object
    String otherObject = "";
    assertEquals(utensilFirst.compareTo(otherObject), -1);
    
    // Different lengths of "same" string
    utensilLast = new Utensil("Forks");
    assertEquals(utensilFirst.compareTo(utensilLast), -1);
    assertEquals(utensilLast.compareTo(utensilFirst), 1);
    
  }
}
