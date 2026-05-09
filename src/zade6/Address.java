package zade6;

public final class Address {
    
    private final String city;
    private final String state;
    private final String postalCode;
    private final String country;

    public Address( String city, 
                   String state, String postalCode, String country) {
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.country = country;
    }

    public String getCity() { return city; }
    public String getState() { return state; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }

    @Override
    public String toString() {
        return city + ", " + state + " " + postalCode + ", " + country;
    }

    public boolean copyObject(Object obj) {
        if (obj instanceof Address) {
            Address other = (Address) obj;
            return this.city.equals(other.city) &&
                   this.state.equals(other.state) &&
                   this.postalCode.equals(other.postalCode) &&
                   this.country.equals(other.country);
        }
        return false;
    }

}
