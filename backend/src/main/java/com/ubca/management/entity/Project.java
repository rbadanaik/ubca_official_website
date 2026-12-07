package com.ubca.management.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "project", indexes = @Index(name = "idx_project_published", columnList = "is_published"))
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "slug", length = 100, nullable = false, unique = true)
    private String slug;

    @Column(name = "title_english", length = 150, nullable = false)
    private String titleEnglish;

    @Column(name = "title_odia", length = 150)
    private String titleOdia;

    @Column(name = "description_english", columnDefinition = "TEXT", nullable = false)
    private String descriptionEnglish;

    @Column(name = "description_odia", columnDefinition = "TEXT")
    private String descriptionOdia;

    @Column(name = "supporting_partner", length = 150)
    private String supportingPartner;

    @Column(name = "locations", columnDefinition = "TEXT")
    private String locations;

    @Column(name = "image_url", length = 500)
    private String imageUrl;

    @Column(name = "metrics", length = 500)
    private String metrics;

    @Column(name = "metrics_date")
    private LocalDate metricsDate;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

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
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public String getTitleEnglish() { return titleEnglish; }
    public void setTitleEnglish(String titleEnglish) { this.titleEnglish = titleEnglish; }
    public String getTitleOdia() { return titleOdia; }
    public void setTitleOdia(String titleOdia) { this.titleOdia = titleOdia; }
    public String getDescriptionEnglish() { return descriptionEnglish; }
    public void setDescriptionEnglish(String descriptionEnglish) { this.descriptionEnglish = descriptionEnglish; }
    public String getDescriptionOdia() { return descriptionOdia; }
    public void setDescriptionOdia(String descriptionOdia) { this.descriptionOdia = descriptionOdia; }
    public String getSupportingPartner() { return supportingPartner; }
    public void setSupportingPartner(String supportingPartner) { this.supportingPartner = supportingPartner; }
    public String getLocations() { return locations; }
    public void setLocations(String locations) { this.locations = locations; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getMetrics() { return metrics; }
    public void setMetrics(String metrics) { this.metrics = metrics; }
    public LocalDate getMetricsDate() { return metricsDate; }
    public void setMetricsDate(LocalDate metricsDate) { this.metricsDate = metricsDate; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Boolean getIsPublished() { return isPublished; }
    public void setIsPublished(Boolean isPublished) { this.isPublished = isPublished; }
    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
