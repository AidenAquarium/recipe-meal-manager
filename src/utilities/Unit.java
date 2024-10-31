package utilities;

/**
 * A class of all used units in application.
 *
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public enum Unit
{
  PINCHES(1, 'p'), // pinches
  TEASPOONS(16, 'p'), // pinches
  TABLESPOONS(48, 'p'), // pinches
  FLUID_OUNCE(96, 'p'), // pinches
  CUP(768, 'p'), // pinches
  PINT(1536, 'p'), // pinches
  QUART(3072, 'p'), // pinches
  GALLON(12288, 'p'), // pinches
  MILLILITERS(3.246146131354627, 'p'), // pinches
  DRAM(1, 'd'), // dram
  OUNCE(16, 'd'), // dram
  POUND(256, 'd'), // dram
  GRAM(0.564383453405913, 'd'), // dram
  INDIVIDUAL(-1, 'n');// should not be in unit conversion GUI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

  private double amountOfBaseUnit;// this is the amount of base units in one unit Ex: 96 Pinches in
                                  // a Fluid Ounce
  // the base units are drams and pinches depending if it is mass or volume units
  // on the units to the right in the comment should be the base unit used

  private char baseUnitName;

  Unit(final double amountOfBaseUnit, final char baseUnitName)
  {
    this.amountOfBaseUnit = amountOfBaseUnit;
    this.baseUnitName = baseUnitName;
  }

  /**
   * A representation of the utensils, ingredients, and steps used to prepare a particular dish.
   *
   * @return the base amount of base used
   */
  public double getAmountofBase()
  {
    return amountOfBaseUnit;
  }

  /**
   * A representation of the utensils, ingredients, and steps used to prepare a particular dish.
   *
   * @return the base amount of base used
   */
  public double getBaseName()
  {
    return baseUnitName;
  }

  /**
   * Sees if the unit is supported.
   * 
   * @param name
   *          the name of the unit
   * 
   * @return the unit if the unit is supported
   */
  public static Unit contains(final String name)
  {
    for (Unit unit : Unit.values())
    {
      if (unit.name().equalsIgnoreCase(name))
      {
        return unit;
      }
    }
    return null;
  }

  /**
   * Returns the Unit Name.
   * 
   * @return String the unit string
   */
  public String toString()
  {
    return this.name();
  }

}
