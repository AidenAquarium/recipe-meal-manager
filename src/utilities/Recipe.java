package utilities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * A representation of the utensils, ingredients, and steps used to prepare a particular dish.
 *
 * @author Sheldon Phillips and Aiden Aquino (Recipe in recipes)
 * @version Sprint 1
 */
public class Recipe implements Cuisine, Serializable

{
  /**
   * 
   */
  private static final long serialVersionUID = 1L;
  private String name;
  private int numServes;
  private List<Step> steps;
  private List<Ingredient> ingredients;
  private List<Utensil> utensils;
  private List<Recipe> recipes;
  private List<Substitution> substitutions;
  private String drinkPairing;

  private int totalTime;

  /**
   * Creates a Recipe with empty attributes that serves 0 people.
   */
  public Recipe()
  {
    this("", 0, new ArrayList<Step>(), new ArrayList<Ingredient>(), new ArrayList<Utensil>(), 
          new ArrayList<Recipe>());
  }

  /**
   * Recipe Ctor for list of Recipes.
   * 
   * @param name
   *          the name of the Recipe
   * @param numServes
   *          the number of people the Recipe serves
   * @param steps
   *          the List of Steps performed in the recipe
   * @param ingredients
   *          the List of Ingredients used in the recipe
   * @param utensils
   *          the List of Utensils used in the recipe
   * @param recipes
   *          the List of Utensils used in the recipe
   */
  public Recipe(final String name, final int numServes, final List<Step> steps,
      final List<Ingredient> ingredients, final List<Utensil> utensils, 
        final List<Recipe> recipes) 
  {
    this(name, numServes, steps, ingredients, utensils);
    this.recipes = recipes;
  }
  /**
   * Recipe Ctor for list of Recipes.
   * 
   * @param name
   *          the name of the Recipe
   * @param numServes
   *          the number of people the Recipe serves
   * @param steps
   *          the List of Steps performed in the recipe
   * @param ingredients
   *          the List of Ingredients used in the recipe
   * @param utensils
   *          the List of Utensils used in the recipe
   * @param recipes
   *          the List of Utensils used in the recipe
   * @param substitutions 
   *          this List of subs used in the recipe
   */
  public Recipe(final String name, final int numServes, final List<Step> steps,
      final List<Ingredient> ingredients, final List<Utensil> utensils, 
        final List<Recipe> recipes, final List<Substitution> substitutions)  
  {
    this(name, numServes, steps, ingredients, utensils);
    this.recipes = recipes;
    this.substitutions = substitutions;
  }
  /**
   * Creates a Recipe with specified values.
   * 
   * @param name
   *          the name of the Recipe
   * @param numServes
   *          the number of people the Recipe serves
   * @param steps
   *          the List of Steps performed in the recipe
   * @param ingredients
   *          the List of Ingredients used in the recipe
   * @param utensils
   *          the List of Utensils used in the recipe
   */
  public Recipe(final String name, final int numServes, final List<Step> steps,
      final List<Ingredient> ingredients, final List<Utensil> utensils)
  {
    recipes = new ArrayList<Recipe>();
    setDrinkPairing("");

    this.name = name;
    this.numServes = numServes;
    this.steps = steps;
    this.ingredients = ingredients;
    this.utensils = utensils;
    for (int i = 0; i < steps.size(); i++)
    {
      if (steps.get(i).getTiming() != -1)
      {
        totalTime += steps.get(i).getTiming();
      }
    }
  }

  /**
   * @return the name of this Recipe.
   */
  public String getName()
  {
    return name;
  }

  /**
   * Sets the name for this Recipe.
   * 
   * @param name
   *          the new name for the Recipe.
   */
  public void setName(final String name)
  {
    this.name = name;
  }

  /**
   * @return the number of people served by this Recipe.
   */
  public int getNumServes()
  {
    return numServes;
  }
  
  /**
   * @return the number of people served by this Recipe.
   */
  public int getTotalTiming()
  {
    return totalTime;
  }

  /**
   * Sets the number of people served by this Recipe.
   * 
   * @param numServes
   *          the new number of people served by this Recipe.
   */
  public void setNumServes(final int numServes)
  {
    this.numServes = numServes;
  }
  
  

  /**
   * @return the list of Step objects performed in this Recipe, sorted by their position values.
   */
  public List<Step> getSteps()
  {
    // Insertion sort the steps list by their position and then return
    for (int i = 1; i < steps.size(); i++)
    {
      Step cur = steps.get(i);
      int j = i;
      for (; (j > 0) && (cur.compareTo(steps.get(j - 1)) < 0); j--)
      {
        steps.set(j, steps.get(j - 1));
      }
      steps.set(j, cur);
    }
    return steps;
  }

