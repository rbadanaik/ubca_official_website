package com.ubca.management.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "mission_initiative")
public class MissionInitiative {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "title_english", length = 150, nullable = false)
    private String titleEnglish;

    @Column(name = "title_odia", length = 150)
    private String titleOdia;

    @Column(name = "description_english", columnDefinition = "TEXT", nullable = false)
    private String descriptionEnglish;

    @Column(name = "description_odia", columnDefinition = "TEXT")
    private String descriptionOdia;

    @Column(name = "mission_fields", columnDefinition = "TEXT")
    private String missionFields;

    @Column(name = "evangelist_count", length = 100)
    private String evangelistCount;

    @Column(name = "is_published", nullable = false)
    private Boolean isPublished = false;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getTitleEnglish() { return titleEnglish; }
    public void setTitleEnglish(String titleEnglish) { this.titleEnglish = titleEnglish; }
    public String getTitleOdia() { return titleOdia; }
    public void setTitleOdia(String titleOdia) { this.titleOdia = titleOdia; }
    public String getDescriptionEnglish() { return descriptionEnglish; }
    public void setDescriptionEnglish(String descriptionEnglish) { this.descriptionEnglish = descriptionEnglish; }
    public String getDescriptionOdia() { return descriptionOdia; }
    public void setDescriptionOdia(String descriptionOdia) { this.descriptionOdia = descriptionOdia; }
    public String getMissionFields() { return missionFields; }
    public void setMissionFields(String missionFields) { this.missionFields = missionFields; }
    public String getEvangelistCount() { return evangelistCount; }
    public void setEvangelistCount(String evangelistCount) { this.evangelistCount = evangelistCount; }
    public Boolean getIsPublished() { return isPublished; }
    public void setIsPublished(Boolean isPublished) { this.isPublished = isPublished; }
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
