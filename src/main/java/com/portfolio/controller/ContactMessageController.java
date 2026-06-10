package com.portfolio.controller;

import com.portfolio.dto.ContactMessageDto;
import com.portfolio.entity.ContactMessage;
import com.portfolio.service.ContactMessageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * REST Controller for Contact Message API endpoints.
 *
 * Exposes the following endpoints:
 *   POST /api/contact  -> Submit a new contact message
 *   GET  /api/contact  -> Retrieve all contact messages (local admin only)
 *
 * @RestController combines @Controller + @ResponseBody,
 * meaning all methods return JSON responses directly.
 *
 * @RequestMapping("/api") sets the base path for all endpoints in this class.
 */
@RestController
@RequestMapping("/api")
public class ContactMessageController {

    private static final Logger logger = Logger.getLogger(ContactMessageController.class.getName());

    private final ContactMessageService contactMessageService;

    @Autowired
    public ContactMessageController(ContactMessageService contactMessageService) {
        this.contactMessageService = contactMessageService;
    }

    /**
     * POST /api/contact
     *
     * Receives a JSON contact form submission, validates it,
     * saves it to MySQL, and returns a success or error response.
     *
     * @param dto           the contact form data from the frontend
     * @param bindingResult validation errors (if any)
     * @return ResponseEntity with JSON status body
     */
    @PostMapping("/contact")
    public ResponseEntity<Map<String, Object>> submitContactForm(
            @Valid @RequestBody ContactMessageDto dto,
            BindingResult bindingResult) {

        Map<String, Object> response = new HashMap<>();

        // Check for validation errors
        if (bindingResult.hasErrors()) {
            Map<String, String> fieldErrors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                fieldErrors.put(error.getField(), error.getDefaultMessage());
            }
            response.put("success", false);
            response.put("message", "Validation failed. Please check your inputs.");
            response.put("errors", fieldErrors);
            return ResponseEntity.badRequest().body(response);
        }

        try {
            // Save message to MySQL
            ContactMessage saved = contactMessageService.saveMessage(dto);

            response.put("success", true);
            response.put("message", "Your message has been received successfully! I will get back to you soon.");
            response.put("id", saved.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            logger.severe("Error saving contact message: " + e.getMessage());
            response.put("success", false);
            response.put("message", "An error occurred while sending your message. Please try again.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * GET /api/contact
     *
     * Retrieves all contact messages stored in MySQL.
     * This is for local admin use only (not exposed in the frontend).
     *
     * @return ResponseEntity with list of all contact messages as JSON
     */
    @GetMapping("/contact")
    public ResponseEntity<Map<String, Object>> getAllMessages() {
        Map<String, Object> response = new HashMap<>();

        try {
            response.put("success", true);
            response.put("messages", contactMessageService.getAllMessages());
            response.put("count", contactMessageService.getAllMessages().size());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            logger.severe("Error fetching contact messages: " + e.getMessage());
            response.put("success", false);
            response.put("message", "Error retrieving messages.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /**
     * GET /api/health
     *
     * Simple health-check endpoint to verify the backend is running.
     *
     * @return ResponseEntity with status: OK
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> status = new HashMap<>();
        status.put("status", "UP");
        status.put("message", "Portfolio backend is running successfully!");
        return ResponseEntity.ok(status);
    }
}
