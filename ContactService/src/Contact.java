/**
 * Represents one contact in the application.
 * The contact ID is assigned when the object is created and cannot be changed.
 */
public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        validateText(contactId, 10, "contactId");
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        validateText(firstName, 10, "firstName");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        validateText(lastName, 10, "lastName");
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("phone must be exactly 10 digits");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        validateText(address, 30, "address");
        this.address = address;
    }

    private static void validateText(String value, int maxLength, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " cannot be longer than "
                    + maxLength + " characters");
        }
    }
}
