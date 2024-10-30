package utilities;

/**
 * The Unit conversion that will get any conversion as long as same base unit.
 *
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public class UnitConversion
{
  
  /**
   * The unit conversion method.
   *
   *@param startUnit the original unit
   *@param startAmount the amount in original unit
   *@param endUnit the new unit getting converted to
   *
   *@return the amount of original unit in new unit
   */
  public double convert(final Unit startUnit, final double startAmount, final Unit endUnit)
  {
    return (startAmount * startUnit.getAmountofBase()) / endUnit.getAmountofBase();
  }
}
