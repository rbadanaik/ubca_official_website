package com.ubca.management.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.LeadershipMessage;

@Repository
public interface LeadershipMessageRepository extends JpaRepository<LeadershipMessage, UUID> {
    @Query("SELECT m FROM LeadershipMessage m WHERE m.publishedAt IS NOT NULL AND m.publishedAt <= :now ORDER BY m.displayOrder ASC")
    List<LeadershipMessage> findPublishedMessages(LocalDateTime now);
}
