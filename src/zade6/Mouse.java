package zade6;

import java.awt.Color;

public class Mouse extends Electronic{
    public static final String category = "Mouse";  // for search functionality and database categorization
    private int dpi; // dots per inch, a common specification for mice
    private double weight; // in grams, for ergonomic considerations
    private String[] availableColors; // for display purposes
    public Mouse(String model, double price, int currentStock, String description, int dpi, double weight, String[] availableColors) {
        super(category, model, price, currentStock, description);
        this.dpi = dpi;
        this.weight = weight;
        this.availableColors = availableColors.clone(); // to prevent external modification of the array
    }

    public int getDpi() {
        return dpi;
    }

    public double getWeight() {
        return weight;
    }

    public String[] getAvailableColors() {
        return availableColors.clone(); // return a copy to prevent external modification
    }
    
    
    // Optional for now , will use database for this functionality
    // Method to check if the mouse matches a search term based on model, description, or category
    // for search functionality of the application
    // public boolean matchesSearch(String searchTerm) {
    //     String lowerCaseSearchTerm = searchTerm.toLowerCase();
    //     return model.toLowerCase().contains(lowerCaseSearchTerm) ||
    //            description.toLowerCase().contains(lowerCaseSearchTerm) ||
    //            category.toLowerCase().contains(lowerCaseSearchTerm);
    // }

    @Override
    public String toString() {
        return super.toString() + "\nDPI: " + dpi + "\nWeight: " + weight + "g" + "\nColors: " + String.join(", ", availableColors);
    }


}
