package com.portfolio.repository;

import com.portfolio.entity.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Spring Data JPA Repository for ContactMessage entities.
 *
 * By extending JpaRepository, this interface automatically gets:
 *   - save(entity)       -> INSERT or UPDATE
 *   - findById(id)       -> SELECT by primary key
 *   - findAll()          -> SELECT all rows
 *   - deleteById(id)     -> DELETE by primary key
 *   - count()            -> COUNT(*)
 *   ... and many more standard CRUD operations
 *
 * No implementation class is required - Spring Data JPA generates it at runtime.
 */
@Repository
public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    /**
     * Find all contact messages ordered by creation time (newest first).
     * Spring Data auto-implements this based on the method name.
     *
     * @return List of ContactMessage sorted descending by createdAt
     */
    List<ContactMessage> findAllByOrderByCreatedAtDesc();

    /**
     * Find contact messages from a specific email address.
     *
     * @param email the sender's email to filter by
     * @return List of matching ContactMessage records
     */
    List<ContactMessage> findByEmail(String email);
}
