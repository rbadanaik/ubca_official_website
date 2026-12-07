package com.ubca.management.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.ContactSubmission;

@Repository
public interface ContactSubmissionRepository extends JpaRepository<ContactSubmission, UUID> {
    Page<ContactSubmission> findByIsReadFalseOrderBySubmittedAtDesc(Pageable pageable);

    Page<ContactSubmission> findAllByOrderBySubmittedAtDesc(Pageable pageable);
}
