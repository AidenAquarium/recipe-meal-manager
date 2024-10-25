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
   * 
   * @throws IllegalArgumentException Throws if any argument is null or empty.
   */
  public Ingredient(final String name, final String details, 
      final Double ingredientAmount, final String unitOfMeasurement) throws IllegalArgumentException
  {
    // If any of the arguments are empty or null, Throw an IllegalArguementException
    if (name == null || name.strip().length() == 0
        || details == null || details.strip().length() == 0
        || ingredientAmount == null || ingredientAmount == 0.0
        || unitOfMeasurement == null || unitOfMeasurement.strip().length() == 0) 
    {
      throw new IllegalArgumentException();
    } 
    
    this.name = name;
    this.details = details;
    this.ingredientAmount = ingredientAmount;
    this.unitOfMeasurement = unitOfMeasurement;
  }
  
  /**
   * Default Ctor for testing.
   * 
   * Creates an Ingredient with the values:
   * 
   * Name: beef
   * Details: ground
   * IngredientAmount: 1.0
   * Unit of Measurement: pound
   */
  public Ingredient() 
  {
    this.name = "beef";
    this.details = "ground";
    this.ingredientAmount = 1.0;
    this.unitOfMeasurement = "pounds";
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
  
  /**
   * Get the amount of the ingredient.
   * 
   * Example: The 25 in 25 grams
   * 
   * @return The amount of the ingredient
   */
  public Double getIngredientAmount()
  {
    return ingredientAmount;
  }

  /**
   * Getter for the Unit of Measurement used in Ingredient amount.
   * 
   * Example: The grams in 25 grams
   * 
   * @return The unit of measurement used in the ingredient.
   */
  public String getUnitOfMeasurement()
  {
    return unitOfMeasurement;
  }

  
}
