package com.ubca.management.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.PublicResource;

@Repository
public interface PublicResourceRepository extends JpaRepository<PublicResource, UUID> {
    Page<PublicResource> findByIsPublishedTrueAndCategoryOrderByPublicationDateDesc(PublicResource.ResourceCategory category, Pageable pageable);

    Page<PublicResource> findByIsPublishedTrueOrderByPublicationDateDesc(Pageable pageable);
}
