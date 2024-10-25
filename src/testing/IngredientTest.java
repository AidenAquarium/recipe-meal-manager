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
  
  String ingredientName = "cinnamon";
  String ingredientDetails = "ground";
  Double ingredientAmount = 0.25;
  String ingredientAmountType = "teaspoons";
  String emptyStr = "";
  
  Ingredient testIngredient = new Ingredient(ingredientName, ingredientDetails,
      ingredientAmount, ingredientAmountType);
  /**
   * Testing method for Constructor.
   */
  @Test
  public void testCtorInvalid() 
  {
    try 
    {
      testIngredient = new Ingredient(null, ingredientDetails,
          ingredientAmount, ingredientAmountType);
      fail();
    } catch (IllegalArgumentException e) 
    {
      
    }
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(null, ingredientDetails,
            ingredientAmount, ingredientAmountType));
    
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(emptyStr, ingredientDetails,
            ingredientAmount, ingredientAmountType));
    
    
    // IngredientDetails
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(ingredientName, null,
            ingredientAmount, ingredientAmountType));
   
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(ingredientName, emptyStr,
            ingredientAmount, ingredientAmountType));
    
    
    // IngredientAmount
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(ingredientName, ingredientDetails,
            null, ingredientAmountType));
    
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(ingredientName, ingredientDetails,
            0.0, ingredientAmountType));
    
    
    // IngredientAmountType
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(ingredientName, ingredientDetails,
            ingredientAmount, null));
    
    assertThrows(
        IllegalArgumentException.class,
        () -> testIngredient = new Ingredient(ingredientName, ingredientDetails,
            ingredientAmount, emptyStr));
  }
  
  /**
   * Testing method for regular.
   */
  @Test
  public void testCtorRegular()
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
  
  /**
   * Testing method for getDetails.
   */
  @Test
  public void testGetDetails() 
  {
    assertEquals(ingredientDetails, testIngredient.getDetails());
  }
  
  /**
   * Testing method for getIngredientAmount.
   */
  @Test
  public void testGetIngredientAmount() 
  {
    assertEquals(ingredientAmount, testIngredient.getIngredientAmount());
  }
  
  /**
   * Testing Method for unit of measurement. 
   */
  @Test
  public void testGetUnitOfMeasurement() 
  {
    assertEquals(ingredientAmountType, testIngredient.getUnitOfMeasurement());
  }
  
  /**
   * Default Ctor test.
   */
  @Test
  public void testCtorDefault() 
  {
    testIngredient = new Ingredient();
    
    assertEquals(testIngredient.getName(), "beef");
    assertEquals(testIngredient.getDetails(), "ground");
    assertEquals(testIngredient.getIngredientAmount(), 1.0);  
    assertEquals(testIngredient.getUnitOfMeasurement(), "pounds");

  }
}
