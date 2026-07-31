package org.tracker.service;

import org.tracker.entity.Task;
import org.tracker.enums.TaskPriority;
import org.tracker.enums.TaskStatus;
import org.tracker.exception.CannotDeleteInProgressTaskException;
import org.tracker.exception.InvalidStatusTransitionException;
import org.tracker.exception.TaskNotFoundException;
import org.tracker.repository.InMemoryTaskRepository;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.stream.Stream;

public class TaskService {
    private final InMemoryTaskRepository inMemoryTaskRepository;

    public TaskService(InMemoryTaskRepository inMemoryTaskRepository) {
        this.inMemoryTaskRepository = inMemoryTaskRepository;
    }

    public void createTask (String title, String description, TaskStatus status, TaskPriority priority, LocalDateTime dueDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title can't be null or empty");
        }

        Task newTask = new Task(
                title,
                description,
                status == null ? TaskStatus.TODO : status,
                priority == null ? TaskPriority.NONE : priority,
                dueDate
        );
        newTask.checkIfTaskIsOverdue(newTask);

        inMemoryTaskRepository.createTask(newTask);
    }

    public void editTask(Long id, String title, String description, TaskStatus status, TaskPriority priority, LocalDateTime dueDate) {
        if (id == null) {
            throw new IllegalArgumentException("ID can't be null");
        }
        Task taskToEdit = inMemoryTaskRepository.getTaskById(id);

        if (taskToEdit == null) {
            throw new TaskNotFoundException("No task found with this ID");
        }

        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title can't be null or empty");
        } else {
            taskToEdit.setTitle(title);
        }

        if (description != null && !description.trim().isEmpty()) {
            taskToEdit.setDescription(description);
        }

        if (taskToEdit.getStatus() == TaskStatus.DONE && status == TaskStatus.TODO) {
            throw new InvalidStatusTransitionException("Cannot transit status from DONE to TODO. Please transit it first to the IN_PROGRESS status.");
        } else if (taskToEdit.getStatus() == TaskStatus.TODO && status == TaskStatus.DONE) {
            throw new InvalidStatusTransitionException("Cannot transit status from TODO to DONE. Please transit it first to the IN_PROGRESS status.");
        } else {
            taskToEdit.setStatus(status);
        }

        if (priority != null) {
            taskToEdit.setPriority(priority);
        }

        taskToEdit.setDueDate(dueDate);

        inMemoryTaskRepository.saveTask(id, taskToEdit);
    }

    public Task getTaskById (Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID can't be null");
        }

        Task task = inMemoryTaskRepository.getTaskById(id);
        if (task == null) {
            throw new TaskNotFoundException("There is no task with this ID");
        }
        return task;
    }

    public Map<Long, Task> getAllTasks () {
        return inMemoryTaskRepository.getAllTasks();
    }

    public void deleteTask(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID can't be null");
        }

        Task task = inMemoryTaskRepository.getTaskById(id);
        if (task == null) {
            throw new TaskNotFoundException("There is no task with this ID");
        }

        if(task.getStatus() == TaskStatus.IN_PROGRESS) {
            throw new CannotDeleteInProgressTaskException("Can't delete task with status IN_PROGRESS");
        }

        inMemoryTaskRepository.deleteTask(id);
    }

    public Stream<Task> getTasksFilteredByStatusOrPriority(TaskStatus status, TaskPriority priority) {
        return inMemoryTaskRepository.getTasksFilteredByStatusOrPriority(status, priority);
    }

    public Stream<Task> getTasksFilteredByPriorityAndCreationDate(TaskPriority priority, LocalDateTime date) {
        if (priority == null || date == null) {
            throw new IllegalArgumentException("Can't to apply this filter, one of the parameters is null");
        }
        return inMemoryTaskRepository.getTasksFilteredByPriorityAndCreationDate(priority, date);
    }
}
