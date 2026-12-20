import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ContactTest {
    private Contact createValidContact() {
        return new Contact("C123", "Alex", "Taylor", "4175550199", "123 Main Street");
    }

    @Test
    void constructorStoresValidContactInformation() {
        Contact contact = createValidContact();

        assertEquals("C123", contact.getContactId());
        assertEquals("Alex", contact.getFirstName());
        assertEquals("Taylor", contact.getLastName());
        assertEquals("4175550199", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void contactIdCannotBeNullOrLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "Alex", "Taylor", "4175550199", "123 Main Street"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "Alex", "Taylor", "4175550199", "123 Main Street"));
    }

    @Test
    void firstNameMustNotBeNullOrLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", null, "Taylor", "4175550199", "123 Main Street"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alexanderson", "Taylor", "4175550199", "123 Main Street"));
    }

    @Test
    void lastNameMustNotBeNullOrLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", null, "4175550199", "123 Main Street"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor-Smith", "4175550199", "123 Main Street"));
    }

    @Test
    void phoneMustBeExactlyTenDigitsAndNotNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor", null, "123 Main Street"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor", "123456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor", "12345678901", "123 Main Street"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor", "12345A7890", "123 Main Street"));
    }

    @Test
    void addressMustNotBeNullOrLongerThanThirtyCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor", "4175550199", null));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("C123", "Alex", "Taylor", "4175550199",
                        "1234567890123456789012345678901"));
    }

    @Test
    void editableFieldsCanBeChangedWithoutChangingContactId() {
        Contact contact = createValidContact();

        contact.setFirstName("Jamie");
        contact.setLastName("Morgan");
        contact.setPhone("3145550123");
        contact.setAddress("45 Oak Avenue");

        assertEquals("C123", contact.getContactId());
        assertEquals("Jamie", contact.getFirstName());
        assertEquals("Morgan", contact.getLastName());
        assertEquals("3145550123", contact.getPhone());
        assertEquals("45 Oak Avenue", contact.getAddress());
    }

    @Test
    void settersRejectInvalidValues() {
        Contact contact = createValidContact();

        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("LongFirstName"));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("LongLastName"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789A"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class,
                () -> contact.setAddress("1234567890123456789012345678901"));
    }
}
