package utilities;

/**
 * A Calculator class that finds the number of calories for a specified amount of some ingredient.
 * 
 * @author Sheldon Phillips
 * @version Sprint 2 (11/8/2024)
 */
public class CalorieCalculator
{
  /**
   * Returns the calories in the specified amount of any unit of food.
   * @param food  the food to calculate the calories for
   * @param amount  the number of unit of food that we want to know the calories of
   * @param unit  the unit that amount specifies the number of (ex cups, grams, etc)
   * @throws NullPointerException if food or unit are null
   * @throws IllegalArgumentException if amount is negative
   * @return  the number of calories in amount units of food.
   */
  public static double getCalories(final String food, final double amount, final Unit unit) 
  {
    if (food == null)
    {
      throw new NullPointerException("Food parameter cannot be null.");
    }
    if (unit == null)
    {
      throw new NullPointerException("Unit parameter cannot be null");
    }
    if (amount < 0)
    {
      throw new IllegalArgumentException("Amount parameter cannot be negative");
    }
    double grams =  UnitConversion.convert(unit, amount, Unit.GRAM, food);
    return (grams * IngredientFile.ingredients.get(food)[0]) / 100;
  }
}
