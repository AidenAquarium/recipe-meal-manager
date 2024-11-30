package testing;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import utilities.*;


class RecipeTest
{
  List<Step> stepListEmpty = new ArrayList<Step>();
  List<Step> stepList1 = new ArrayList<Step>();
  List<Step> stepListOutOfOrder = new ArrayList<Step>();

  
  List<Utensil> utensilListEmpty = new ArrayList<Utensil>();
  List<Utensil> utensilList1 = new ArrayList<Utensil>();
  
  List<Ingredient> ingredientListEmpty = new ArrayList<Ingredient>();
  List<Ingredient> ingredientList1 = new ArrayList<Ingredient>();
  List<Ingredient> ingredientListCalTest = new ArrayList<Ingredient>();
  
  List<Recipe> recipeListEmpty = new ArrayList<Recipe>();
  List<Recipe> recipeList1 = new ArrayList<Recipe>();
  List<Recipe> recipeListCalTest = new ArrayList<Recipe>();
  
  Utensil utensil1 = new Utensil("spoon");
  Utensil utensil2 = new Utensil("spatula");
  Utensil utensil3 = new Utensil("small bowl");
  Utensil utensil4 = new Utensil("grinder");
  Utensil utensil5 = new Utensil("ladle");
  Utensil utensil6 = new Utensil("colander");
  
  Ingredient ingredient1 = new Ingredient();
  Ingredient ingredient2 = new Ingredient("cinnamon", "ground", 0.25, Unit.TEASPOONS);
  Ingredient ingredient3 = new Ingredient("milk", "", 1.0, Unit.CUP);
  Ingredient ingredient4 = new Ingredient("butter", "melted", 8.0, Unit.TABLESPOONS);
  
  Ingredient ingredientCalTest1 = new Ingredient("alcohol", "", 100.0, Unit.GRAM);
  Ingredient ingredientCalTest2 = new Ingredient("tomato", "", 20.0, Unit.GRAM);
  
  Step step1 = new Step(ingredient1, utensil1, "saute", "tender but not brown", 1, -1);
  Step step2 = new Step (ingredient3, utensil3, "put", "", 2, -1);
  Step step3 = new Step(ingredient2, utensil4, "grind", "until fine", 3, -1);
  Step step4 = new Step (utensil3, utensil5, "slap", "until satisfied", 4, -1);
  
  
  Recipe r1 = new Recipe();
  Recipe r2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilList1);
  Recipe r3 = new Recipe("Pot Pie", 6, stepListOutOfOrder, ingredientList1, utensilList1);
  Recipe r4 = new Recipe("Calorie Test", 1, stepList1, ingredientListCalTest, utensilList1);
  
  @BeforeEach
  void setup()
  {
    stepList1.add(step1);
    stepList1.add(step2);
    stepList1.add(step3);
    
    stepListOutOfOrder.add(step2);
    stepListOutOfOrder.add(step3);
    stepListOutOfOrder.add(step1);
    
    ingredientList1.add(ingredient3);
    ingredientList1.add(ingredient2);
    ingredientList1.add(ingredient1);
    
    ingredientListCalTest.add(ingredientCalTest1);
    ingredientListCalTest.add(ingredientCalTest2);
    
    utensilList1.add(utensil1);
    utensilList1.add(utensil2);
    utensilList1.add(utensil3);
    utensilList1.add(utensil4);
    utensilList1.add(utensil5);

    recipeList1.add(r1);
    recipeList1.add(r2);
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
  void testPeopleServes()
  {
    assertEquals(4, r2.getNumServes());
    r2.setNumServes(5);
    assertEquals(5, r2.getNumServes());
  }
  
  @Test
  void testSteps()
  {
    // Steps must be in order according to their position value
    List<Step> s1 = r3.getSteps();
    assertEquals(step1, s1.get(0));
    assertEquals(step2, s1.get(1));
    assertEquals(step3, s1.get(2));
    
    r3.addStep(step4);
    assertEquals(step4, r3.getSteps().get(3));
    
    r3.removeStep(step1);
    assertEquals(step2, r3.getSteps().get(0));
  }
  
  @Test
  void testIngredients()
  {
    // Ingredients must be in alphabetical order
    List<Ingredient> ingreds1 = r2.getIngredients();
    assertEquals(ingredient1, ingreds1.get(0));
    assertEquals(ingredient2, ingreds1.get(1));
    assertEquals(ingredient3, ingreds1.get(2));
    
    List<Ingredient> ingreds2 = r3.getIngredients();
    assertEquals(ingredient1, ingreds2.get(0));
    assertEquals(ingredient2, ingreds2.get(1));
    assertEquals(ingredient3, ingreds2.get(2));

    r3.addIngredient(ingredient4);
    ingreds2 = r3.getIngredients();
    assertEquals(ingredient4, ingreds2.get(1));
    r3.removeIngredient(ingredient1);
    assertEquals(ingredient4, ingreds2.get(0));
  }
  
  @Test
  void testUtensils()
  {
    r2.addUtensil(utensil6);
    assertEquals(utensil6, utensilList1.get(5));
    
    r2.removeUtensil(utensil1);
    assertEquals(5, utensilList1.size());
  }
  
  @Test
  void testRecipe()
  {
    r2.addRecipe(r3);
    assertEquals(r3, r2.getRecipes().get(0));
    
    r2.removeRecipe(r3);
    assertEquals(0, r2.getRecipes().size());
  }
  
  @Test
  void testGetCalories()
  {
    assertEquals(120, r4.getCalories());
  }
  
  @Test
  void testGetCaloriesRecipe() 
  {   
    r2.removeIngredient(ingredient1);
    r2.removeIngredient(ingredient2);
    double calories = r2.getCalories();

    System.out.println(calories);
  }
  
  @Test
  void testCompareTo()
  {
    assertEquals(0, r2.compareTo(r2));
    Recipe rDiff1 = new Recipe("Casserole", 4, stepList1, ingredientListEmpty, utensilList1);
    Recipe rDiff2 = new Recipe("Casserole", 4, stepList1, ingredientList1, utensilListEmpty);
    Recipe rDiff3 = new Recipe("Not Casserole", 4, stepList1, ingredientList1, utensilList1);
    Recipe rDiff4 = new Recipe("Casserole", 5, stepList1, ingredientList1, utensilList1);
    Recipe rDiff5 = new Recipe("Casserole", 4, stepListOutOfOrder, ingredientList1, utensilList1);
    assertEquals(1, r2.compareTo(rDiff1));
    assertEquals(1, r2.compareTo(rDiff2));
    assertEquals(1, r2.compareTo(rDiff3));
    assertEquals(1, r2.compareTo(rDiff4));
    assertEquals(1, r2.compareTo(rDiff5));
    assertEquals(1, r1.compareTo(r2));
    Meal test = new Meal("test");
    assertEquals(-1, r1.compareTo(test));
    
    Recipe rDiff6 = new Recipe("Casserole", 4, stepListOutOfOrder, ingredientList1, 
          utensilList1, recipeList1);
    assertEquals(1, rDiff5.compareTo(rDiff6));
  }

}
