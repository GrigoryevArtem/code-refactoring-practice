package ru.shortcut.controller.request;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import ru.shortcut.enums.TaskStatus;


public record TaskRequest(
        @NotBlank(message = "Название не может быть пустым")
        String title,
        String description,
        TaskStatus status,
        @Min(value = 1L, message = "Минимальное значение 1") Integer priority
) {
}
