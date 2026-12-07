package com.ubca.management.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.MissionInitiative;

@Repository
public interface MissionInitiativeRepository extends JpaRepository<MissionInitiative, UUID> {
    Optional<MissionInitiative> findByIsPublishedTrue();
}
