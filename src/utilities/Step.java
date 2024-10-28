package utilities;

public class Step {
	private Ingredient ingredient;
	private Utensil utensil;
	private String action;
	private String details;
	private int position;

	public Step() {
	  this.ingredient = new Ingredient();
	  this.utensil = new Utensil("NaU");
	  this.action = "No Action";
	  this.details = "No Details";
	  this.position = 0;
	}
	
	
	public Step(final Ingredient ingredient, final 
				Utensil utensil, final String action, final String details, final int position) {
		this.ingredient = ingredient;
		this.utensil = utensil;
		this.action = action;
		this.details = details;
		this.position = position;
	}

	public Ingredient getIngredients() {
		return ingredient;
	}

	public Utensil getUtensils() {
		return utensil;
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
		return position - ((Step) other).position;
	}
	
	
	public String toString() {
		return action + " " + ingredient.toString()
					+ " " + utensil.toString() + " " + details;
	}
	
	

}
