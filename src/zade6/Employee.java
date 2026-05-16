package zade6;

import java.io.Serializable;
import java.util.ArrayList;

public class Employee extends User implements SavesInDatabase, Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILE_PATH = "employees.dat";

    private String employeeId = loadLastEmployeeIdFromDatabase();
    private double salary;

    public Employee(String fullName, String email, String userName, String password, int phoneNo, Address address,
            double salary) {
        super(fullName, email, userName, password, phoneNo, address);
        this.salary = salary;
        this.employeeId = generateNewEmployeeId();
    }

    public Employee() {
        super();
    }

    public boolean addElectronicItem(Electronic item) {
        if (item == null) {
            System.err.println("[Employee] Cannot add a null product.");
            return false;
        }

        if (item instanceof GraphicalProcessingUnit) {
            return FileManager.saveGPUToFile((GraphicalProcessingUnit) item);
        }
        if (item instanceof Keyboard) {
            return FileManager.saveKeyboardToFile((Keyboard) item);
        }
        if (item instanceof Monitor) {
            return FileManager.saveMonitorToFile((Monitor) item);
        }
        if (item instanceof Mouse) {
            return FileManager.saveMouseToFile((Mouse) item);
        }
        if (item instanceof Processor) {
            return FileManager.saveProcessorToFile((Processor) item);
        }
        if (item instanceof RandomAccessMemory) {
            return FileManager.saveRAMToFile((RandomAccessMemory) item);
        }

        System.err.println("[Employee] Unsupported electronic item type: " + item.getClass().getSimpleName());
        return false;
    }

    /*
     * We will use this in the listener of the remove button in the employee panel
     * to remove the item from the file and update the table model accordingly.
     */
    public boolean removeElectronicItemById(String itemId) {
        if (itemId == null || itemId.isEmpty()) {
            System.err.println("[Employee] Item ID cannot be null or empty.");
            return false;
        }

        boolean removed = FileManager.deleteElectronicItemFromFile(itemId);
        if (!removed) {
            System.err.println("[Employee] Failed to remove item with ID: " + itemId);
        }
        return removed;
    }

    public boolean incrementElectronicItemQuantity(String filepath,String model, int increment) {
        if (model == null || model.isEmpty()) {
            System.err.println("[Employee] Item model cannot be null or empty.");
            return false;
        }
        if (increment <= 0) {
            System.err.println("[Employee] Increment must be greater than zero.");
            return false;
        }

        return FileManager.updateElectronicItemQuantityInFile(filepath, model, increment);
    }

    private String generateNewEmployeeId() {
        String lastId = loadLastEmployeeIdFromDatabase();
        if (lastId == null || lastId.length() < 2) {
            return "A1";
        }
        return "A" + (Integer.parseInt(lastId.substring(1)) + 1);
    }

    public String loadLastEmployeeIdFromDatabase() {
        ArrayList<Employee> employees = FileManager.loadEmployeesFromFile();
        if (employees.isEmpty()) {
            return "A0";
        }
        return employees.get(employees.size() - 1).getEmployeeId();
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean saveToDatabase() {
        return FileManager.saveEmployeeToFile(this);
    }

    @Override
    public boolean updateInDatabase() {
        return FileManager.updateEmployeeInFile(this);
    }

    @Override
    public boolean deleteFromDatabase() {
        return FileManager.deleteEmployeeFromFile(this.employeeId);
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        String lowerSearchTerm = searchTerm.toLowerCase();
        return (this.employeeId != null && this.employeeId.toLowerCase().contains(lowerSearchTerm)) ||
                (this.fullName != null && this.fullName.toLowerCase().contains(lowerSearchTerm)) ||
                (this.email != null && this.email.toLowerCase().contains(lowerSearchTerm)) ||
                (this.userName != null && this.userName.toLowerCase().contains(lowerSearchTerm)) ||
                (this.phoneNo > 0 && String.valueOf(this.phoneNo).contains(lowerSearchTerm)) ||
                (this.address != null && this.address.toString().toLowerCase().contains(lowerSearchTerm));
    }

    @Override
    protected void changePassword(String newPassword) {
        this.password = newPassword;
    }
}
