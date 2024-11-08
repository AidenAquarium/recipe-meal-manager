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
    CalorieCalculator c = new CalorieCalculator();
    //this is all like 0.00000002 off but aside from that it works
    assertEquals(275, CalorieCalculator.getCalories(Nutrition.ALCOHOL, 275, Unit.GRAM));
    assertEquals(275, Math.round(CalorieCalculator.getCalories(Nutrition.ALCOHOL, 275/28.34952, Unit.OUNCE)));
    assertEquals(275, Math.round(CalorieCalculator.getCalories(Nutrition.ALCOHOL, 9.70034060541/16, Unit.POUND)));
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
      CalorieCalculator.getCalories(Nutrition.ALCOHOL, -5.0, Unit.CUP);
      fail("Calorie Calculator failed to throw an IllegalArgumentException when the Amount was negative");
    }
    catch(IllegalArgumentException iae)
    {
      // this is expected
    }
    
    try
    {
      CalorieCalculator.getCalories(Nutrition.ALCOHOL, 275, null);
      fail("Calorie Calculator failed to throw a NullPointerException when the Unit was null");
    }
    catch(NullPointerException npe)
    {
      // this is expected
    }

  }

}
