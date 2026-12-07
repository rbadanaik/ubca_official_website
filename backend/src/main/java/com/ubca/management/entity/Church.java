package com.ubca.management.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "church", indexes = {
    @Index(name = "idx_church_type", columnList = "church_type"),
    @Index(name = "idx_church_published", columnList = "is_published")
})
public class Church {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "name_english", length = 150, nullable = false)
    private String nameEnglish;

    @Column(name = "name_odia", length = 150)
    private String nameOdia;

    @Enumerated(EnumType.STRING)
    @Column(name = "church_type", nullable = false)
    private ChurchType churchType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_church_id")
    private Church parentChurch;

    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "location_odia", length = 200)
    private String locationOdia;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "description_odia", columnDefinition = "TEXT")
    private String descriptionOdia;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "email_address", length = 100)
    private String emailAddress;

    @Column(name = "is_public_visible", nullable = false)
    private Boolean isPublicVisible = false;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "is_published", nullable = false)
    private Boolean isPublished = false;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum ChurchType {
        MAIN_LINE, BRANCH
    }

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
    public String getNameEnglish() { return nameEnglish; }
    public void setNameEnglish(String nameEnglish) { this.nameEnglish = nameEnglish; }
    public String getNameOdia() { return nameOdia; }
    public void setNameOdia(String nameOdia) { this.nameOdia = nameOdia; }
    public ChurchType getChurchType() { return churchType; }
    public void setChurchType(ChurchType churchType) { this.churchType = churchType; }
    public Church getParentChurch() { return parentChurch; }
    public void setParentChurch(Church parentChurch) { this.parentChurch = parentChurch; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getLocationOdia() { return locationOdia; }
    public void setLocationOdia(String locationOdia) { this.locationOdia = locationOdia; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDescriptionOdia() { return descriptionOdia; }
    public void setDescriptionOdia(String descriptionOdia) { this.descriptionOdia = descriptionOdia; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }
    public Boolean getIsPublicVisible() { return isPublicVisible; }
    public void setIsPublicVisible(Boolean isPublicVisible) { this.isPublicVisible = isPublicVisible; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Boolean getIsPublished() { return isPublished; }
    public void setIsPublished(Boolean isPublished) { this.isPublished = isPublished; }
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
