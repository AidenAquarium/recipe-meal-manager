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
   * @param startUnit
   *          the original unit
   * @param startAmount
   *          the amount in original unit
   * @param endUnit
   *          the new unit getting converted to
   * @param ingredient
   *          the ingredient that is getting converted *only used if weight to volume conversion or
   *          vice versa
   *
   * @return the amount of original unit in new unit
   */
  public static double convert(final Unit startUnit, final double startAmount, final Unit endUnit,
      final String ingredient)
  {
    if (startUnit.getBaseName() == endUnit.getBaseName())
    {
      return (startAmount * startUnit.getAmountofBase()) / endUnit.getAmountofBase();
    }
    if (startUnit.getBaseName() == 'p')
    {
      return convertDiffBasePFirst(startUnit, startAmount, endUnit, ingredient);
    }
    return convertDiffBaseDFirst(startUnit, startAmount, endUnit, ingredient);
  }

  private static double convertDiffBasePFirst(final Unit startUnit, final double startAmount,
      final Unit endUnit, final String ingredient)
  {
    double temp = convert(startUnit, startAmount, Unit.MILLILITERS, ingredient);
    temp *= IngredientFile.ingredients.get(ingredient)[1];
    return convert(Unit.GRAM, temp, endUnit, ingredient);
  }

  private static double convertDiffBaseDFirst(final Unit startUnit, final double startAmount,
      final Unit endUnit, final String ingredient)
  {
    double temp = convert(startUnit, startAmount, Unit.GRAM, ingredient);
    temp /= IngredientFile.ingredients.get(ingredient)[1];
    return convert(Unit.MILLILITERS, temp, endUnit, ingredient);
  }
}
