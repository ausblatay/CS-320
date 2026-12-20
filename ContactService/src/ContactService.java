import java.util.HashMap;
import java.util.Map;

/**
 * Keeps contacts in memory and provides operations to add, update, and delete them.
 */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    /** Adds a contact. Contact IDs must be unique. */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("contact cannot be null");
        }
        String contactId = contact.getContactId();
        if (contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("contact ID already exists: " + contactId);
        }
        contacts.put(contactId, contact);
    }

    /** Deletes the contact with the supplied ID, if it exists. */
    public void deleteContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        }
        contacts.remove(contactId);
    }

    /** Updates all four editable fields for the contact with the supplied ID. */
    public void updateContact(String contactId, String firstName, String lastName,
                              String phone, String address) {
        Contact contact = requireContact(contactId);
        // Validate and apply through Contact's setters so the same rules always apply.
        contact.setFirstName(firstName);
        contact.setLastName(lastName);
        contact.setPhone(phone);
        contact.setAddress(address);
    }

    public void updateFirstName(String contactId, String firstName) {
        requireContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        requireContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        requireContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        requireContact(contactId).setAddress(address);
    }

    /** Returns the contact for testing or application use, or null when not found. */
    public Contact getContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        }
        return contacts.get(contactId);
    }

    private Contact requireContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("contactId cannot be null");
        }
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("contact not found: " + contactId);
        }
        return contact;
    }
}
