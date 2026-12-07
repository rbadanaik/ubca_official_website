package com.ubca.management.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ubca.management.entity.Church;
import com.ubca.management.entity.ContactSubmission;
import com.ubca.management.entity.GalleryAlbum;
import com.ubca.management.entity.GalleryMedia;
import com.ubca.management.entity.LeadershipMessage;
import com.ubca.management.entity.Ministry;
import com.ubca.management.entity.MissionInitiative;
import com.ubca.management.entity.Project;
import com.ubca.management.entity.PublicPage;
import com.ubca.management.entity.PublicResource;
import com.ubca.management.entity.WebsiteSettings;
import com.ubca.management.repository.ChurchRepository;
import com.ubca.management.repository.ContactSubmissionRepository;
import com.ubca.management.repository.GalleryAlbumRepository;
import com.ubca.management.repository.GalleryMediaRepository;
import com.ubca.management.repository.LeadershipMessageRepository;
import com.ubca.management.repository.MinistryRepository;
import com.ubca.management.repository.MissionInitiativeRepository;
import com.ubca.management.repository.ProjectRepository;
import com.ubca.management.repository.PublicPageRepository;
import com.ubca.management.repository.PublicResourceRepository;
import com.ubca.management.repository.WebsiteSettingsRepository;

@Service
public class PublicWebsiteService {
    
    private final WebsiteSettingsRepository websiteSettingsRepo;
    private final LeadershipMessageRepository leadershipMessageRepo;
    private final PublicPageRepository publicPageRepo;
    private final ChurchRepository churchRepo;
    private final MinistryRepository ministryRepo;
    private final ProjectRepository projectRepo;
    private final MissionInitiativeRepository missionRepo;
    private final PublicResourceRepository resourceRepo;
    private final GalleryAlbumRepository albumRepo;
    private final GalleryMediaRepository mediaRepo;
    private final ContactSubmissionRepository contactRepo;

    public PublicWebsiteService(
            WebsiteSettingsRepository websiteSettingsRepo,
            LeadershipMessageRepository leadershipMessageRepo,
            PublicPageRepository publicPageRepo,
            ChurchRepository churchRepo,
            MinistryRepository ministryRepo,
            ProjectRepository projectRepo,
            MissionInitiativeRepository missionRepo,
            PublicResourceRepository resourceRepo,
            GalleryAlbumRepository albumRepo,
            GalleryMediaRepository mediaRepo,
            ContactSubmissionRepository contactRepo) {
        this.websiteSettingsRepo = websiteSettingsRepo;
        this.leadershipMessageRepo = leadershipMessageRepo;
        this.publicPageRepo = publicPageRepo;
        this.churchRepo = churchRepo;
        this.ministryRepo = ministryRepo;
        this.projectRepo = projectRepo;
        this.missionRepo = missionRepo;
        this.resourceRepo = resourceRepo;
        this.albumRepo = albumRepo;
        this.mediaRepo = mediaRepo;
        this.contactRepo = contactRepo;
    }

    // Website Settings
    public Optional<WebsiteSettings> getWebsiteSettings() {
        return websiteSettingsRepo.findFirstByOrderByCreatedAtAsc();
    }

    // Leadership Messages
    public List<LeadershipMessage> getPublishedMessages() {
        return leadershipMessageRepo.findPublishedMessages(LocalDateTime.now());
    }

    // Public Pages
    public Optional<PublicPage> getPublicPageBySlug(String slug) {
        return publicPageRepo.findBySlugAndIsPublishedTrue(slug);
    }

    // Churches
    public List<Church> getPublishedChurchesByType(Church.ChurchType churchType) {
        return churchRepo.findPublishedByType(churchType);
    }

    public Page<Church> searchPublishedChurches(String search, Pageable pageable) {
        if (search == null || search.trim().isEmpty()) {
            return churchRepo.findAllPublished(pageable);
        }
        return churchRepo.searchPublished(search, pageable);
    }

    // Ministries
    public Optional<Ministry> getPublishedMinistry(String slug) {
        return ministryRepo.findBySlugAndIsPublishedTrue(slug);
    }

    public List<Ministry> getPublishedMinistries() {
        return ministryRepo.findByIsPublishedTrueOrderByDisplayOrderAsc();
    }

    // Projects
    public Optional<Project> getPublishedProject(String slug) {
        return projectRepo.findBySlugAndIsPublishedTrue(slug);
    }

    public List<Project> getPublishedProjects() {
        return projectRepo.findByIsPublishedTrueOrderByCreatedAtDesc();
    }

    // Mission Initiative
    public Optional<MissionInitiative> getPublishedMission() {
        return missionRepo.findByIsPublishedTrue();
    }

    // Public Resources
    public Page<PublicResource> getPublishedResourcesByCategory(PublicResource.ResourceCategory category, Pageable pageable) {
        return resourceRepo.findByIsPublishedTrueAndCategoryOrderByPublicationDateDesc(category, pageable);
    }

    public Page<PublicResource> getPublishedResources(Pageable pageable) {
        return resourceRepo.findByIsPublishedTrueOrderByPublicationDateDesc(pageable);
    }

    // Gallery Albums
    public Optional<GalleryAlbum> getPublishedAlbum(String slug) {
        return albumRepo.findBySlugAndIsPublishedTrue(slug);
    }

    public List<GalleryAlbum> getPublishedAlbums() {
        return albumRepo.findByIsPublishedTrueOrderByDisplayOrderAsc();
    }

    // Gallery Media
    public List<GalleryMedia> getAlbumMedia(java.util.UUID albumId) {
        return mediaRepo.findByAlbumIdOrderByDisplayOrderAsc(albumId);
    }

    // Contact Submissions
    public ContactSubmission saveContactSubmission(String name, String email, String phone, String subject, String message) {
        ContactSubmission submission = new ContactSubmission();
        submission.setSubmitterName(name);
        submission.setSubmitterEmail(email);
        submission.setSubmitterPhone(phone);
        submission.setSubject(subject);
        submission.setMessage(message);
        submission.setSubmittedAt(LocalDateTime.now());
        submission.setIsRead(false);
        return contactRepo.save(submission);
    }
}
