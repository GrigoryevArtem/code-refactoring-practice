package ru.shortcut.controller.response;


import java.time.LocalDateTime;

import ru.shortcut.enums.TaskStatus;


public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        Integer priority,
        LocalDateTime createdAt) {
}
