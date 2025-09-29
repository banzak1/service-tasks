package com.banzak.service.tasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TasksNotificationSchedule {

    private final TaskService taskService;

    public TasksNotificationSchedule(TaskService taskService) {
        this.taskService = taskService;
    }

    @Scheduled(fixedRate = 3600 * 24)
    public void checkAndNotifyTasks() {
        this.taskService.sendNotificationForDueTasks();

    }
}
