package testing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import utilities.*;

class EnumTest
{

  @Test
  void testNutritionValues()
  {
    assertNotNull(Nutrition.ALCOHOL);
    assertNotNull(Nutrition.APPLE);
    assertNotNull(Nutrition.BUTTER);
  }

  @Test
  void testNutritionGetCalories()
  {
    assertEquals(275, Nutrition.ALCOHOL.getCalories());
    assertEquals(44, Nutrition.APPLE.getCalories());
    assertEquals(750, Nutrition.BUTTER.getCalories());
  }

  @Test
  void testNutritionGetDensity()
  {
    assertEquals(0.79, Nutrition.ALCOHOL.getDensity(), 0.01);
    assertEquals(0.56, Nutrition.APPLE.getDensity(), 0.01);
    assertEquals(0.91, Nutrition.BUTTER.getDensity(), 0.01);
  }

  @Test
  void testNutritionToString()
  {
    assertEquals("ALCOHOL", Nutrition.ALCOHOL.toString());
    assertEquals("APPLE", Nutrition.APPLE.toString());
  }

  
  @Test
  void testNutritionContains()
  {
    assertEquals(Nutrition.ALCOHOL, Nutrition.contains("alCoHol"));
    assertEquals(Nutrition.BUTTER, Nutrition.contains("butter"));
    assertEquals(Nutrition.APPLE, Nutrition.contains("APPLE"));
    assertNull(Nutrition.contains("test"));
  }
  
  @Test
  void testUnitContains()
  {
    assertEquals(Unit.POUND, Unit.contains("pOuNd"));
    assertEquals(Unit.OUNCE, Unit.contains("ounce"));
    assertEquals(Unit.CUP, Unit.contains("CUP"));
    assertNull(Unit.contains("test"));
  }
}
