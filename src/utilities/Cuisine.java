package utilities;

/**
 * Ingredient Class.
 * 
 * @author Griffin Mahoney
 * @version Sprint 1
 */
public interface Cuisine extends Comparable<Cuisine>
{

  /**
   * Sets the name for this Cuisine.
   * 
   * @param name
   *          the new name for the Recipe.
   */
  public void setName(final String name);

  /**
   * @return the number of people served by this Cuisine.
   */
  public int getNumServes();

  /**
   * @return gets the name from the cuisine
   */
  public String getName();
}
