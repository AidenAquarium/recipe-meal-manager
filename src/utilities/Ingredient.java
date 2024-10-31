package utilities;

import java.io.Serializable;

/**
 * Ingredient Class.
 * 
 * @author Aiden Aquino and Griffin Mahoney
 * @version 10/24/2024
 */
public class Ingredient implements Comparable<Ingredient>, Serializable
{
  private static final long serialVersionUID = 1L;
  private String name;
  private String details;
  private Double ingredientAmount;
  private Unit unitOfMeasurement;

  /**
   * Constructor for ingredient objects.
   * 
   * @param name
   *          Name of the ingredient
   * @param details
   *          Details of the ingredient
   * @param ingredientAmount
   *          Amount of ingredient
   * @param unitOfMeasurement
   *          Unit used in the amount of ingredient
   * 
   * @throws IllegalArgumentException
   *           Throws if any argument is null or empty.
   */
  public Ingredient(final String name, final String details, final Double ingredientAmount,
      final Unit unitOfMeasurement) throws IllegalArgumentException
  {
    // If any of the arguments are empty or null, Throw an IllegalArguementException
    if (name == null || name.strip().length() == 0 || ingredientAmount == null
        || ingredientAmount == 0.0 || unitOfMeasurement == null)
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
   * Name: beef Details: ground IngredientAmount: 1.0 Unit of Measurement: Unit.POUND
   */
  public Ingredient()
  {
    this.name = "beef";
    this.details = "ground";
    this.ingredientAmount = 1.0;
    this.unitOfMeasurement = Unit.POUND;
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
  public Unit getUnitOfMeasurement()
  {
    return unitOfMeasurement;
  }

  /**
   * Returns the Ingredient Name.
   * 
   * @return String the ingredient string
   */
  public String toString()
  {
    String space = " ";
    String detailsString = "";
    if (!details.equals(""))
    {
      detailsString = "(" + details + ") ";
    }
    return ingredientAmount + space
        + unitOfMeasurement.toString().toLowerCase() + space + detailsString + name;
  }

  /**
   * Constructor for Ingredient objects.
   * 
   * @param o
   *          the other ingredient
   * 
   * @return the difference of the ingredients
   */
  @Override
  public int compareTo(final Ingredient o)
  {
    Ingredient ingredientOther = (Ingredient) o;
    return name.compareTo(ingredientOther.name);
  }
}
