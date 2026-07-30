package org.tracker.repository;

import org.tracker.entity.Task;
import org.tracker.enums.TaskPriority;
import org.tracker.enums.TaskStatus;

import java.time.LocalDateTime;
import java.util.Map;

public interface TaskRepository {
    void createTask(Task task);
    Task getStatusById(Long id);
    Map<Long, Task> getAllTasks();
    void deleteTask(Long id);
    Map<Long, Task> getTasksFilteredByStatusOrPriority(TaskStatus status, TaskPriority priority);
    Map<Long, Task> getTasksFilteredByPriorityAndCreationDate(TaskPriority priority, LocalDateTime date);
}
