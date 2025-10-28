package org.henrikjavayh.ee_uppgifter_gradle.messagepackage.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MessageCreationDTO (

        @NotBlank(message = "Message text cannot be empty")
        @Size(max = 255, message = "Message text cannot exceed 255 characters")
        String message,
        boolean pinned

) {

}



