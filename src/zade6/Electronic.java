package zade6;

public abstract class Electronic {
    public final static String brand = "Zade6";
    protected String category;  // for database categorization and search functionality
    protected String model;
    protected double price;
    protected int currentStock;
    protected String description;
    protected boolean isAvailable;

    public Electronic(String category, String model, double price, int currentStock, String description) {
        this.category = category;
        this.model = model;
        this.price = price;
        this.currentStock = currentStock;
        this.description = description;
        this.isAvailable = currentStock > 0;
    }
}
