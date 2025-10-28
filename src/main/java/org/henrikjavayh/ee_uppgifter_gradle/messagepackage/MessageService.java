package org.henrikjavayh.ee_uppgifter_gradle.messagepackage;

import jakarta.validation.Valid;
import org.henrikjavayh.ee_uppgifter_gradle.messagepackage.DTO.MessageResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
public class MessageService {

    private static final Logger log = LoggerFactory.getLogger(MessageService.class);
    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;


    public MessageService(MessageRepository messageRepository, MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;

    }

    public Mono<MessageResponseDTO> createMessage(@Valid Message incoming) {
        Message entity = new Message(
                null,
                incoming.message(),
                LocalDateTime.now(),
                incoming.pinned()
        );
        log.info("Creating new message: {}", entity.message());
        return messageRepository.save(entity)
                .map(savedMessage -> messageMapper.toDTO(savedMessage));
    }
}
