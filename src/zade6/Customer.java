package zade6;

import java.io.Serializable;
import java.util.ArrayList;

public class Customer extends User implements SavesInDatabase, Serializable {
    private static final long serialVersionUID = 1L;
    private static final String FILE_PATH = "customers.dat";

    private String customerId;
    private ArrayList<Order> cart = new ArrayList<>();
    public Customer(String fullName, String email, String userName, String password, int phoneNo, Address address) {
        super(fullName, email, userName, password, phoneNo, address);
        customerId = generateNewCustomerId();
    }

    public Customer() {
        super();
    }

    private String generateNewCustomerId() {
        String lastId = loadLastCustomerIdFromDatabase();
        if (lastId == null || lastId.length() < 2) {
            return "C1";
        }
        return "C" + (Integer.parseInt(lastId.substring(1)) + 1);
    }

    public String loadLastCustomerIdFromDatabase() {
        ArrayList<Customer> customers = FileManager.loadCustomersFromFile();
        if (customers.isEmpty()) {
            return "C0";
        }
        return customers.get(customers.size() - 1).getCustomerId();
    }

    public String getCustomerId() {
        return customerId;
    }

    public boolean buyProduct(Electronic product, int quantity) {
        return FileManager.purchaseCustomerProduct(product, quantity);
    }

    @Override
    public boolean saveToDatabase() {
        return FileManager.saveCustomerToFile(this);
    }

    @Override
    public boolean updateInDatabase() {
        return FileManager.updateCustomerInFile(this);
    }

    @Override
    public boolean deleteFromDatabase() {
        return FileManager.deleteCustomerFromFile(this.customerId);
    }

    @Override
    public boolean matchesSearch(String searchTerm) {
        String lowerSearchTerm = searchTerm.toLowerCase();
        return (this.customerId != null && this.customerId.toLowerCase().contains(lowerSearchTerm)) ||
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
