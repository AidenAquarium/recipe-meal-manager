package testing;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import utilities.Ingredient;
import utilities.Recipe;
import utilities.Step;
import utilities.Unit;
import utilities.Utensil;


class RecipeTest
{
  List<Step> stepListEmpty = new ArrayList<Step>();
  List<Step> stepList1 = new ArrayList<Step>();
  
  List<Utensil> utensilListEmpty = new ArrayList<Utensil>();
  List<Utensil> utensilList1 = new ArrayList<Utensil>();
  
  List<Ingredient> ingredientListEmpty = new ArrayList<Ingredient>();
  List<Ingredient> ingredientList1 = new ArrayList<Ingredient>();
  
  Utensil utensil1 = new Utensil("spoon");
  Utensil utensil2 = new Utensil("spatula");
  Utensil utensil3 = new Utensil("small bowl");
  Utensil utensil4 = new Utensil("spoon");
  Utensil utensil5 = new Utensil("spoon");
  
  Ingredient ingredient1 = new Ingredient();
  Ingredient ingredient2 = new Ingredient("cinnamon", "ground", 0.25, Unit.TEASPOONS);
  Ingredient ingredient3 = new Ingredient("milk", "", 1.0, Unit.CUP);
  
  Step step1 = new Step(ingredient1, utensil1, "saute", "tender but not brown", 1);
  Step step2 = new Step (ingredient3, utensil3, "put", "", 2);
  
  
  Recipe r1 = new Recipe();
  Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
  
  @BeforeEach
  void setup()
  {
    stepList1.add(step1);
    stepList1.add(step2);
  }

  @Test
  void testConstructor()
  {
    assertEquals("", r1.getName());
    assertEquals(0, r1.getNumServes());
    assertEquals(stepListEmpty, r1.getSteps());
    assertEquals(utensilListEmpty, r1.getUtensils());
    assertEquals(ingredientListEmpty, r1.getIngredients());
  }
  
  @Test
  void testName()
  {
    assertEquals("Casserole", r2.getName());
    r2.setName("Fried Chicken");
    assertEquals("Fried Chicken", r2.getName());
  }
  
  @Test
  void testSteps()
  {
    
  }
  
  @Test
  void testIngredients()
  {
    
  }
  
  @Test
  void testUtensils()
  {
    
  }

}
