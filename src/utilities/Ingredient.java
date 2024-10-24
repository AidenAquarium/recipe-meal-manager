package utilities;

/**
 * Ingredient Class.
 * 
 * @author Aiden Aquino
 * @version 10/24/2024
 */
public class Ingredient
{
  private String name;
  private String details;
  private int ingredientAmount;
  private String unitOfMeasurement;
  
  /**
   * Get the name of the ingredient.
   * 
   * @return Name of the ingredient
   */
  public String getName()
  {
    return name;
  }
  
  /**
   * Set the name of the ingredient.
   * 
   * @param name Name to be set.
   */
  public void setName(final String name)
  {
    this.name = name;
  }
  
}
