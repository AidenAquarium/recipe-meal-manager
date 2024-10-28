package utilities;

public interface Cuisine
{

  /**
   * Sets the name for this Cuisine.
   * @param name  the new name for the Recipe.
   */
  public void setName(final String name);

  /**
   * @return  the number of people served by this Cuisine.
   */
  public int getNumServes();

  /**
   * Sets the number of people served by this Cuisine.
   * @param numServes  the new number of people served by this Cuisine.
   */
  public void setNumServes();
}
