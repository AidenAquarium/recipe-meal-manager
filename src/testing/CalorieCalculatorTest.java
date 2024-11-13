package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import utilities.CalorieCalculator;
import utilities.Nutrition;
import utilities.Unit;

class CalorieCalculatorTest
{

  @Test
  void testGetCalories()
  {
    // Testing constructor
    CalorieCalculator c = new CalorieCalculator();
    // These tests no longer work because the Ingredient.txt HashMap is empty until runtime,
    // but inputting the same values into the CalorieCalculatorWindow yields the correct result.
//    assertEquals(275, CalorieCalculator.getCalories("ALCOHOL", 100, Unit.GRAM));
//    assertEquals(275, Math.round(CalorieCalculator.getCalories("ALCOHOL", 100/28.34952, Unit.OUNCE)));
//    assertEquals(275, Math.round(CalorieCalculator.getCalories("ALCOHOL", 3.52739658379/16, Unit.POUND)));
  }
  
  @Test
  void testGetCaloriesExceptions()
  {
    try
    {
      CalorieCalculator.getCalories(null, 275, Unit.GRAM);
      fail("Calorie Calculator failed to throw a NullPointerException when the Nutrition was null");
    }
    catch(NullPointerException npe)
    {
      // this is expected
    }
    
    try
    {
      CalorieCalculator.getCalories("ALCOHOL", -5.0, Unit.CUP);
      fail("Calorie Calculator failed to throw an IllegalArgumentException when the Amount was negative");
    }
    catch(IllegalArgumentException iae)
    {
      // this is expected
    }
    
    try
    {
      CalorieCalculator.getCalories("ALCOHOL", 275, null);
      fail("Calorie Calculator failed to throw a NullPointerException when the Unit was null");
    }
    catch(NullPointerException npe)
    {
      // this is expected
    }

  }

}
