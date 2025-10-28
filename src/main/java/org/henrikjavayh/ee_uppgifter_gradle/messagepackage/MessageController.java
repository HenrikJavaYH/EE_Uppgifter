package org.henrikjavayh.ee_uppgifter_gradle.messagepackage;

import jakarta.validation.Valid;
import org.henrikjavayh.ee_uppgifter_gradle.messagepackage.DTO.MessageResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final Logger logger = LoggerFactory.getLogger(MessageController.class);

    private final MessageService messageService;
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public Mono<ResponseEntity<MessageResponseDTO>> createMessage(@Valid @RequestBody Message incoming) {
        return messageService.createMessage(incoming)
                .map(saved -> ResponseEntity.status(201).body(saved));
    }

}
