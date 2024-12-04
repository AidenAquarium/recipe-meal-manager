package utilities;

/**
 * A class of all used units in application.
 *
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public enum Unit
{
  PINCHES(1, 'p', "IMPERIAL"), // pinches
  TEASPOONS(16, 'p', "BOTH"), // pinches
  TABLESPOONS(48, 'p', "BOTH"), // pinches
  FLUID_OUNCE(96, 'p', "BOTH"), // pinches
  CUP(768, 'p', "BOTH"), // pinches
  PINT(1536, 'p', "METRIC"), // pinches
  QUART(3072, 'p', "IMPERIAL"), // pinches
  GALLON(12288, 'p', "BOTH"), // pinches
  MILLILITERS(3.246146131354627, 'p', "METRIC"), // pinches
  DRAM(1, 'd', "METRIC"), // dram
  OUNCE(16, 'd', "BOTH"), // dram
  POUND(256, 'd', "IMPERIAL"), // dram
  GRAM(0.564383453405913, 'd', "METRIC"), // dram
  INDIVIDUAL(-1, 'n', "SPECIAL");// should not be in unit conversion GUI!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!

  private double amountOfBaseUnit;// this is the amount of base units in one unit Ex: 96 Pinches in
                                  // a Fluid Ounce
  // the base units are drams and pinches depending if it is mass or volume units
  // on the units to the right in the comment should be the base unit used

  private char baseUnitName;
  
  private String type;

  Unit(final double amountOfBaseUnit, final char baseUnitName, final String type)
  {
    this.amountOfBaseUnit = amountOfBaseUnit;
    this.baseUnitName = baseUnitName;
    this.type = type;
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
   * A representation of the utensils, ingredients, and steps used to prepare a particular dish.
   *
   * @return The type of unit
   */
  public String getType()
  {
    return type;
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
