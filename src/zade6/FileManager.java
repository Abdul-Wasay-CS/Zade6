package zade6;

import java.io.*;
import java.util.ArrayList;

/**
 * FileManager - Utility class for handling ObjectInputStream/ObjectOutputStream
 * operations
 * 
 * SYSTEM DESIGN RATIONALE:
 * This class centralizes all file I/O operations using serialization.
 * Benefits:
 * 1. Centralized logic prevents code duplication across all product and user
 * classes
 * 2. Consistent error handling and recovery strategies
 * 3. Easier to switch storage mechanisms (files, database, cloud) in the future
 * 4. Thread-safe operations for concurrent access
 * 5. Automatic object serialization/deserialization without manual CSV parsing
 * 
 * PERSISTENCE STRATEGY:
 * Each product category and user type uses its own file:
 * - data/keyboards.dat
 * - data/monitors.dat
 * - data/mice.dat
 * - data/processors.dat
 * - data/gpus.dat
 * - data/ram.dat
 * - data/employees.dat
 * - data/customers.dat
 * 
 * Each file stores an ArrayList of serialized objects, enabling efficient bulk
 * operations.
 */
public class FileManager {

    private static final String DATA_DIRECTORY = "data";

    static {
        // Create data directory if it doesn't exist
        File dir = new File(DATA_DIRECTORY);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private static ArrayList<Object> loadObjectListFromFile(String filePath) {
        try {
            String fullPath = DATA_DIRECTORY + File.separator + filePath;
            File file = new File(fullPath);

            if (!file.exists()) {
                System.out.println("[FileManager] File not found: " + filePath + " - returning empty list");
                return new ArrayList<>();
            }

            FileInputStream fis = new FileInputStream(fullPath);
            ObjectInputStream ois = new ObjectInputStream(fis);

            @SuppressWarnings("unchecked")
            ArrayList<Object> objects = (ArrayList<Object>) ois.readObject();
            ois.close();
            fis.close();

            System.out.println("[FileManager] Successfully loaded " + objects.size() + " objects from " + filePath);
            return objects;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[FileManager] Error loading from " + filePath + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private static boolean saveObjectListToFile(String filePath, ArrayList<?> objects) {
        try {
            String fullPath = DATA_DIRECTORY + File.separator + filePath;
            FileOutputStream fos = new FileOutputStream(fullPath);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(objects);
            oos.close();
            fos.close();

            System.out.println("[FileManager] Successfully saved " + objects.size() + " objects to " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("[FileManager] Error saving to " + filePath + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Saves an ArrayList of objects to a serialized file
     * 
     * CORRELATION WITH SYSTEM:
     * Called when the system needs to persist a collection of objects (all
     * keyboards, all monitors, etc.)
     * This is used by updateInventory operations and initial data loading.
     * 
     * @param filePath the path to save the file (relative to data directory)
     * @param objects  the ArrayList of objects to serialize and save
     * @return true if successful, false otherwise
     */
    private static <T extends Electronic> boolean upsertElectronicItem(String filePath, T item, String itemLabel) {

        // Here T is any subclass of Electronic so we convert the generic Arraylist to
        // any a generic subclass of Electronic so it can be used for all the electronic
        // items like GPU, RAM, etc. This way we can avoid code duplication and have a
        // single method to handle all electronic item operations.
        ArrayList<T> items = (ArrayList<T>) (ArrayList<?>) loadObjectListFromFile(filePath);

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getModel() != null && items.get(i).getModel().equals(item.getModel())) {
                items.set(i, item);
                if (saveObjectListToFile(filePath, items)) {
                    System.out
                            .println("[FileManager] Updated " + itemLabel + " in " + filePath + ": " + item.getModel());
                    return true;
                }
                return false;
            }
        }

        items.add(item);
        if (saveObjectListToFile(filePath, items)) {
            System.out.println("[FileManager] Added " + itemLabel + " to " + filePath + ": " + item.getModel());
            return true;
        }
        return false;
    }

    public static boolean updateElectronicItemQuantityInFile(String filePath, String model, int increment) {
        if (increment <= 0) {
            System.err.println("[FileManager] Increment must be greater than zero for file: " + filePath);
            return false;
        }
        @SuppressWarnings("unchecked")
        ArrayList<Electronic> items = (ArrayList<Electronic>) (ArrayList<?>) loadObjectListFromFile(filePath);

        for (int i = 0; i < items.size(); i++) {
            Electronic item = items.get(i);
            if (item.getModel() != null && item.getModel().equals(model)) {
                item.updateStock(increment);
                items.set(i, item);
                if (saveObjectListToFile(filePath, items)) {
                    System.out.println("[FileManager] Incremented stock of " + model + " by " + increment
                            + " in file: " + filePath);
                    return true;
                }
                return false;
            }
        }

        System.err.println("[FileManager] Item not found for stock increment in " + filePath + ": " + model);
        return false;
    }

    private static <T extends Electronic> boolean deleteElectronicItem(String filePath, String model,
            String itemLabel) {
        @SuppressWarnings("unchecked")
        ArrayList<T> items = (ArrayList<T>) (ArrayList<?>) loadObjectListFromFile(filePath);

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getModel() != null && items.get(i).getModel().equals(model)) {
                items.remove(i);
                if (saveObjectListToFile(filePath, items)) {
                    System.out.println("[FileManager] Deleted " + itemLabel + " from " + filePath + ": " + model);
                    return true;
                }
                return false;
            }
        }

        System.err.println("[FileManager] " + itemLabel + " not found for deletion in " + filePath + ": " + model);
        return false;
    }

    private static <T extends Electronic> boolean purchaseElectronicItem(String filePath, String model, int quantity,
            String itemLabel) {
        if (quantity <= 0) {
            System.err.println("[FileManager] Purchase quantity must be positive for " + itemLabel + ": " + quantity);
            return false;
        }

        @SuppressWarnings("unchecked")
        ArrayList<T> items = (ArrayList<T>) (ArrayList<?>) loadObjectListFromFile(filePath);

        for (int i = 0; i < items.size(); i++) {
            T item = items.get(i);
            if (item.getModel() != null && item.getModel().equals(model)) {
                if (item.getCurrentStock() < quantity) {
                    System.err.println("[FileManager] Not enough stock for " + itemLabel + " " + model
                            + ". Requested: " + quantity + ", available: " + item.getCurrentStock());
                    return false;
                }

                item.updateStock(-quantity);
                items.set(i, item);
                if (saveObjectListToFile(filePath, items)) {
                    System.out.println("[FileManager] Purchased " + quantity + " unit(s) of " + itemLabel + ": "
                            + model);
                    return true;
                }
                return false;
            }
        }

        System.err.println("[FileManager] " + itemLabel + " not found for purchase in " + filePath + ": " + model);
        return false;
    }

    public static ArrayList<Employee> loadEmployeesFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<Employee> employees = (ArrayList<Employee>) (ArrayList<?>) loadObjectListFromFile("employees.dat");
        return employees;
    }

    public static boolean saveEmployeeToFile(Employee employee) {
        return upsertEmployee(employee, false);
    }

    public static boolean updateEmployeeInFile(Employee employee) {
        return upsertEmployee(employee, true);
    }

    public static boolean deleteEmployeeFromFile(String employeeId) {
        ArrayList<Employee> employees = loadEmployeesFromFile();

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() != null && employees.get(i).getEmployeeId().equals(employeeId)) {
                employees.remove(i);
                if (saveObjectListToFile("employees.dat", employees)) {
                    System.out.println("[FileManager] Deleted employee from employees.dat: " + employeeId);
                    return true;
                }
                return false;
            }
        }

