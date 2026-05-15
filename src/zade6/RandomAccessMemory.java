package zade6;

import java.io.Serializable;

public class RandomAccessMemory extends Electronic implements SavesInDatabase, Serializable {
    private static final long serialVersionUID = 1L;
    private String generation; // e.g., DDR5, DDR4
    private int capacity; // in GB
    private int speed; // in MHz
    private int casLatency; // CL rating
    private String formFactor; // e.g., DIMM, SO-DIMM

    // constants for validation
    // Older generations included since they are rissing again due to the shortage
    private static final String[] GENERATION_OPTIONS = { "DDR5", "DDR4", "DDR3" , "DDR2", "DDR" };  
    private static final String[] FORM_FACTOR_OPTIONS = { "DIMM", "SO-DIMM" };  // FOr pcs and laptops respectively
    private static final int MIN_CAPACITY = 1; // in GB
    private static final int MAX_CAPACITY = 128; // in GB, for consumer RAM

    public RandomAccessMemory(String model,double price,int currentStock, String description, String generation, int capacity, int speed, int casLatency, String formFactor) {
        super("RAM",model, price, currentStock, description);
        if(isValidGeneration(generation)) {
            this.generation = generation;
        } else {
            throw new IllegalArgumentException(
                    "Invalid RAM generation. Valid options are: " + String.join(", ", GENERATION_OPTIONS));
        }
        if(capacity > MIN_CAPACITY && capacity <= MAX_CAPACITY) {
            this.capacity = capacity;
        } else {
            throw new IllegalArgumentException(
                    "Invalid RAM capacity. Valid options are between " + MIN_CAPACITY + "GB and " + MAX_CAPACITY + "GB.");
        }
        if(isValidFormFactor(formFactor)) {
            this.formFactor = formFactor;
        } else {
            throw new IllegalArgumentException(
                    "Invalid form factor. Valid options are: " + String.join(", ", FORM_FACTOR_OPTIONS));
        }
        this.speed = speed;
        this.casLatency = casLatency;
        this.formFactor = formFactor;
    }

    public RandomAccessMemory() {
        super();
        super.category = "RAM";
        // default constructor
    }
    // Validation methods
    private boolean isValidGeneration(String generation) {
        for (String option : GENERATION_OPTIONS) {
            if (option.equalsIgnoreCase(generation)) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidFormFactor(String formFactor) {
        for (String option : FORM_FACTOR_OPTIONS) {
            if (option.equalsIgnoreCase(formFactor)) {
                return true;
            }
        }
        return false;
    }

    public String getGeneration() {
        return generation;
    }

    public void setGeneration(String generation) {
        this.generation = generation;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getCasLatency() {
        return casLatency;
    }

    public void setCasLatency(int casLatency) {
        this.casLatency = casLatency;
    }

    public String getFormFactor() {
        return formFactor;
    }

    public void setFormFactor(String formFactor) {
        this.formFactor = formFactor;
    }

    // Datbase interaction methods (placeholders)
    
    @Override
    public boolean saveToDatabase() {
        return FileManager.saveRAMToFile(this);
    }

    @Override
    public boolean updateInDatabase() {
        return FileManager.updateRAMInFile(this);
    }

    @Override
    public boolean deleteFromDatabase() {
        return FileManager.deleteRAMFromFile(this.model);
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        String lowerSearchTerm = searchTerm.toLowerCase();
        return this.model.toLowerCase().contains(lowerSearchTerm) ||
               this.description.toLowerCase().contains(lowerSearchTerm) ||
               this.generation.toLowerCase().contains(lowerSearchTerm) ||
               String.valueOf(this.capacity).contains(lowerSearchTerm) ||
               String.valueOf(this.speed).contains(lowerSearchTerm) ||
               String.valueOf(this.casLatency).contains(lowerSearchTerm) ||
               this.formFactor.toLowerCase().contains(lowerSearchTerm) ||
               "ram".contains(lowerSearchTerm) ||
               "memory".contains(lowerSearchTerm);
    }
    
}
