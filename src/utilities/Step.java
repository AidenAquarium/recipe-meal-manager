package utilities;

import java.util.ArrayList;
import java.util.List;

public class Step {
	private List<Ingredient> ingredients;
	private List<Utensil> utensils;
	private String action;
	private String details;
	private int position;

	public Step() {
		this(new ArrayList<Ingredient>(), new ArrayList<Utensil>(), "", "", 0);
	}

	public Step(final List<Ingredient> ingredients, final List<Utensil> utensils, final String action,
			final String details, final int position) {
		this.ingredients = ingredients;
		this.utensils = utensils;
		this.action = action;
		this.details = details;
		this.position = position;
	}

	public List<Ingredient> getIngredients() {
		return ingredients;
	}

	public List<Utensil> getUtensils() {
		return utensils;
	}

	public String getAction() {
		return action;
	}

	public String getDetails() {
		return details;
	}

	public int getPosition() {
		return position;
	}

	public void setPostion(final int newPosition) {
		this.position = newPosition;
	}

	// others position - position
	// meaning if other needs to be done first the result is positive and then vice
	// versa
	// that also means if this comes back as 0 we have a problem
	public int compareTo(final Step other) {
		return ((Step) other).position - position;
	}

}
