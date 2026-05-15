package zade6;

import java.io.Serializable;

public class GraphicalProcessingUnit extends Electronic implements SavesInDatabase, Serializable {
    private static final long serialVersionUID = 1L;
    private int coreCount; // cores used for parallel graphical processing
    private int baseClock; // in MHz
    private int boostClock; // in MHz
    private int memoryCapacity; // in GB
    private String memoryType; // e.g., GDDR6, HBM2
    private int busWidth; // in bits, e.g., 256-bit
    private int tdp; // Thermal Design Power in watts, aka the power consumption under load

    /*
     * Will be used to create validation rules for GPU specifications, ensuring that
     * any GPU added to the inventory through the employee interface adheres to
     * realistic and consistent specifications based on current market standards.
     */
    private static final String[] MEMORY_TYPE_OPTIONS = { "GDDR7", "GDDR6", "GDDR5", "HBM2" };
    private static final int MIN_CORE_COUNT = 256; // entry-level GPUs can have as low as 256 cores
    private static final int MAX_CORE_COUNT = 16384; // high-end GPUs can have up to 16384 cores (e.g., NVIDIA A100)
    private static final int MIN_MEMORY_CAPACITY = 2; // in GB, entry-level GPUs can have as low as 2GB
    private static final int MAX_MEMORY_CAPACITY = 48; // in GB, high-end

    /*
     * Constructor with validation for core count, memory capacity, memory type, bus
     * This constructor will be used when adding new GPU models to the inventory,
     * throught the employee interface, ensuring that all GPU entries are valid and
     * consistent with real-world specifications.
     * 
     */
    public GraphicalProcessingUnit(String model, double price, int currentStock, String description, int coreCount,
            int baseClock, int boostClock, int memoryCapacity, String memoryType, int busWidth, int tdp) {
        super("GPU", model, price, currentStock, description);
        if (coreCount >= MIN_CORE_COUNT && coreCount <= MAX_CORE_COUNT) {
            this.coreCount = coreCount;
        } else {
            throw new IllegalArgumentException(
                    "Invalid core count. Valid options are between " + MIN_CORE_COUNT + " and " + MAX_CORE_COUNT + ".");
        }
        if (memoryCapacity >= MIN_MEMORY_CAPACITY && memoryCapacity <= MAX_MEMORY_CAPACITY) {
            this.memoryCapacity = memoryCapacity;
        } else {
            throw new IllegalArgumentException(
                    "Invalid memory capacity. Valid options are between " + MIN_MEMORY_CAPACITY + "GB and "
                            + MAX_MEMORY_CAPACITY + "GB.");
        }
        if (isValidMemoryType(memoryType)) {
            this.memoryType = memoryType;
        } else {
            throw new IllegalArgumentException(
                    "Invalid memory type. Valid options are: " + String.join(", ", MEMORY_TYPE_OPTIONS));
        }
        if (isValidBusWidth(busWidth)) {
            this.busWidth = busWidth;
        } else {
            throw new IllegalArgumentException(
                    "Invalid bus width. Valid options are: 128, 192, 256, 384, or 512 bits.");
        }
        if (isValidTDP(tdp)) {
            this.tdp = tdp;
        } else {
            throw new IllegalArgumentException(
                    "Invalid TDP. Valid options are between 15W and 350W.");
        }
        this.baseClock = baseClock;
        this.boostClock = boostClock;
    }

    public GraphicalProcessingUnit() {
        super();
        super.category = "GPU";
        // default constructor
    }

    // Validation method
    private boolean isValidMemoryType(String memoryType) {
        for (String option : MEMORY_TYPE_OPTIONS) {
            if (option.equalsIgnoreCase(memoryType)) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidCoreCount(int coreCount) {
        return coreCount >= MIN_CORE_COUNT && coreCount <= MAX_CORE_COUNT;
    }

    private boolean isValidMemoryCapacity(int memoryCapacity) {
        return memoryCapacity >= MIN_MEMORY_CAPACITY && memoryCapacity <= MAX_MEMORY_CAPACITY;
    }

    private boolean isValidBusWidth(int busWidth) {
        // bus widths are 128-bit, 192-bit, 256-bit, 384-bit, and 512-bit
        return busWidth == 128 || busWidth == 192 || busWidth == 256 || busWidth == 384 || busWidth == 512;
    }

    private boolean isValidTDP(int tdp) {
        // TDP can range from 15W for low-power mobile GPUs to 350W+ for high-end
        // desktop GPUs
        return tdp >= 15 && tdp <= 350;
    }

    // getters and setters for all fields

    public int getCoreCount() {
        return coreCount;
    }

    public void setCoreCount(int coreCount) {
        this.coreCount = coreCount;
    }

    public int getBaseClock() {
        return baseClock;
    }

    public void setBaseClock(int baseClock) {
        this.baseClock = baseClock;
    }

    public int getBoostClock() {
        return boostClock;
    }

    public void setBoostClock(int boostClock) {
        this.boostClock = boostClock;
    }

    public int getMemoryCapacity() {
        return memoryCapacity;
    }

    public void setMemoryCapacity(int memoryCapacity) {
        this.memoryCapacity = memoryCapacity;
    }

    public String getMemoryType() {
        return memoryType;
    }

    public void setMemoryType(String memoryType) {
        this.memoryType = memoryType;
    }

    public int getBusWidth() {
        return busWidth;
    }

    public void setBusWidth(int busWidth) {
        this.busWidth = busWidth;
    }

    public int getTdp() {
        return tdp;
    }

    public void setTdp(int tdp) {
        this.tdp = tdp;
    }

    @Override
    public boolean saveToDatabase() {
        return FileManager.saveGPUToFile(this);
    }

    @Override
    public boolean updateInDatabase() {
        return FileManager.updateGPUInFile(this);
    }

    @Override
    public boolean deleteFromDatabase() {
        return FileManager.deleteGPUFromFile(this.model);
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        String lowerSearchTerm = searchTerm.toLowerCase();
        return this.model.toLowerCase().contains(lowerSearchTerm) ||
               this.description.toLowerCase().contains(lowerSearchTerm) ||
               this.memoryType.toLowerCase().contains(lowerSearchTerm) ||
               String.valueOf(this.memoryCapacity).contains(lowerSearchTerm) ||
               String.valueOf(this.tdp).contains(lowerSearchTerm) ||
               String.valueOf(this.coreCount).contains(lowerSearchTerm) ||
               "gpu".contains(lowerSearchTerm) ||
               "graphics".contains(lowerSearchTerm);
    }

}
