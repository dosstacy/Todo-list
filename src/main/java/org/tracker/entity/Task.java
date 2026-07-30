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
    private boolean isOverdue; //додати логіку

    public Task (String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        this.title = title;
        this.description = description;
        this.status = TaskStatus.TODO;
        this.priority = priority;
        this.createdAt = LocalDateTime.now();
        this.dueDate = dueDate;
        this.isOverdue = isTaskOverdue();
    }

    public boolean isTaskOverdue () {
        return !this.dueDate.isBefore(LocalDateTime.now());
    }
}
