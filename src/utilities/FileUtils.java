package utilities;

import java.io.*;

/**
 * An assortment of static methods used for reading from and writing to files.
 */
public class FileUtils {

    /**
     * Determines the file type based on the path's extension (.mel or .rcp) 
     * and calls the appropriate save method.
     *
     * @param path the path where the file will be saved
     * @throws IOException if an I/O error occurs
     */
    public static void save(String path, Cuisine cuisine) throws IOException {
        if (path.endsWith(".mel") && cuisine instanceof Meal) {
            saveMeal((Meal) cuisine);
        } else if (path.endsWith(".rcp") && cuisine instanceof Recipe) {
            saveRecipe((Recipe) cuisine);
        } else {
            throw new IllegalArgumentException("Path must end with .mel for Meal or .rcp for Recipe.");
        }
    }

    private static void saveMeal(Meal meal) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(meal.getName() + ".mel"))) {
            out.writeObject(meal);
        }
    }

    private static void saveRecipe(Recipe recipe) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(recipe.getName() + ".rcp"))) {
            out.writeObject(recipe);
        }
    }

    public static Cuisine read(String path) throws IOException, ClassNotFoundException {
        if (path.endsWith(".mel")) {
            return readMeal(path);
        } else if (path.endsWith(".rcp")) {
            return readRecipe(path);
        } else {
            throw new IllegalArgumentException("Path must end with .mel for Meal or .rcp for Recipe.");
        }
    }

    private static Recipe readRecipe(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Recipe) in.readObject();
        }
    }

    private static Meal readMeal(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Meal) in.readObject();
        }
    }
}
