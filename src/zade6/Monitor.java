package zade6;

import java.io.Serializable;

public class Monitor extends Electronic implements SavesInDatabase, Serializable {
    private static final long serialVersionUID = 1L;

    /*
     * The UI will ensure correct values are selected for resolution, refresh rate,
     * and panel type using dropdown menus and input validation, so this class does
     * not include validation logic for these fields.
     */
    private String resolution; // e.g., 1920x1080, 2560x1440
    private int refreshRate; // in Hz, for display purposes
    private String panelType; // e.g., IPS, TN, VA

    // constants
    private static final String[] PANEL_TYPE_OPTIONS = { "IPS", "TN", "VA" };
    private static final String[] RESOLUTION_OPTIONS = { "720x480", "1280x720", "1920x1080", "2560x1440", "3840x2160" };
    private static final int[] REFRESH_RATE_OPTIONS = { 60, 75, 90, 120, 144, 240 };

    public Monitor(String model, double price, int currentStock, String description, String resolution,
            int refreshRate, String panelType) {
        super("Monitor", model, price, currentStock, description);
        if (!isValidResolution(resolution)) {
            throw new IllegalArgumentException(
                    "Invalid resolution. Valid options are: " + String.join(", ", RESOLUTION_OPTIONS));
        }
        if (!isValidRefreshRate(refreshRate)) {
            throw new IllegalArgumentException(
                    "Invalid refresh rate. Valid options are: " + java.util.Arrays.toString(REFRESH_RATE_OPTIONS));
        }
        if (!isValidPanelType(panelType)) {
            throw new IllegalArgumentException(
                    "Invalid panel type. Valid options are: " + String.join(", ", PANEL_TYPE_OPTIONS));
        }
        this.resolution = resolution;
        this.refreshRate = refreshRate;
        this.panelType = panelType;
    }

    public Monitor() {
        super();
        super.category = "Monitor";
        // default constructor
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        if (!isValidResolution(resolution)) {
            throw new IllegalArgumentException(
                    "Invalid resolution. Valid options are: " + String.join(", ", RESOLUTION_OPTIONS));
        }
        this.resolution = resolution;
    }

    public int getRefreshRate() {
        return refreshRate;
    }

    public void setRefreshRate(int refreshRate) {
        if (!isValidRefreshRate(refreshRate)) {
            throw new IllegalArgumentException(
                    "Invalid refresh rate. Valid options are: " + java.util.Arrays.toString(REFRESH_RATE_OPTIONS));
        }
        this.refreshRate = refreshRate;
    }

    public String getPanelType() {
        return panelType;
    }

    public void setPanelType(String panelType) {
        if (!isValidPanelType(panelType)) {
            throw new IllegalArgumentException(
                    "Invalid panel type. Valid options are: " + String.join(", ", PANEL_TYPE_OPTIONS));
        }
        this.panelType = panelType;
    }

    // Private validation methods
    private boolean isValidResolution(String resolution) {
        for (String option : RESOLUTION_OPTIONS) {
            if (option.equalsIgnoreCase(resolution)) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidRefreshRate(int refreshRate) {
        for (int rate : REFRESH_RATE_OPTIONS) {
            if (rate == refreshRate) {
                return true;
            }
        }
        return false;
    }

    private boolean isValidPanelType(String panelType) {
        for (String option : PANEL_TYPE_OPTIONS) {
            if (option.equalsIgnoreCase(panelType)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean saveToDatabase() {
        return FileManager.saveMonitorToFile(this);
    }

    @Override
    public boolean updateInDatabase() {
        return FileManager.updateMonitorInFile(this);
    }

    @Override
    public boolean deleteFromDatabase() {
        return FileManager.deleteMonitorFromFile(this.model);
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        String lowerSearchTerm = searchTerm.toLowerCase();
        return this.model.toLowerCase().contains(lowerSearchTerm) ||
               this.description.toLowerCase().contains(lowerSearchTerm) ||
               this.resolution.toLowerCase().contains(lowerSearchTerm) ||
               String.valueOf(this.refreshRate).contains(lowerSearchTerm) ||
               this.panelType.toLowerCase().contains(lowerSearchTerm) ||
               "monitor".contains(lowerSearchTerm);
    }

    @Override
    public String toString() {
        return String.format(
                "Category: %s\nModel: %s\nPrice: $%.2f\nStock: %d\nDescription: %s\nResolution: %s\nRefresh Rate: %d Hz\nPanel Type: %s",
                category, model, price, currentStock, description, resolution, refreshRate, panelType);
    }

    
}
