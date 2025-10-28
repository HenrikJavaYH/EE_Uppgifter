package org.henrikjavayh.ee_uppgifter_gradle.messagepackage;

import org.henrikjavayh.ee_uppgifter_gradle.messagepackage.DTO.MessageCreationDTO;
import org.henrikjavayh.ee_uppgifter_gradle.messagepackage.DTO.MessageResponseDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class MessageMapper {

    public Message toEntity(MessageCreationDTO dto) {
        return new Message(
                null,
                dto.message(),
                LocalDateTime.now(),
                dto.pinned()
        );
    }

    public MessageResponseDTO toDTO(Message entity) {
        return new MessageResponseDTO(
                entity.id(),
                entity.message(),
                entity.createdAt(),
                entity.pinned()
        );
    }
}
