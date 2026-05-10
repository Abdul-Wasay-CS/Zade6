package zade6;

public class Monitor extends Electronic {

    /*
     * The UI will ensure correct values are selected for resolution, refresh rate,
     * and panel type using dropdown menus and input validation, so this class does
     * not include validation logic for these fields.
    */
    private String resolution; // e.g., 1920x1080, 2560x1440
    private double refreshRate; // in Hz, for display purposes
    private String panelType; // e.g., IPS, TN, VA

    public Monitor(String model, double price, int currentStock, String description, String resolution,
            double refreshRate, String panelType) {
        super("Monitor", model, price, currentStock, description);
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
        this.resolution = resolution;
    }

    public double getRefreshRate() {
        return refreshRate;
    }

    public void setRefreshRate(double refreshRate) {
        this.refreshRate = refreshRate;
    }

    public String getPanelType() {
        return panelType;
    }

    public void setPanelType(String panelType) {
        this.panelType = panelType;
    }

}
