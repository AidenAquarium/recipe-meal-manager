package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import utilities.Unit;
import utilities.UnitConversion;

public class UnitConversionTest
{

  private final UnitConversion unitConversion = new UnitConversion();

  @Test
  public void testTeaspoonsToTablespoons()
  {
    double result = unitConversion.convert(Unit.TEASPOONS, 3.0, Unit.TABLESPOONS);
    assertEquals(1.0, result);
  }

  @Test
  public void testCupsToPints()
  {
    double result = unitConversion.convert(Unit.CUP, 2.0, Unit.PINT);
    assertEquals(1.0, result);
  }

  @Test
  public void testFluidOunceToPinches()
  {
    double result = unitConversion.convert(Unit.FLUID_OUNCE, 1.0, Unit.PINCHES);
    assertEquals(96.0, result);
  }

  @Test
  public void testOunceToDram()
  {
    double result = unitConversion.convert(Unit.OUNCE, 1.0, Unit.DRAM);
    assertEquals(16.0, result);
  }

  @Test
  public void testMillilitersToGrams()
  {
    double result = unitConversion.convert(Unit.MILLILITERS, 1.0, Unit.GRAM);
    assertEquals(5.76, result, 0.01);
  }

  @Test
  public void testSameUnitConversion()
  {
    double result = unitConversion.convert(Unit.TEASPOONS, 5.0, Unit.TEASPOONS);
    assertEquals(5.0, result, 0.001);
  }

  @Test
  public void testZeroConversion()
  {
    double result = unitConversion.convert(Unit.TABLESPOONS, 0.0, Unit.CUP);
    assertEquals(0.0, result);
  }
}
