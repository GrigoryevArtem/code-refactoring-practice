
package ru.shortcut.controller.response;


import java.time.LocalDateTime;


public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String path
) {
}
