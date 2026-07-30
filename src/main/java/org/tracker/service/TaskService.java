package org.tracker.service;

import org.tracker.entity.Task;
import org.tracker.enums.TaskPriority;

import java.time.LocalDateTime;


//дата буде задаватися рядком, а переводитися в дату чи як??
public class TaskService {

    public Task createTask (String title, String description, TaskPriority priority, String dueDate) throws Exception {
        if (title == null || title.trim().isEmpty()) {
            throw new Exception("Please provide a title");
        }
        Task task = new Task(title, description, priority, LocalDateTime.of(2021, 4, 5, 8, 33));
        return task;
    }

//    Map<Long, Task> getTasksFilteredByStatusOnlyOrWithPriority();
//    Map<Long, Task> getTasksFilteredByPriorityAndCreationDate();
//    public void checkIfTaskIsOverdue(Long id); - get, check, set
    //void changeTaskStatus(Long id, TaskStatus status);


}
