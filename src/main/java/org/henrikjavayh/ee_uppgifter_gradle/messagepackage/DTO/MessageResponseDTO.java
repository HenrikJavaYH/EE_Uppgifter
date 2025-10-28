package org.henrikjavayh.ee_uppgifter_gradle.messagepackage.DTO;

import java.time.LocalDateTime;

public record MessageResponseDTO(
        Long id,
        String message,
        LocalDateTime createdAt,
        boolean pinned
) {
}
