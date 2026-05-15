package zade6;
public abstract class User {
    protected String fullName;
    protected String email;
    protected String userName;
    protected String password;
    protected int phoneNo;
    protected Address address;

    public User(String fullName, String email, String userName, String password, int phoneNo, Address address){
        this.fullName = fullName;
        this.email = email;
        this.userName = userName;
        this.password = password;
        this.phoneNo = phoneNo;
        this.address = address;
    }
    
    public User(){
        this.address = new Address("", "", "", "");

    }
    
    // constructor without phone number for users who do not want to provide it
    public User(String fullName, String email, String password, String userName,Address address) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.userName = userName;
        this.address = address;
    }
    
    // getters other than password and ssn for security reasons
    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getUserName() {
        return userName;
    }

    public int getPhoneNo() {
        return phoneNo;
    }

    public Address getAddress() {
        return address;
    }

    // setters for all fields other than password and ssn for security reasons

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPhoneNo(int phoneNo) {
        this.phoneNo = phoneNo;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    protected abstract void changePassword(String newPassword); // abstract method to be implemented by subclasses for changing password
    

}
