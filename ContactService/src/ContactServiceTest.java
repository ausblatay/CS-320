import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ContactServiceTest {
    private Contact createContact() {
        return new Contact("C123", "Alex", "Taylor", "4175550199", "123 Main Street");
    }

    @Test
    void addsContactWithUniqueId() {
        ContactService service = new ContactService();
        Contact contact = createContact();

        service.addContact(contact);

        assertEquals(contact, service.getContact("C123"));
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(createContact()));
    }

    @Test
    void doesNotAllowNullContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesContactById() {
        ContactService service = new ContactService();
        service.addContact(createContact());

        service.deleteContact("C123");

        assertNull(service.getContact("C123"));
    }

    @Test
    void updatesEachEditableFieldByContactId() {
        ContactService service = new ContactService();
        service.addContact(createContact());

        service.updateFirstName("C123", "Jamie");
        service.updateLastName("C123", "Morgan");
        service.updatePhone("C123", "3145550123");
        service.updateAddress("C123", "45 Oak Avenue");

        Contact updated = service.getContact("C123");
        assertNotNull(updated);
        assertEquals("C123", updated.getContactId());
        assertEquals("Jamie", updated.getFirstName());
        assertEquals("Morgan", updated.getLastName());
        assertEquals("3145550123", updated.getPhone());
        assertEquals("45 Oak Avenue", updated.getAddress());
    }

    @Test
    void updatesAllEditableFieldsTogether() {
        ContactService service = new ContactService();
        service.addContact(createContact());

        service.updateContact("C123", "Jamie", "Morgan", "3145550123", "45 Oak Avenue");

        Contact updated = service.getContact("C123");
        assertEquals("Jamie", updated.getFirstName());
        assertEquals("Morgan", updated.getLastName());
        assertEquals("3145550123", updated.getPhone());
        assertEquals("45 Oak Avenue", updated.getAddress());
        assertEquals("C123", updated.getContactId());
    }

    @Test
    void rejectsUpdatesForUnknownContactId() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("missing", "Jamie"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("missing", "Jamie", "Morgan",
                        "3145550123", "45 Oak Avenue"));
    }

    @Test
    void rejectsNullContactIdForDeleteAndUpdate() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName(null, "Jamie"));
    }

    @Test
    void serviceUpdatesUseContactValidation() {
        ContactService service = new ContactService();
        service.addContact(createContact());

        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("C123", "not a phone"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("C123", "1234567890123456789012345678901"));
    }
}
