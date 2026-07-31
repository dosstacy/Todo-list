package org.tracker.repository;

import org.tracker.entity.Task;
import org.tracker.enums.TaskPriority;
import org.tracker.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Stream;

public interface TaskRepository {
    void createTask(Task task);
    void saveTask(Long id, Task task);
    Task getTaskById(Long id);
    Map<Long, Task> getAllTasks();
    void deleteTask(Long id);
    Stream<Task> getTasksFilteredByStatusOrPriority(TaskStatus status, TaskPriority priority);
    Stream<Task> getTasksFilteredByPriorityAndCreationDate(TaskPriority priority, LocalDateTime date);
}
