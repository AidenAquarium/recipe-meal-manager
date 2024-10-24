package testing;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


import utilities.Ingredient;
/**
 * Ingredient Testing Class.
 * 
 * @author Aiden Aquino
 * @version 10/24/2024
 */
public class IngredientTest
{
  Ingredient testIngredient;
  
  String ingredientName = "cinnamon";
  String ingredientDetails = "ground";
  Double ingredientAmount = 0.25;
  String ingredientAmountType = "teaspoons";
  
  /**
   * Testing method for Constructor.
   */
  @Test
  public void testCtor() 
  {
    testIngredient = new Ingredient(ingredientName, ingredientDetails,
          ingredientAmount, ingredientAmountType);
  }
  
  /**
   * Testing method for getName.
   */
  @Test
  public void testGetName()
  {
    assertEquals(ingredientName, testIngredient.getName());
  }
  
  // GetDetails Test
  
  // GetIngredientAmount Test
  
  // GetUnitOfMeasurement Test
}
