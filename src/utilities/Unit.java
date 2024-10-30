package utilities;

/**
 * A class of all used units in application.
 *
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public enum Unit
{
  PINCHES(1), // pinches
  TEASPOONS(16), // pinches
  TABLESPOONS(48), // pinches
  FLUID_OUNCE(96), // pinches
  CUP(768), // pinches
  PINT(1536), // pinches
  QUART(3072), // pinches
  GALLON(12288), // pinches
  MILLILITERS(3.246146131354627), // pinches
  DRAM(1), // dram
  OUNCE(16), // dram
  POUND(256), // dram
  GRAM(0.564383453405913);// Dram

  private double amountOfBaseUnit;// this is the amount of base units in one unit Ex: 96 Pinches in
                                  // a Fluid Ounce
  // the base units are drams and pinches depending if it is mass or volume units
  // on the units to the right in the comment should be the base unit used

  Unit(final double amountOfBaseUnit)
  {
    this.amountOfBaseUnit = amountOfBaseUnit;
  }

  /**
   * A representation of the utensils, ingredients, and steps used to prepare a particular dish.
   *
   *@return the base amount of base used
   */
  public double getAmountofBase()
  {
    return amountOfBaseUnit;
  }

}
