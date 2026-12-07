package com.ubca.management.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.Church;

@Repository
public interface ChurchRepository extends JpaRepository<Church, UUID> {
    @Query("SELECT c FROM Church c WHERE c.isPublished = TRUE AND c.publishedAt IS NOT NULL AND c.churchType = :churchType ORDER BY c.nameEnglish ASC")
    List<Church> findPublishedByType(Church.ChurchType churchType);

    @Query("SELECT c FROM Church c WHERE c.isPublished = TRUE AND c.publishedAt IS NOT NULL AND (LOWER(c.nameEnglish) LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(c.location) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Church> searchPublished(String search, Pageable pageable);

    @Query("SELECT c FROM Church c WHERE c.isPublished = TRUE AND c.publishedAt IS NOT NULL ORDER BY c.nameEnglish ASC")
    Page<Church> findAllPublished(Pageable pageable);
}
