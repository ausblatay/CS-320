
package task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test
    public void testValidTaskCreation() {
        Task task = new Task("12345", "Test Task", "This is a test description");

        assertEquals("12345", task.getTaskId());
        assertEquals("Test Task", task.getName());
        assertEquals("This is a test description", task.getDescription());
    }

    @Test
    public void testTaskIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345678901", "Test Task", "Description")
        );
    }

    @Test
    public void testTaskIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task(null, "Test Task", "Description")
        );
    }

    @Test
    public void testTaskNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "This task name is way too long", "Description")
        );
    }

    @Test
    public void testTaskNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", null, "Description")
        );
    }

    @Test
    public void testDescriptionTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "Test Task",
                "This description is intentionally written to be longer than fifty characters.")
        );
    }

    @Test
    public void testDescriptionNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Task("12345", "Test Task", null)
        );
    }

    @Test
    public void testUpdateNameAndDescription() {
        Task task = new Task("12345", "Old Name", "Old Description");

        task.setName("New Name");
        task.setDescription("New Description");

        assertEquals("New Name", task.getName());
        assertEquals("New Description", task.getDescription());
        assertEquals("12345", task.getTaskId());
    }

    @Test
    public void testSettersRejectNullAndOverlongValues() {
        Task task = new Task("12345", "Valid Name", "Valid description");

        assertThrows(IllegalArgumentException.class, () -> task.setName(null));
        assertThrows(IllegalArgumentException.class,
            () -> task.setName("This task name is definitely too long"));
        assertThrows(IllegalArgumentException.class, () -> task.setDescription(null));
        assertThrows(IllegalArgumentException.class,
            () -> task.setDescription("This description is intentionally longer than fifty characters."));
    }
}
