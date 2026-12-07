package com.ubca.management.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.WebsiteSettings;

@Repository
public interface WebsiteSettingsRepository extends JpaRepository<WebsiteSettings, UUID> {
    Optional<WebsiteSettings> findFirstByOrderByCreatedAtAsc();
}
