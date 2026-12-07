package com.ubca.management.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.PublicPage;

@Repository
public interface PublicPageRepository extends JpaRepository<PublicPage, UUID> {
    Optional<PublicPage> findBySlugAndIsPublishedTrue(String slug);
}
