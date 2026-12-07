package com.ubca.management.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, UUID> {
    Optional<Project> findBySlugAndIsPublishedTrue(String slug);

    List<Project> findByIsPublishedTrueOrderByCreatedAtDesc();
}
