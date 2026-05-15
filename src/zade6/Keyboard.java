package zade6;

import java.io.Serializable;

public class Keyboard extends Electronic implements SavesInDatabase, Serializable {
    private static final long serialVersionUID = 1L;

    /*
     * The switch types and size options will be limited to a predefined set of
     * values using Jdropdown menus in the user interface, only
     * allowing users to select from the predefined options when adding or editing a
     * keyboard in the inventory.
     * 
     * Hence this class will not include validation logic for the switch type and
     * size fields, as the user interface will ensure that only valid options are
     * selected.
     * 
     * Enums are also an consideration for future.
     */

    private String switchType; // e.g., mechanical, membrane
    private boolean isBacklit; // for display purposes
    private String size; // e.g., full-size, tenkeyless, compact
    // constants
    private static final String[] SIZE_OPTIONS = { "full-size", "tenkeyless", "compact" };
    private static final String[] SWITCH_TYPE_OPTIONS = { "mechanical", "membrane","optical" };

    public Keyboard(String model, double price, int currentStock, String description, String switchType,
            boolean isBacklit, String size) {
        super("Keyboard", model, price, currentStock, description);
        if (!isValidSwitchType(switchType)) {
            throw new IllegalArgumentException(
                    "Invalid switch type. Valid options are: " + String.join(", ", SWITCH_TYPE_OPTIONS));
        }
        if (!isValidSize(size)) {
            throw new IllegalArgumentException(
                    "Invalid keyboard size. Valid options are: " + String.join(", ", SIZE_OPTIONS));
        }
        this.switchType = switchType;
        this.isBacklit = isBacklit;
        this.size = size;
    }

    public Keyboard() {
        super();
        super.category = "Keyboard";
        // default constructor
    }

    public static boolean isValidSize(String size) {
        for (String option : SIZE_OPTIONS) {
            if (option.equalsIgnoreCase(size)) {
                return true;
            }
        }
        return false;
    }

    public String getSwitchType() {
        return switchType;
    }

    public void setSwitchType(String switchType) {
        if (!isValidSwitchType(switchType)) {
            throw new IllegalArgumentException(
                    "Invalid switch type. Valid options are: " + String.join(", ", SWITCH_TYPE_OPTIONS));
        }
        this.switchType = switchType;
    }

    public boolean isIsBacklit() {
        return isBacklit;
    }

    public void setIsBacklit(boolean isBacklit) {
        this.isBacklit = isBacklit;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if (!isValidSize(size)) {
            throw new IllegalArgumentException(
                    "Invalid keyboard size. Valid options are: " + String.join(", ", SIZE_OPTIONS));
        }
        this.size = size;
    }

    // Private validation method
    private boolean isValidSwitchType(String switchType) {
        for (String option : SWITCH_TYPE_OPTIONS) {
            if (option.equalsIgnoreCase(switchType)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean saveToDatabase() {
        return FileManager.saveKeyboardToFile(this);
    }

    @Override
    public boolean updateInDatabase() {
        return FileManager.updateKeyboardInFile(this);
    }

    @Override
    public boolean deleteFromDatabase() {
        return FileManager.deleteKeyboardFromFile(this.model);
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        String lowerSearchTerm = searchTerm.toLowerCase();
        return this.model.toLowerCase().contains(lowerSearchTerm) ||
               this.description.toLowerCase().contains(lowerSearchTerm) ||
               this.switchType.toLowerCase().contains(lowerSearchTerm) ||
               this.size.toLowerCase().contains(lowerSearchTerm) ||
               "keyboard".contains(lowerSearchTerm);
    }

}
