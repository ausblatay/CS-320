package appointment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class AppointmentTest {

    @Test
    public void testValidAppointment() {
        Date futureDate = new Date(System.currentTimeMillis() + 60000);
        Appointment appointment = new Appointment("12345", futureDate, "Doctor visit");

        assertEquals("12345", appointment.getAppointmentId());
        assertEquals(futureDate, appointment.getAppointmentDate());
        assertEquals("Doctor visit", appointment.getDescription());
    }

    @Test
    public void testNullAppointmentId() {
        Date futureDate = new Date(System.currentTimeMillis() + 60000);

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment(null, futureDate, "Doctor visit"));
    }

    @Test
    public void testLongAppointmentId() {
        Date futureDate = new Date(System.currentTimeMillis() + 60000);

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345678901", futureDate, "Doctor visit"));
    }

    @Test
    public void testNullAppointmentDate() {
        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", null, "Doctor visit"));
    }

    @Test
    public void testPastAppointmentDate() {
        Date pastDate = new Date(System.currentTimeMillis() - 60000);

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", pastDate, "Doctor visit"));
    }

    @Test
    public void testNullDescription() {
        Date futureDate = new Date(System.currentTimeMillis() + 60000);

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", futureDate, null));
    }

    @Test
    public void testLongDescription() {
        Date futureDate = new Date(System.currentTimeMillis() + 60000);

        assertThrows(IllegalArgumentException.class, () ->
            new Appointment("12345", futureDate,
                "This description is intentionally longer than fifty characters."));
    }

    @Test
    public void testAppointmentDateIsProtected() {
        Date futureDate = new Date(System.currentTimeMillis() + 60000);
        Appointment appointment = new Appointment("12345", futureDate, "Doctor visit");

        Date returnedDate = appointment.getAppointmentDate();
        returnedDate.setTime(0);

        assertEquals(futureDate, appointment.getAppointmentDate());
    }
}