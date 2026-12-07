package com.ubca.management.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.Ministry;

@Repository
public interface MinistryRepository extends JpaRepository<Ministry, UUID> {
    Optional<Ministry> findBySlugAndIsPublishedTrue(String slug);

    List<Ministry> findByIsPublishedTrueOrderByDisplayOrderAsc();
}