  /**
   * Adds a new Step to this Recipe.
   * 
   * @param step
   *          the new step to add
   */
  public void addStep(final Step step)
  {
    steps.add(step);
  }

  /**
   * Removes a Step from this Recipe.
   * 
   * @param step
   *          the step to be removed
   */
  public void removeStep(final Step step)
  {
    steps.remove(step);
  }

  /**
   * @return the list of Ingredient objects used in this Recipe.
   */
  public List<Ingredient> getIngredients()
  {
    ingredients.sort(null); // This should sort ingredients to be in alphabetical order
    return ingredients;
  }

  /**
   * Adds a new Ingredient to this Recipe.
   * 
   * @param ingredient
   *          the new Ingredient to add
   */
  public void addIngredient(final Ingredient ingredient)
  {
    ingredients.add(ingredient);
    substitutions.add(new Substitution(ingredient));
  }

  /**
   * Removes an Ingredient from this Recipe.
   * 
   * @param ingredient
   *          the Ingredient to be removed
   */
  public void removeIngredient(final Ingredient ingredient)
  {
    ingredients.remove(ingredient);
    substitutions.remove(ingredients.indexOf(ingredient));
  }

  /**
   * @return the List of Utensils used in this Recipe.
   */
  public List<Utensil> getUtensils()
  {
    return utensils;
  }

  /**
   * Adds a Utensil object to the list of Utensils used in this Recipe.
   * 
   * @param utensil
   *          the new Utensil to add
   */
  public void addUtensil(final Utensil utensil)
  {
    utensils.add(utensil);
  }

  /**
   * Removes a Utensil from this Recipe.
   * 
   * @param utensil
   *          the Utensil to be removed
   */
  public void removeUtensil(final Utensil utensil)
  {
    utensils.remove(utensil);
  }
  
  /**
   * Add a Recipe to this recipe.
   * 
   * @param recipe Recipe to be added
   */
  public void addRecipe(final Recipe recipe) 
  {
    recipes.add(recipe);
  }
  
  /**
   * Remove a recipe from this recipe.
   * 
   * @param recipe Recipe to be removed
   */
  public void removeRecipe(final Recipe recipe) 
  {
    recipes.remove(recipe);
  }
  
  /***
   * Returns the recipes in this recipe.
   * 
   * @return Recipes List
   */
  public List<Recipe> getRecipes() 
  {
    return recipes;
  }

  /**
   * @return the number of calories in all of the ingredients and Recipes in this Recipe combined.
   */
  public double getCalories()
  {
    // This method will need to be updated once the Embedded Recipes story is implemented
    double totalCalories = 0;
    for (Ingredient ingredient : ingredients)
    {
      totalCalories += CalorieCalculator.getCalories(ingredient.getName(),
          ingredient.getIngredientAmount(), ingredient.getUnitOfMeasurement());
    }
    
    // Add all the calories from the recipes within the recipes
    for (Recipe recipe : recipes) 
    {
      totalCalories += recipe.getCalories();
    }
    return totalCalories;
  }

  /**
   * compareTo method for Recipe Objects.
   * 
   * @return 0 if this and other are equal 1 this and other are NOT equal
   */
  public int compareTo(final Cuisine o)
  {
    if (!(o instanceof Recipe))
    {
      return -1;
    }

    Recipe recipeOther = (Recipe) o;
    if (name.equals(recipeOther.name) && numServes == recipeOther.numServes
        && steps.equals(recipeOther.steps) && ingredients.equals(recipeOther.ingredients)
        && utensils.equals(recipeOther.utensils) && recipes.equals(recipeOther.getRecipes()))
    {
      return 0;
    }
    return 1;
  }
  
  /**
   * Getter for drink pairing.
   * 
   * @return drink pairing string
   */
  public String getDrinkPairing()
  {
    return drinkPairing;
  }

  /**
   * Sets the drink pairing for this recipe.
   * 
   * @param drinkPairing pairing to set
   */
  public void setDrinkPairing(final String drinkPairing)
  {
    this.drinkPairing = drinkPairing;
  }

  /**
   * Gets the substitutions list.
   * 
   * @return substitutinos list
   */
  public List<Substitution> getSubstitutions()
  {
    return substitutions;
  }
}
