package practice09;

public class DeliveryAddress {
    private String city;
    private String street;
    private int postOfficeNumber;

    public DeliveryAddress(String city, String street, int postOfficeNumber) {
        if (!isValid(city, street, postOfficeNumber)) {
            this.city = (city == null || city.isBlank()) ? "Київ" : city.trim();
            this.street = (street == null || street.isBlank()) ? "Центральна" : street.trim();
            this.postOfficeNumber = Math.max(1, postOfficeNumber);
        } else {
            this.city = city.trim();
            this.street = street.trim();
            this.postOfficeNumber = postOfficeNumber;
        }
    }

    public static boolean isValid(String city, String street, int postOfficeNumber) {
        return city != null && !city.isBlank()
                && street != null && !street.isBlank()
                && postOfficeNumber > 0;
    }

    public boolean isValidAddress() {
        return isValid(city, street, postOfficeNumber);
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public int getPostOfficeNumber() {
        return postOfficeNumber;
    }

    @Override
    public String toString() {
        return "DeliveryAddress{city='" + city + "', street='" + street +
                "', postOffice№" + postOfficeNumber + "}";
    }
}
