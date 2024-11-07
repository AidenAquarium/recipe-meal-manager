package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import utilities.Nutrition;
import utilities.Unit;
import utilities.UnitConversion;

public class UnitConversionTest
{

  @Test
  public void testTeaspoonsToTablespoons()
  {
    double result = UnitConversion.convert(Unit.TEASPOONS, 3.0, Unit.TABLESPOONS,
        Nutrition.ALCOHOL);
    assertEquals(1.0, result);
  }

  @Test
  public void testCupsToPints()
  {
    double result = UnitConversion.convert(Unit.CUP, 2.0, Unit.PINT, Nutrition.ALCOHOL);
    assertEquals(1.0, result);
  }

  @Test
  public void testFluidOunceToPinches()
  {
    double result = UnitConversion.convert(Unit.FLUID_OUNCE, 1.0, Unit.PINCHES, Nutrition.ALCOHOL);
    assertEquals(96.0, result);
  }

  @Test
  public void testOunceToDram()
  {
    double result = UnitConversion.convert(Unit.OUNCE, 1.0, Unit.DRAM, Nutrition.ALCOHOL);
    assertEquals(16.0, result);
  }

  @Test
  public void testMillilitersToGrams()
  {
    double result = UnitConversion.convert(Unit.MILLILITERS, 9.61538461538462, Unit.GRAM,
        Nutrition.CHICKEN);
    assertEquals(10.0, result, 0.01);
  }

  @Test
  public void testGramToMilliliter()
  {
    double result = UnitConversion.convert(Unit.GRAM, 10.0, Unit.MILLILITERS, Nutrition.CHICKEN);
    assertEquals(9.615, result, 0.1);
  }

  @Test
  public void testSameUnitConversion()
  {
    double result = UnitConversion.convert(Unit.TEASPOONS, 5.0, Unit.TEASPOONS, Nutrition.ALCOHOL);
    assertEquals(5.0, result, 0.001);
  }

  @Test
  public void testZeroConversion()
  {
    double result = UnitConversion.convert(Unit.TABLESPOONS, 0.0, Unit.CUP, Nutrition.ALCOHOL);
    assertEquals(0.0, result);
  }
}
