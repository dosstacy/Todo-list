package org.tracker.repository;

import org.tracker.entity.Task;
import org.tracker.enums.TaskPriority;
import org.tracker.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class InMemoryTaskRepository implements TaskRepository {
    private final Map<Long, Task> tasks = new HashMap<>();
    private Long taskCounter = 1L;

    @Override
    public void createTask(Task task) {
        tasks.put(taskCounter, task);
        taskCounter++;
    }

    @Override
    public void saveTask(Long id, Task task) {
        tasks.put(id, task);
    }

    @Override
    public Task getTaskById(Long id) {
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
    public Stream<Task> getTasksFilteredByStatusOrPriority(TaskStatus status, TaskPriority priority) { //??
        return tasks.values().stream().filter(task ->
                (status == null && task.getPriority() == priority) ||
                        (task.getStatus() == status && priority == null) ||
                        (task.getStatus() == status && task.getPriority() == priority)
        );
    }

    @Override
    public Stream<Task> getTasksFilteredByPriorityAndCreationDate(TaskPriority priority, LocalDateTime date) {
        Stream<Task> taskStream = tasks.values().stream().filter(task -> task.getPriority() == priority && task.getCreatedAt().isEqual(date));
        return taskStream.sorted(Comparator.comparing(Task::getPriority).thenComparing(Task::getCreatedAt));
    }
}
