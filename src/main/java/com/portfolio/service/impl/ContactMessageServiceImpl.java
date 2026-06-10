package com.portfolio.service.impl;

import com.portfolio.dto.ContactMessageDto;
import com.portfolio.entity.ContactMessage;
import com.portfolio.repository.ContactMessageRepository;
import com.portfolio.service.ContactMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.logging.Logger;

/**
 * Service Implementation for ContactMessage business logic.
 *
 * Handles:
 *   1. Mapping DTO -> Entity (data transformation)
 *   2. Saving to MySQL via the Repository
 *   3. Logging for debugging
 *
 * Annotated with @Service so Spring auto-detects and manages this bean.
 * Annotated with @Transactional to ensure DB operations are atomic.
 */
@Service
@Transactional
public class ContactMessageServiceImpl implements ContactMessageService {

    private static final Logger logger = Logger.getLogger(ContactMessageServiceImpl.class.getName());

    private final ContactMessageRepository contactMessageRepository;

    // Constructor injection (preferred over field injection)
    @Autowired
    public ContactMessageServiceImpl(ContactMessageRepository contactMessageRepository) {
        this.contactMessageRepository = contactMessageRepository;
    }

    /**
     * Maps the incoming DTO to a ContactMessage entity and persists it to MySQL.
     *
     * @param dto validated ContactMessageDto from the controller
     * @return the saved ContactMessage entity with auto-generated ID and timestamp
     */
    @Override
    public ContactMessage saveMessage(ContactMessageDto dto) {
        logger.info("Saving new contact message from: " + dto.getEmail());

        // Map DTO fields to Entity
        ContactMessage entity = new ContactMessage();
        entity.setName(dto.getName().trim());
        entity.setEmail(dto.getEmail().trim().toLowerCase());
        entity.setSubject(dto.getSubject().trim());
        entity.setMessage(dto.getMessage().trim());

        // Persist to MySQL database
        ContactMessage saved = contactMessageRepository.save(entity);

        logger.info("Successfully saved contact message with ID: " + saved.getId());
        return saved;
    }

    /**
     * Retrieves all contact messages from MySQL, sorted newest first.
     *
     * @return List of all ContactMessage records
     */
    @Override
    @Transactional(readOnly = true)
    public List<ContactMessage> getAllMessages() {
        logger.info("Fetching all contact messages from database.");
        return contactMessageRepository.findAllByOrderByCreatedAtDesc();
    }
}
