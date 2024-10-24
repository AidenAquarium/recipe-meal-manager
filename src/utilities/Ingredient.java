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
  private Double ingredientAmount;
  private String unitOfMeasurement;
  
  /**
   * Constructor for ingredient objects.
   * 
   * @param name Name of the ingredient
   * @param details Details of the ingredient
   * @param ingredientAmount Amount of ingredient
   * @param unitOfMeasurement Unit used in the amount of ingredient
   */
  public Ingredient(final String name, final String details, 
      final Double ingredientAmount, final String unitOfMeasurement) 
  {
    this.name = name;
    this.details = details;
    this.ingredientAmount = ingredientAmount;
    this.unitOfMeasurement = unitOfMeasurement;
  }
  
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
   * Get the details of the ingredient.
   * 
   * Example: ground, diced, shredded
   * 
   * @return Details of the ingredient.
   */
  public String getDetails()
  {
    return details;
  }

  
}
