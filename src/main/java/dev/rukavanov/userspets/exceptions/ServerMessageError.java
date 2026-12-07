package dev.rukavanov.userspets.exceptions;

import java.time.LocalDateTime;

public record ServerMessageError(
        String message,
        String detailedMessage,
        LocalDateTime errorTime
) {
}