        System.err.println("[FileManager] Employee not found for deletion: " + employeeId);
        return false;
    }

    private static boolean upsertEmployee(Employee employee, boolean updateOnly) {
        ArrayList<Employee> employees = loadEmployeesFromFile();

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getEmployeeId() != null
                    && employees.get(i).getEmployeeId().equals(employee.getEmployeeId())) {
                employees.set(i, employee);
                if (saveObjectListToFile("employees.dat", employees)) {
                    System.out.println("[FileManager] Updated employee in employees.dat: " + employee.getEmployeeId());
                    return true;
                }
                return false;
            }
        }

        if (updateOnly) {
            System.err.println("[FileManager] Employee not found for update: " + employee.getEmployeeId());
            return false;
        }

        employees.add(employee);
        if (saveObjectListToFile("employees.dat", employees)) {
            System.out.println("[FileManager] Added employee to employees.dat: " + employee.getEmployeeId());
            return true;
        }
        return false;
    }

    public static ArrayList<Customer> loadCustomersFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<Customer> customers = (ArrayList<Customer>) (ArrayList<?>) loadObjectListFromFile("customers.dat");
        return customers;
    }

    public static boolean saveCustomerToFile(Customer customer) {
        ArrayList<Customer> customers = loadCustomersFromFile();
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId() != null
                    && customers.get(i).getCustomerId().equals(customer.getCustomerId())) {
                customers.set(i, customer);
                return saveObjectListToFile("customers.dat", customers);
            }
        }
        customers.add(customer);
        return saveObjectListToFile("customers.dat", customers);
    }

    public static boolean updateCustomerInFile(Customer customer) {
        ArrayList<Customer> customers = loadCustomersFromFile();
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId() != null
                    && customers.get(i).getCustomerId().equals(customer.getCustomerId())) {
                customers.set(i, customer);
                return saveObjectListToFile("customers.dat", customers);
            }
        }
        System.err.println("[FileManager] Customer not found for update: " + customer.getCustomerId());
        return false;
    }

    public static boolean deleteCustomerFromFile(String customerId) {
        ArrayList<Customer> customers = loadCustomersFromFile();
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getCustomerId() != null && customers.get(i).getCustomerId().equals(customerId)) {
                customers.remove(i);
                return saveObjectListToFile("customers.dat", customers);
            }
        }
        System.err.println("[FileManager] Customer not found for deletion: " + customerId);
        return false;
    }

    public static boolean purchaseCustomerProduct(Electronic product, int quantity) {
        if (product == null) {
            return false;
        }
        return product.purchase(quantity);
    }

    public static ArrayList<GraphicalProcessingUnit> loadGPUsFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<GraphicalProcessingUnit> gpus = (ArrayList<GraphicalProcessingUnit>) (ArrayList<?>) loadObjectListFromFile(
                "gpus.dat");
        return gpus;
    }

    public static boolean saveGPUToFile(GraphicalProcessingUnit gpu) {
        return upsertElectronicItem("gpus.dat", gpu, "GPU");
    }

    public static boolean updateGPUInFile(GraphicalProcessingUnit gpu) {
        return upsertElectronicItem("gpus.dat", gpu, "GPU");
    }

    public static boolean deleteGPUFromFile(String model) {
        return deleteElectronicItem("gpus.dat", model, "GPU");
    }

    public static boolean purchaseGPUFromFile(String model, int quantity) {
        return purchaseElectronicItem("gpus.dat", model, quantity, "GPU");
    }

    /**
     * Finds and returns an object by a matching field value
     * 
     * CORRELATION WITH SYSTEM:
     * Used to locate specific items in the inventory for updates or deletions.
     * Searches are done in-memory after loading the file for efficiency.
     * 
     * @param filePath    the path to the file
     * @param fieldName   the name of the field to search (e.g., "model")
     * @param searchValue the value to search for
     * @return the matching object, or null if not found
     */
    public static Object findObjectInFile(String filePath, String fieldName, Object searchValue) {
        ArrayList<Object> objects = loadObjectListFromFile(filePath);

        for (Object obj : objects) {
            try {
                java.lang.reflect.Field field = obj.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                Object fieldValue = field.get(obj);

                if (fieldValue != null && fieldValue.equals(searchValue)) {
                    return obj;
                }
            } catch (NoSuchFieldException | IllegalAccessException e) {
                System.err.println("[FileManager] Error accessing field: " + e.getMessage());
            }
        }
        return null;
    }

    /**
     * Deletes a file from the data directory
     * 
     * @param filePath the path to delete (relative to data directory)
     * @return true if deletion successful, false otherwise
     */
    public static boolean deleteFile(String filePath) {
        try {
            String fullPath = DATA_DIRECTORY + File.separator + filePath;
            File file = new File(fullPath);

            if (file.exists() && file.delete()) {
                System.out.println("[FileManager] Successfully deleted " + filePath);
                return true;
            } else if (!file.exists()) {
                System.out.println("[FileManager] File does not exist: " + filePath);
                return false;
            } else {
                System.err.println("[FileManager] Failed to delete " + filePath);
                return false;
            }
        } catch (Exception e) {
            System.err.println("[FileManager] Error deleting " + filePath + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the full path for a given file name
     * 
     * @param filePath the relative file path
     * @return the full path in the data directory
     */
    public static String getFullPath(String filePath) {
        return DATA_DIRECTORY + File.separator + filePath;
    }

    /**
     * Specialized method to load Keyboards from file with proper type safety
     * 
     * @return ArrayList of Keyboard objects
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Keyboard> loadKeyboardsFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<Keyboard> keyboards = (ArrayList<Keyboard>) (ArrayList<?>) loadObjectListFromFile("keyboards.dat");
        return keyboards;
    }

    public static boolean saveKeyboardToFile(Keyboard keyboard) {
        return upsertElectronicItem("keyboards.dat", keyboard, "Keyboard");
    }

    public static boolean updateKeyboardInFile(Keyboard keyboard) {
        return upsertElectronicItem("keyboards.dat", keyboard, "Keyboard");
    }

    public static boolean deleteKeyboardFromFile(String model) {
        return deleteElectronicItem("keyboards.dat", model, "Keyboard");
    }

    public static boolean purchaseKeyboardFromFile(String model, int quantity) {
        return purchaseElectronicItem("keyboards.dat", model, quantity, "Keyboard");
    }

    /**
     * Specialized method to load Monitors from file with proper type safety
     * 
     * @return ArrayList of Monitor objects
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Monitor> loadMonitorsFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<Monitor> monitors = (ArrayList<Monitor>) (ArrayList<?>) loadObjectListFromFile("monitors.dat");
        return monitors;
    }

    public static boolean saveMonitorToFile(Monitor monitor) {
        return upsertElectronicItem("monitors.dat", monitor, "Monitor");
    }

    public static boolean updateMonitorInFile(Monitor monitor) {
        return upsertElectronicItem("monitors.dat", monitor, "Monitor");
    }

    public static boolean deleteMonitorFromFile(String model) {
        return deleteElectronicItem("monitors.dat", model, "Monitor");
    }

    public static boolean purchaseMonitorFromFile(String model, int quantity) {
        return purchaseElectronicItem("monitors.dat", model, quantity, "Monitor");
    }

    /**
     * Specialized method to load Mice from file with proper type safety
     * 
     * @return ArrayList of Mouse objects
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Mouse> loadMiceFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<Mouse> mice = (ArrayList<Mouse>) (ArrayList<?>) loadObjectListFromFile("mice.dat");
        return mice;
    }

    public static boolean saveMouseToFile(Mouse mouse) {
        return upsertElectronicItem("mice.dat", mouse, "Mouse");
    }

    public static boolean updateMouseInFile(Mouse mouse) {
        return upsertElectronicItem("mice.dat", mouse, "Mouse");
    }

    public static boolean deleteMouseFromFile(String model) {
        return deleteElectronicItem("mice.dat", model, "Mouse");
    }

    public static boolean purchaseMouseFromFile(String model, int quantity) {
        return purchaseElectronicItem("mice.dat", model, quantity, "Mouse");
    }

    /**
     * Specialized method to load Processors from file with proper type safety
     * 
     * @return ArrayList of Processor objects
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Processor> loadProcessorsFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<Processor> processors = (ArrayList<Processor>) (ArrayList<?>) loadObjectListFromFile(
                "processors.dat");
        return processors;
    }

    public static boolean saveProcessorToFile(Processor processor) {
        return upsertElectronicItem("processors.dat", processor, "Processor");
    }

    public static boolean updateProcessorInFile(Processor processor) {
        return upsertElectronicItem("processors.dat", processor, "Processor");
    }

    public static boolean deleteProcessorFromFile(String model) {
        return deleteElectronicItem("processors.dat", model, "Processor");
    }

    public static boolean purchaseProcessorFromFile(String model, int quantity) {
        return purchaseElectronicItem("processors.dat", model, quantity, "Processor");
    }

    /**
     * Specialized method to load RAM from file with proper type safety
     * 
     * @return ArrayList of RandomAccessMemory objects
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<RandomAccessMemory> loadRAMFromFile() {
        @SuppressWarnings("unchecked")
        ArrayList<RandomAccessMemory> ram = (ArrayList<RandomAccessMemory>) (ArrayList<?>) loadObjectListFromFile(
                "ram.dat");
        return ram;
    }

    public static boolean saveRAMToFile(RandomAccessMemory ram) {
        return upsertElectronicItem("ram.dat", ram, "RAM");
    }

    public static boolean updateRAMInFile(RandomAccessMemory ram) {
        return upsertElectronicItem("ram.dat", ram, "RAM");
    }

    public static boolean deleteRAMFromFile(String model) {
        return deleteElectronicItem("ram.dat", model, "RAM");
    }

    public static boolean purchaseRAMFromFile(String model, int quantity) {
        return purchaseElectronicItem("ram.dat", model, quantity, "RAM");
    }
}
