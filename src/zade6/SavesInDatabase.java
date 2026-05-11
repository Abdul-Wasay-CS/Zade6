package zade6;

public interface SavesInDatabase {
    abstract boolean saveToDatabase(); // method for new products to save themselves to the database
    abstract boolean updateInDatabase(); // method for updating existing products in the database
    abstract boolean deleteFromDatabase(); // method for deleting products from the database
    abstract boolean matchesSearch(String searchTerm); // method for checking if a product matches a search term
}
