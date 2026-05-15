package zade6;

public interface SavesInDatabase {
    boolean saveToDatabase();
    boolean updateInDatabase();
    boolean deleteFromDatabase();
    boolean matchesSearch(String searchTerm);
}
