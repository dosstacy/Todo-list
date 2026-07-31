package org.tracker.entity;

import lombok.Data;
import org.tracker.enums.TaskPriority;
import org.tracker.enums.TaskStatus;

import java.time.LocalDateTime;

@Data
public class Task {
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime createdAt;
    private LocalDateTime dueDate;
    private boolean isOverdue;

    public Task (String title, String description, TaskStatus status, TaskPriority priority, LocalDateTime dueDate) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.createdAt = LocalDateTime.now();
        this.dueDate = dueDate;
    }

    public void checkIfTaskIsOverdue(Task task) {
        if (task.getStatus() != TaskStatus.DONE && task.getDueDate().isAfter(LocalDateTime.now())) {
            task.setOverdue(true);
        }
    }
}
