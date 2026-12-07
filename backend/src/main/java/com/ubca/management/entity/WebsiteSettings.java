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
@Table(name = "website_settings")
public class WebsiteSettings {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "tagline_english", length = 500)
    private String taglineEnglish;

    @Column(name = "tagline_odia", length = 500)
    private String taglineOdia;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "email_address", length = 100)
    private String emailAddress;

    @Column(name = "register_office_address_english", columnDefinition = "TEXT")
    private String registerOfficeAddressEnglish;

    @Column(name = "register_office_address_odia", columnDefinition = "TEXT")
    private String registerOfficeAddressOdia;

    @Column(name = "admin_office_address_english", columnDefinition = "TEXT")
    private String adminOfficeAddressEnglish;

    @Column(name = "admin_office_address_odia", columnDefinition = "TEXT")
    private String adminOfficeAddressOdia;

    @Column(name = "copyright_text", length = 200)
    private String copyrightText;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "facebook_url", length = 500)
    private String facebookUrl;

    @Column(name = "youtube_url", length = 500)
    private String youtubeUrl;

    @Column(name = "whatsapp_number", length = 20)
    private String whatsappNumber;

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

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTaglineEnglish() { return taglineEnglish; }
    public void setTaglineEnglish(String taglineEnglish) { this.taglineEnglish = taglineEnglish; }

    public String getTaglineOdia() { return taglineOdia; }
    public void setTaglineOdia(String taglineOdia) { this.taglineOdia = taglineOdia; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    public String getRegisterOfficeAddressEnglish() { return registerOfficeAddressEnglish; }
    public void setRegisterOfficeAddressEnglish(String registerOfficeAddressEnglish) { this.registerOfficeAddressEnglish = registerOfficeAddressEnglish; }

    public String getRegisterOfficeAddressOdia() { return registerOfficeAddressOdia; }
    public void setRegisterOfficeAddressOdia(String registerOfficeAddressOdia) { this.registerOfficeAddressOdia = registerOfficeAddressOdia; }

    public String getAdminOfficeAddressEnglish() { return adminOfficeAddressEnglish; }
    public void setAdminOfficeAddressEnglish(String adminOfficeAddressEnglish) { this.adminOfficeAddressEnglish = adminOfficeAddressEnglish; }

    public String getAdminOfficeAddressOdia() { return adminOfficeAddressOdia; }
    public void setAdminOfficeAddressOdia(String adminOfficeAddressOdia) { this.adminOfficeAddressOdia = adminOfficeAddressOdia; }

    public String getCopyrightText() { return copyrightText; }
    public void setCopyrightText(String copyrightText) { this.copyrightText = copyrightText; }

    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }

    public String getFacebookUrl() { return facebookUrl; }
    public void setFacebookUrl(String facebookUrl) { this.facebookUrl = facebookUrl; }

    public String getYoutubeUrl() { return youtubeUrl; }
    public void setYoutubeUrl(String youtubeUrl) { this.youtubeUrl = youtubeUrl; }

    public String getWhatsappNumber() { return whatsappNumber; }
    public void setWhatsappNumber(String whatsappNumber) { this.whatsappNumber = whatsappNumber; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
