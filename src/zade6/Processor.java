package zade6;

public class Processor extends Electronic implements SavesInDatabase {
    private String socketType; // e.g., LGA1200, AM4
    private int l1CacheSize; // in MB
    private int l2CacheSize; // in MB
    private int integratedGraphicsUnits; // number of integrated graphics units in MB
    private int coreCount;
    private double baseClock; // in GHz,
    private static final String[] SOCKET_TYPE_OPTIONS = { "LGA1200", "AM4", "LGA1700", "AM5" };

    public Processor(String model, double price, int currentStock, String description, String socketType,
            int l1CacheSize, int l2CacheSize, int integratedGraphicsUnits,
            int coreCount, double baseClock) {
        super("Processor", model, price, currentStock, description);
        this.l1CacheSize = l1CacheSize;
        this.l2CacheSize = l2CacheSize;
        this.integratedGraphicsUnits = integratedGraphicsUnits;
        if (isValidSocketType(socketType)) {
            this.socketType = socketType;
        } else {
            throw new IllegalArgumentException(
                    "Invalid socket type. Valid options are: " + String.join(", ", SOCKET_TYPE_OPTIONS));
        }
        this.coreCount = coreCount;
        this.baseClock = baseClock;
    }

    public Processor() {
        super();
        super.category = "Processor";
        // default constructor
    }


    public static boolean isValidSocketType(String socketType) {
        for (String option : SOCKET_TYPE_OPTIONS) {
            if (option.equalsIgnoreCase(socketType)) {
                return true;
            }
        }
        return false;
    }

    public String getSocketType() {
        return socketType;
    }

    public void setSocketType(String socketType) {
        if (isValidSocketType(socketType)) {
            this.socketType = socketType;
        } else {
            throw new IllegalArgumentException(
                    "Invalid socket type. Valid options are: " + String.join(", ", SOCKET_TYPE_OPTIONS));
        }
    }

    public int getCoreCount() {
        return coreCount;
    }

    public void setCoreCount(int coreCount) {
        this.coreCount = coreCount;
    }

    public double getBaseClock() {
        return baseClock;
    }

    public void setBaseClock(double baseClock) {
        this.baseClock = baseClock;
    }

    @Override
    public boolean saveToDatabase() {
        // Placeholder for database save logic
        // This would involve inserting a new record into the database with the
        // processor's details
        return true; // Simulate successful save
    }

    @Override
    public boolean updateInDatabase() {
        // Placeholder for database update logic
        // This would involve updating an existing record in the database with the
        // processor's details
        return true; // Simulate successful update
    }

    @Override
    public boolean deleteFromDatabase() {
        // Placeholder for database delete logic
        // This would involve deleting a record from the database
        return true; // Simulate successful delete
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        // Check if the search term matches the model, description, or category
        // (case-insensitive)
        // Use database-backed search logic
        return false; // Simulate search result (to be implemented with database)
    }

    @Override
    public String toString() {
        return super.toString() + "\nSocket Type: " + socketType + "\nCore Count: " + coreCount
                + "\nBase Clock: " + baseClock + " GHz" + "\nL1 Cache Size: " + l1CacheSize + " MB" + "\nL2 Cache Size: " + l2CacheSize + " MB" + "\nIntegrated Graphics Units: " + integratedGraphicsUnits + " MB";
    }
}
