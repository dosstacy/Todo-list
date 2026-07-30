package org.tracker.repository;

import org.tracker.entity.Task;
import org.tracker.enums.TaskPriority;
import org.tracker.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class InMemoryTaskRepository implements TaskRepository{
    private final Map<Long, Task> tasks = new HashMap<>();
    private Long taskCounter = 1L;

    @Override
    public void createTask(Task task) {
        tasks.put(taskCounter, task);
        taskCounter++;
    }

    @Override
    public Task getStatusById(Long id) {
        return tasks.get(id);
    }

    @Override
    public Map<Long, Task> getAllTasks() {
        return tasks;
    }

    @Override
    public void deleteTask(Long id) {
        tasks.remove(id);
        taskCounter--;
    }

    @Override
    public Map<Long, Task> getTasksFilteredByStatusOrPriority(TaskStatus status, TaskPriority priority) { //??
        return tasks.values().stream().filter(task -> task.getStatus() == status && task.getPriority() == priority);
    }

    @Override
    public Map<Long, Task> getTasksFilteredByPriorityAndCreationDate(TaskPriority priority, LocalDateTime date) {
        tasks.values().stream().filter(task -> task.getPriority() == priority && task.getCreatedAt().isEqual(date));
        return null;
    }
}
