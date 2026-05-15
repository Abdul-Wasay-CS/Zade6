package zade6;

public abstract class Electronic {

    public final static String brand = "Zade6";
    protected String category; // for database categorization and search functionality
    protected String model;
    protected double price;
    protected int currentStock;
    protected String description;
    public boolean isAvailable;

    public Electronic(String category, String model, double price, int currentStock, String description) {
        this.category = category;
        this.model = model;
        this.price = price;
        this.currentStock = currentStock;
        this.description = description;
        this.isAvailable = currentStock > 0;
    }

    public Electronic() {
        // default constructor
    }

    // getters and setters for all fields

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(int currentStock) {
        this.currentStock = currentStock;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public void updateStock(int quantity) {
        if (quantity < 0 && Math.abs(quantity) > currentStock) {
            throw new IllegalArgumentException("Cannot reduce stock below zero.");
        }
        currentStock += quantity;
        isAvailable = currentStock > 0;
    }

    public boolean purchase(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Purchase quantity must be positive.");
        }

        if (quantity > currentStock) {
            throw new IllegalArgumentException("Cannot purchase more units than are in stock.");
        }

        updateStock(-quantity);
        return updateInDatabase();
    }
    
    public void updatePrice(double newPrice) {
        if (newPrice < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = newPrice;
    }

    public abstract boolean updateInDatabase();

    
}   
