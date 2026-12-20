package appointment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class AppointmentServiceTest {

    @Test
    public void testAddAppointment() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 60000);
        Appointment appointment = new Appointment("12345", futureDate, "Doctor visit");

        service.addAppointment(appointment);

        assertEquals(appointment, service.getAppointment("12345"));
    }

    @Test
    public void testAddMultipleAppointments() {
        AppointmentService service = new AppointmentService();

        Appointment first = new Appointment("12345",
            new Date(System.currentTimeMillis() + 60000), "Doctor visit");

        Appointment second = new Appointment("67890",
            new Date(System.currentTimeMillis() + 120000), "Dentist visit");

        service.addAppointment(first);
        service.addAppointment(second);

        assertEquals(first, service.getAppointment("12345"));
        assertEquals(second, service.getAppointment("67890"));
    }

    @Test
    public void testAddNullAppointment() {
        AppointmentService service = new AppointmentService();

        assertThrows(IllegalArgumentException.class, () ->
            service.addAppointment(null));
    }

    @Test
    public void testDuplicateAppointmentId() {
        AppointmentService service = new AppointmentService();

        Appointment first = new Appointment("12345",
            new Date(System.currentTimeMillis() + 60000), "Doctor visit");

        Appointment second = new Appointment("12345",
            new Date(System.currentTimeMillis() + 120000), "Dentist visit");

        service.addAppointment(first);

        assertThrows(IllegalArgumentException.class, () ->
            service.addAppointment(second));
    }

    @Test
    public void testDeleteAppointment() {
        AppointmentService service = new AppointmentService();

        Appointment appointment = new Appointment("12345",
            new Date(System.currentTimeMillis() + 60000), "Doctor visit");

        service.addAppointment(appointment);
        service.deleteAppointment("12345");

        assertNull(service.getAppointment("12345"));
    }

    @Test
    public void testDeleteMissingAppointment() {
        AppointmentService service = new AppointmentService();

        assertThrows(IllegalArgumentException.class, () ->
            service.deleteAppointment("99999"));
    }

    @Test
    public void testDeleteNullAppointmentId() {
        AppointmentService service = new AppointmentService();

        assertThrows(IllegalArgumentException.class, () ->
            service.deleteAppointment(null));
    }
}
