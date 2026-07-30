package org.tracker;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Task {
    private Long taskId;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime createdAt;
    private LocalDateTime dueDate;

    private static Long taskCounter = 1L;

    public Task (String title, String description, TaskPriority priority, LocalDateTime dueDate) {
        this.taskId = taskCounter;
        this.title = title;
        this.description = description;
        this.status = TaskStatus.TODO;
        this.priority = priority;
        this.createdAt = LocalDateTime.now();
        this.dueDate = dueDate;
    }

    public static void increaseTheCounter() {
        setTaskCounter(getTaskCounter() + 1);
    }

    private static void setTaskCounter(Long newCounter) {
        taskCounter = newCounter;
    }

    private static Long getTaskCounter() {
        return taskCounter;
    }
}
