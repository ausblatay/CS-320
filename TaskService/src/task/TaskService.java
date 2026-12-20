
package task;

import java.util.HashMap;
import java.util.Map;

public class TaskService {

    private final Map<String, Task> tasks = new HashMap<>();

    // Add a task if its ID is unique
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        if (tasks.containsKey(task.getTaskId())) {
            throw new IllegalArgumentException("Task ID already exists");
        }

        tasks.put(task.getTaskId(), task);
    }

    // Delete a task using its ID
    public void deleteTask(String taskId) {
        if (!tasks.containsKey(taskId)) {
            throw new IllegalArgumentException("Task not found");
        }

        tasks.remove(taskId);
    }

    // Update a task's name
    public void updateTaskName(String taskId, String name) {
        Task task = tasks.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException("Task not found");
        }

        task.setName(name);
    }

    // Update a task's description
    public void updateTaskDescription(String taskId, String description) {
        Task task = tasks.get(taskId);

        if (task == null) {
            throw new IllegalArgumentException("Task not found");
        }

        task.setDescription(description);
    }

    // Retrieve a task using its ID
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }
}
