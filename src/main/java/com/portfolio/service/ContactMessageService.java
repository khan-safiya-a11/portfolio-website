package com.portfolio.service;

import com.portfolio.dto.ContactMessageDto;
import com.portfolio.entity.ContactMessage;

import java.util.List;

/**
 * Service interface for ContactMessage business logic.
 *
 * Defines the contract for the service layer.
 * The concrete implementation is in ContactMessageServiceImpl.
 *
 * Using an interface enables:
 *   - Clean separation of concerns
 *   - Easy unit testing with mocks
 *   - Future extensibility (e.g., swap implementations)
 */
public interface ContactMessageService {

    /**
     * Validates and saves a new contact message from the form submission.
     *
     * @param dto The data transfer object containing name, email, subject, and message
     * @return The saved ContactMessage entity (with generated ID and timestamp)
     */
    ContactMessage saveMessage(ContactMessageDto dto);

    /**
     * Retrieves all contact messages, ordered newest-first.
     *
     * @return List of all ContactMessage entities
     */
    List<ContactMessage> getAllMessages();
}
