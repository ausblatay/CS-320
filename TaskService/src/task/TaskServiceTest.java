
package task;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TaskServiceTest {

    @Test
    public void testAddSingleTask() {
        TaskService service = new TaskService();
        Task task = new Task("12345", "Test Task", "Description");

        service.addTask(task);

        assertEquals(task, service.getTask("12345"));
    }

    @Test
    public void testAddMultipleTasks() {
        TaskService service = new TaskService();

        Task task1 = new Task("12345", "Task One", "First description");
        Task task2 = new Task("67890", "Task Two", "Second description");

        service.addTask(task1);
        service.addTask(task2);

        assertEquals(task1, service.getTask("12345"));
        assertEquals(task2, service.getTask("67890"));
    }

    @Test
    public void testAddDuplicateTaskId() {
        TaskService service = new TaskService();

        service.addTask(new Task("12345", "Task One", "Description"));

        assertThrows(IllegalArgumentException.class, () ->
            service.addTask(new Task("12345", "Task Two", "Description"))
        );
    }

    @Test
    public void testGetTask() {
        TaskService service = new TaskService();
        Task task = new Task("12345", "Test Task", "Description");

        service.addTask(task);

        assertNotNull(service.getTask("12345"));
        assertEquals("Test Task", service.getTask("12345").getName());
    }

    @Test
    public void testUpdateTaskName() {
        TaskService service = new TaskService();
        service.addTask(new Task("12345", "Old Name", "Description"));

        service.updateTaskName("12345", "New Name");

        assertEquals("New Name", service.getTask("12345").getName());
    }

    @Test
    public void testUpdateTaskDescription() {
        TaskService service = new TaskService();
        service.addTask(new Task("12345", "Test Task", "Old Description"));

        service.updateTaskDescription("12345", "New Description");

        assertEquals("New Description",
            service.getTask("12345").getDescription());
    }

    @Test
    public void testDeleteTask() {
        TaskService service = new TaskService();
        service.addTask(new Task("12345", "Test Task", "Description"));

        service.deleteTask("12345");

        assertNull(service.getTask("12345"));
    }

    @Test
    public void testDeleteMissingTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class, () ->
            service.deleteTask("99999")
        );
    }

    @Test
    public void testAddNullTask() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    @Test
    public void testUpdateMissingTask() {
        TaskService service = new TaskService();

        assertThrows(IllegalArgumentException.class,
            () -> service.updateTaskName("missing", "New Name"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateTaskDescription("missing", "New description"));
    }

    @Test
    public void testInvalidServiceUpdatesAreRejected() {
        TaskService service = new TaskService();
        service.addTask(new Task("12345", "Valid Name", "Valid description"));

        assertThrows(IllegalArgumentException.class,
            () -> service.updateTaskName("12345", null));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateTaskDescription("12345", null));
    }
}
