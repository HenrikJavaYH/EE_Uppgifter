package org.henrikjavayh.ee_uppgifter_gradle.messagepackage;

public class MessageNotFoundException extends RuntimeException {
    public MessageNotFoundException(Long id) {
        super("Message with id " + id + " not found");
    }
}
