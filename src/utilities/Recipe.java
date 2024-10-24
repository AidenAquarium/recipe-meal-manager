package utilities;

import java.util.ArrayList;
import java.util.List;

/**
 * A representation of the utensils, ingredients, and steps used to prepare a particular dish.
 */
public class Recipe {
	private String name;
	private int numServes;
	private List<Step> steps;
	private List<Ingredient> ingredients;
	private List<Utensil> utensils;
	
	public Recipe()
	{
		this("", 0, new ArrayList<Step>(), new ArrayList<Ingredient>(), new ArrayList<Utensil>());
	}
	
	public Recipe(String name, int numServes, List<Step> steps,
			List<Ingredient> ingredients, List<Utensil> utensils)
	{
		this.name = name;
		this.numServes = numServes;
		this.steps = steps;
		this.ingredients = ingredients;
		this.utensils = utensils;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	public int getNumServes()
	{
		return numServes;
	}
	
	public void setNumServes(int numServes)
	{
		this.numServes = numServes;
	}
	
	//TODO decide how to sort the steps and how adding/removing them
	// will work while keeping them in chronological order
	
	public List<Ingredient> getIngredients()
	{
		ingredients.sort(null); // This should sort ingredients to be in alphabetical order
		return ingredients;
	}
	
	public void addIngredient(Ingredient ingredient)
	{
		ingredients.add(ingredient);
	}
	
	public List<Utensil> getUtensils()
	{
		return utensils;
	}
	
	public void addUtensil(Utensil utensil)
	{
		utensils.add(utensil);
	}
	
	
	
	
}
