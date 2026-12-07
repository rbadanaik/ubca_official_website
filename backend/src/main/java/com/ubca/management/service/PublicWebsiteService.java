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
import com.ubca.management.entity.Ministry;
import com.ubca.management.entity.Project;
import com.ubca.management.repository.ChurchRepository;
import com.ubca.management.repository.ContactSubmissionRepository;
import com.ubca.management.repository.GalleryAlbumRepository;
import com.ubca.management.repository.GalleryMediaRepository;
import com.ubca.management.repository.MinistryRepository;
import com.ubca.management.repository.ProjectRepository;

@Service
public class PublicWebsiteService {
    
    private final ChurchRepository churchRepo;
    private final MinistryRepository ministryRepo;
    private final ProjectRepository projectRepo;
    private final GalleryAlbumRepository albumRepo;
    private final GalleryMediaRepository mediaRepo;
    private final ContactSubmissionRepository contactRepo;

    public PublicWebsiteService(
            ChurchRepository churchRepo,
            MinistryRepository ministryRepo,
            ProjectRepository projectRepo,
            GalleryAlbumRepository albumRepo,
            GalleryMediaRepository mediaRepo,
            ContactSubmissionRepository contactRepo) {
        this.churchRepo = churchRepo;
        this.ministryRepo = ministryRepo;
        this.projectRepo = projectRepo;
        this.albumRepo = albumRepo;
        this.mediaRepo = mediaRepo;
        this.contactRepo = contactRepo;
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
