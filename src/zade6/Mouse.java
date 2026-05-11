package zade6;

import java.awt.Color;

public class Mouse extends Electronic implements SavesInDatabase {
    public static final String category = "Mouse"; // for search functionality and database categorization
    private int dpi; // dots per inch, a common specification for mice
    private double weight; // in grams, for ergonomic considerations
    private String[] availableColors; // for display purposes

    public Mouse(String model, double price, int currentStock, String description, int dpi, double weight,
            String[] availableColors) {
        super(category, model, price, currentStock, description);
        if (!isValidDpi(dpi)) {
            throw new IllegalArgumentException(
                    "Invalid DPI. DPI must be between 100 and 25000.");
        }
        if (!isValidWeight(weight)) {
            throw new IllegalArgumentException(
                    "Invalid weight. Weight must be greater than 0 and less than 300 grams.");
        }
        if (!isValidColors(availableColors)) {
            throw new IllegalArgumentException(
                    "Invalid colors. At least one color must be provided.");
        }
        this.dpi = dpi;
        this.weight = weight;
        this.availableColors = availableColors.clone(); // to prevent external modification of the array
    }

    public int getDpi() {
        return dpi;
    }

    public void setDpi(int dpi) {
        if (!isValidDpi(dpi)) {
            throw new IllegalArgumentException(
                    "Invalid DPI. DPI must be between 100 and 25000.");
        }
        this.dpi = dpi;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (!isValidWeight(weight)) {
            throw new IllegalArgumentException(
                    "Invalid weight. Weight must be greater than 0 and less than 300 grams.");
        }
        this.weight = weight;
    }

    public String[] getAvailableColors() {
        return availableColors.clone(); // return a copy to prevent external modification
    }

    public void setAvailableColors(String[] availableColors) {
        if (!isValidColors(availableColors)) {
            throw new IllegalArgumentException(
                    "Invalid colors. At least one color must be provided.");
        }
        this.availableColors = availableColors.clone();
    }

    // Private validation methods
    private boolean isValidDpi(int dpi) {
        return dpi >= 100 && dpi <= 25000;
    }

    private boolean isValidWeight(double weight) {
        return weight > 0 && weight < 300;
    }

    private boolean isValidColors(String[] colors) {
        return colors != null && colors.length > 0;
    }

    // Optional for now , will use database for this functionality
    // Method to check if the mouse matches a search term based on model,
    // description, or category
    // for search functionality of the application
    // public boolean matchesSearch(String searchTerm) {
    // String lowerCaseSearchTerm = searchTerm.toLowerCase();
    // return model.toLowerCase().contains(lowerCaseSearchTerm) ||
    // description.toLowerCase().contains(lowerCaseSearchTerm) ||
    // category.toLowerCase().contains(lowerCaseSearchTerm);
    // }

    @Override
    public String toString() {
        return super.toString() + "\nDPI: " + dpi + "\nWeight: " + weight + "g" + "\nColors: "
                + String.join(", ", availableColors);
    }

    @Override
    public boolean saveToDatabase() {
        // Placeholder for future database save logic.
        return false;
    }

    @Override
    public boolean updateInDatabase() {
        // Placeholder for future database update logic.
        return false;
    }

    @Override
    public boolean deleteFromDatabase() {
        // Placeholder for future database delete logic.
        return false;
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        // Placeholder for future database-backed search logic.
        return false;
    }
}

