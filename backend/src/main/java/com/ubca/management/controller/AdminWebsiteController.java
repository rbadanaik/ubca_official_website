package com.ubca.management.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ubca.management.entity.Church;
import com.ubca.management.entity.GalleryAlbum;
import com.ubca.management.entity.GalleryMedia;
import com.ubca.management.entity.LeadershipMessage;
import com.ubca.management.entity.Ministry;
import com.ubca.management.entity.Project;
import com.ubca.management.entity.PublicResource;
import com.ubca.management.entity.WebsiteSettings;
import com.ubca.management.repository.ChurchRepository;
import com.ubca.management.repository.ContactSubmissionRepository;
import com.ubca.management.repository.GalleryAlbumRepository;
import com.ubca.management.repository.GalleryMediaRepository;
import com.ubca.management.repository.LeadershipMessageRepository;
import com.ubca.management.repository.MinistryRepository;
import com.ubca.management.repository.ProjectRepository;
import com.ubca.management.repository.PublicResourceRepository;
import com.ubca.management.repository.WebsiteSettingsRepository;

@RestController
@RequestMapping("/api/v1/admin")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AdminWebsiteController {

    private final WebsiteSettingsRepository websiteSettingsRepo;
    private final LeadershipMessageRepository leadershipMessageRepo;
    private final ChurchRepository churchRepo;
    private final MinistryRepository ministryRepo;
    private final ProjectRepository projectRepo;
    private final PublicResourceRepository resourceRepo;
    private final GalleryAlbumRepository albumRepo;
    private final GalleryMediaRepository mediaRepo;
    private final ContactSubmissionRepository contactRepo;

    public AdminWebsiteController(
            WebsiteSettingsRepository websiteSettingsRepo,
            LeadershipMessageRepository leadershipMessageRepo,
            ChurchRepository churchRepo,
            MinistryRepository ministryRepo,
            ProjectRepository projectRepo,
            PublicResourceRepository resourceRepo,
            GalleryAlbumRepository albumRepo,
            GalleryMediaRepository mediaRepo,
            ContactSubmissionRepository contactRepo) {
        this.websiteSettingsRepo = websiteSettingsRepo;
        this.leadershipMessageRepo = leadershipMessageRepo;
        this.churchRepo = churchRepo;
        this.ministryRepo = ministryRepo;
        this.projectRepo = projectRepo;
        this.resourceRepo = resourceRepo;
        this.albumRepo = albumRepo;
        this.mediaRepo = mediaRepo;
        this.contactRepo = contactRepo;
    }

    // ===== WEBSITE SETTINGS (1 family, singleton) =====
    @GetMapping("/website-settings")
    public ResponseEntity<?> getSettings() {
        return websiteSettingsRepo.findFirstByOrderByCreatedAtAsc()
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/website-settings/{id}")
    public ResponseEntity<?> updateSettings(@PathVariable UUID id, @RequestBody WebsiteSettings updatedSettings) {
        return websiteSettingsRepo.findById(id).map(settings -> {
            settings.setTaglineEnglish(updatedSettings.getTaglineEnglish());
            settings.setTaglineOdia(updatedSettings.getTaglineOdia());
            settings.setPhoneNumber(updatedSettings.getPhoneNumber());
            settings.setEmailAddress(updatedSettings.getEmailAddress());
            settings.setRegisterOfficeAddressEnglish(updatedSettings.getRegisterOfficeAddressEnglish());
            settings.setRegisterOfficeAddressOdia(updatedSettings.getRegisterOfficeAddressOdia());
            settings.setAdminOfficeAddressEnglish(updatedSettings.getAdminOfficeAddressEnglish());
            settings.setAdminOfficeAddressOdia(updatedSettings.getAdminOfficeAddressOdia());
            settings.setCopyrightText(updatedSettings.getCopyrightText());
            settings.setLogoUrl(updatedSettings.getLogoUrl());
            settings.setFacebookUrl(updatedSettings.getFacebookUrl());
            settings.setYoutubeUrl(updatedSettings.getYoutubeUrl());
            settings.setWhatsappNumber(updatedSettings.getWhatsappNumber());
            return ResponseEntity.ok(websiteSettingsRepo.save(settings));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== LEADERSHIP MESSAGES (2 family) =====
    @GetMapping("/messages")
    public ResponseEntity<?> listMessages(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(leadershipMessageRepo.findAll(PageRequest.of(page, size)));
    }

    @PostMapping("/messages")
    public ResponseEntity<?> createMessage(@RequestBody LeadershipMessage message) {
        message.setCreatedAt(LocalDateTime.now());
        message.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(leadershipMessageRepo.save(message));
    }

    @GetMapping("/messages/{id}")
    public ResponseEntity<?> getMessage(@PathVariable UUID id) {
        return leadershipMessageRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/messages/{id}")
    public ResponseEntity<?> updateMessage(@PathVariable UUID id, @RequestBody LeadershipMessage updatedMessage) {
        return leadershipMessageRepo.findById(id).map(message -> {
            message.setMessageType(updatedMessage.getMessageType());
            message.setPersonName(updatedMessage.getPersonName());
            message.setDesignation(updatedMessage.getDesignation());
            message.setMessageEnglish(updatedMessage.getMessageEnglish());
            message.setMessageOdia(updatedMessage.getMessageOdia());
            message.setScriptureReference(updatedMessage.getScriptureReference());
            message.setDisplayOrder(updatedMessage.getDisplayOrder());
            message.setIsPublished(updatedMessage.getIsPublished());
            message.setPublishedAt(updatedMessage.getPublishedAt());
            return ResponseEntity.ok(leadershipMessageRepo.save(message));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/messages/{id}")
    public ResponseEntity<?> deleteMessage(@PathVariable UUID id) {
        return leadershipMessageRepo.findById(id).map(message -> {
            leadershipMessageRepo.delete(message);
            return ResponseEntity.ok(Map.of("message", "Message deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== CHURCHES (3 family) =====
    @GetMapping("/churches")
    public ResponseEntity<?> listChurches(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(churchRepo.findAll(PageRequest.of(page, size)));
    }

    @PostMapping("/churches")
    public ResponseEntity<?> createChurch(@RequestBody Church church) {
        church.setCreatedAt(LocalDateTime.now());
        church.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(churchRepo.save(church));
    }

    @GetMapping("/churches/{id}")
    public ResponseEntity<?> getChurch(@PathVariable UUID id) {
        return churchRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/churches/{id}")
    public ResponseEntity<?> updateChurch(@PathVariable UUID id, @RequestBody Church updatedChurch) {
        return churchRepo.findById(id).map(church -> {
            church.setNameEnglish(updatedChurch.getNameEnglish());
            church.setNameOdia(updatedChurch.getNameOdia());
            church.setChurchType(updatedChurch.getChurchType());
            church.setParentChurch(updatedChurch.getParentChurch());
            church.setLocation(updatedChurch.getLocation());
            church.setLocationOdia(updatedChurch.getLocationOdia());
            church.setDescription(updatedChurch.getDescription());
            church.setDescriptionOdia(updatedChurch.getDescriptionOdia());
            church.setPhoneNumber(updatedChurch.getPhoneNumber());
            church.setEmailAddress(updatedChurch.getEmailAddress());
            church.setIsPublicVisible(updatedChurch.getIsPublicVisible());
            church.setImageUrl(updatedChurch.getImageUrl());
            church.setIsPublished(updatedChurch.getIsPublished());
            church.setPublishedAt(updatedChurch.getPublishedAt());
            return ResponseEntity.ok(churchRepo.save(church));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/churches/{id}")
    public ResponseEntity<?> deleteChurch(@PathVariable UUID id) {
        return churchRepo.findById(id).map(church -> {
            churchRepo.delete(church);
            return ResponseEntity.ok(Map.of("message", "Church deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== MINISTRIES (4 family) =====
    @GetMapping("/ministries")
    public ResponseEntity<?> listMinistries() {
        return ResponseEntity.ok(ministryRepo.findAll());
    }

    @PostMapping("/ministries")
    public ResponseEntity<?> createMinistry(@RequestBody Ministry ministry) {
        ministry.setCreatedAt(LocalDateTime.now());
        ministry.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(ministryRepo.save(ministry));
    }

    @GetMapping("/ministries/{id}")
    public ResponseEntity<?> getMinistry(@PathVariable UUID id) {
        return ministryRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/ministries/{id}")
    public ResponseEntity<?> updateMinistry(@PathVariable UUID id, @RequestBody Ministry updatedMinistry) {
        return ministryRepo.findById(id).map(ministry -> {
            ministry.setSlug(updatedMinistry.getSlug());
            ministry.setTitleEnglish(updatedMinistry.getTitleEnglish());
            ministry.setTitleOdia(updatedMinistry.getTitleOdia());
            ministry.setDescriptionEnglish(updatedMinistry.getDescriptionEnglish());
            ministry.setDescriptionOdia(updatedMinistry.getDescriptionOdia());
            ministry.setCategory(updatedMinistry.getCategory());
            ministry.setDisplayOrder(updatedMinistry.getDisplayOrder());
            ministry.setImageUrl(updatedMinistry.getImageUrl());
            ministry.setIsPublished(updatedMinistry.getIsPublished());
            ministry.setPublishedAt(updatedMinistry.getPublishedAt());
            return ResponseEntity.ok(ministryRepo.save(ministry));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/ministries/{id}")
    public ResponseEntity<?> deleteMinistry(@PathVariable UUID id) {
        return ministryRepo.findById(id).map(ministry -> {
            ministryRepo.delete(ministry);
            return ResponseEntity.ok(Map.of("message", "Ministry deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== PROJECTS (5 family) =====
    @GetMapping("/projects")
    public ResponseEntity<?> listProjects() {
        return ResponseEntity.ok(projectRepo.findAll());
    }

    @PostMapping("/projects")
    public ResponseEntity<?> createProject(@RequestBody Project project) {
        project.setCreatedAt(LocalDateTime.now());
        project.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(projectRepo.save(project));
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<?> getProject(@PathVariable UUID id) {
        return projectRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<?> updateProject(@PathVariable UUID id, @RequestBody Project updatedProject) {
        return projectRepo.findById(id).map(project -> {
            project.setSlug(updatedProject.getSlug());
            project.setTitleEnglish(updatedProject.getTitleEnglish());
            project.setTitleOdia(updatedProject.getTitleOdia());
            project.setDescriptionEnglish(updatedProject.getDescriptionEnglish());
            project.setDescriptionOdia(updatedProject.getDescriptionOdia());
            project.setSupportingPartner(updatedProject.getSupportingPartner());
            project.setLocations(updatedProject.getLocations());
            project.setImageUrl(updatedProject.getImageUrl());
            project.setMetrics(updatedProject.getMetrics());
            project.setMetricsDate(updatedProject.getMetricsDate());
            project.setStartDate(updatedProject.getStartDate());
            project.setEndDate(updatedProject.getEndDate());
            project.setIsPublished(updatedProject.getIsPublished());
            project.setPublishedAt(updatedProject.getPublishedAt());
            return ResponseEntity.ok(projectRepo.save(project));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable UUID id) {
        return projectRepo.findById(id).map(project -> {
            projectRepo.delete(project);
            return ResponseEntity.ok(Map.of("message", "Project deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== RESOURCES (6 family) =====
    @GetMapping("/resources")
    public ResponseEntity<?> listResources(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(resourceRepo.findAll(PageRequest.of(page, size)));
    }

    @PostMapping("/resources")
    public ResponseEntity<?> createResource(@RequestBody PublicResource resource) {
        resource.setCreatedAt(LocalDateTime.now());
        resource.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(resourceRepo.save(resource));
    }

    @GetMapping("/resources/{id}")
    public ResponseEntity<?> getResource(@PathVariable UUID id) {
        return resourceRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/resources/{id}")
    public ResponseEntity<?> updateResource(@PathVariable UUID id, @RequestBody PublicResource updatedResource) {
        return resourceRepo.findById(id).map(resource -> {
            resource.setSlug(updatedResource.getSlug());
            resource.setTitleEnglish(updatedResource.getTitleEnglish());
            resource.setTitleOdia(updatedResource.getTitleOdia());
            resource.setDescriptionEnglish(updatedResource.getDescriptionEnglish());
            resource.setDescriptionOdia(updatedResource.getDescriptionOdia());
            resource.setCategory(updatedResource.getCategory());
            resource.setLanguage(updatedResource.getLanguage());
            resource.setFileUrl(updatedResource.getFileUrl());
            resource.setFileType(updatedResource.getFileType());
            resource.setFileSizeBytes(updatedResource.getFileSizeBytes());
            resource.setPublicationDate(updatedResource.getPublicationDate());
            resource.setIsPublished(updatedResource.getIsPublished());
            resource.setPublishedAt(updatedResource.getPublishedAt());
            return ResponseEntity.ok(resourceRepo.save(resource));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/resources/{id}")
    public ResponseEntity<?> deleteResource(@PathVariable UUID id) {
        return resourceRepo.findById(id).map(resource -> {
            resourceRepo.delete(resource);
            return ResponseEntity.ok(Map.of("message", "Resource deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== GALLERY ALBUMS (7 family) =====
    @GetMapping("/gallery/albums")
    public ResponseEntity<?> listAlbums() {
        return ResponseEntity.ok(albumRepo.findAll());
    }

    @PostMapping("/gallery/albums")
    public ResponseEntity<?> createAlbum(@RequestBody GalleryAlbum album) {
        album.setCreatedAt(LocalDateTime.now());
        album.setUpdatedAt(LocalDateTime.now());
        return ResponseEntity.ok(albumRepo.save(album));
    }

    @GetMapping("/gallery/albums/{id}")
    public ResponseEntity<?> getAlbum(@PathVariable UUID id) {
        return albumRepo.findById(id).map(album -> {
            List<GalleryMedia> media = mediaRepo.findByAlbumIdOrderByDisplayOrderAsc(id);
            Map<String, Object> albumDetail = new HashMap<>();
            albumDetail.put("album", album);
            albumDetail.put("media", media);
            return ResponseEntity.ok(albumDetail);
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/gallery/albums/{id}")
    public ResponseEntity<?> updateAlbum(@PathVariable UUID id, @RequestBody GalleryAlbum updatedAlbum) {
        return albumRepo.findById(id).map(album -> {
            album.setSlug(updatedAlbum.getSlug());
            album.setTitleEnglish(updatedAlbum.getTitleEnglish());
            album.setTitleOdia(updatedAlbum.getTitleOdia());
            album.setDescriptionEnglish(updatedAlbum.getDescriptionEnglish());
            album.setDescriptionOdia(updatedAlbum.getDescriptionOdia());
            album.setCoverImageUrl(updatedAlbum.getCoverImageUrl());
            album.setDisplayOrder(updatedAlbum.getDisplayOrder());
            album.setIsPublished(updatedAlbum.getIsPublished());
            album.setPublishedAt(updatedAlbum.getPublishedAt());
            return ResponseEntity.ok(albumRepo.save(album));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/gallery/albums/{id}")
    public ResponseEntity<?> deleteAlbum(@PathVariable UUID id) {
        return albumRepo.findById(id).map(album -> {
            albumRepo.delete(album);
            return ResponseEntity.ok(Map.of("message", "Album deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== GALLERY MEDIA (7b sub-family) =====
    @PostMapping("/gallery/albums/{albumId}/media")
    public ResponseEntity<?> addMedia(@PathVariable UUID albumId, @RequestBody GalleryMedia media) {
        return albumRepo.findById(albumId).map(album -> {
            media.setAlbum(album);
            media.setCreatedAt(LocalDateTime.now());
            media.setUpdatedAt(LocalDateTime.now());
            return ResponseEntity.ok(mediaRepo.save(media));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/gallery/media/{mediaId}")
    public ResponseEntity<?> updateMedia(@PathVariable UUID mediaId, @RequestBody GalleryMedia updatedMedia) {
        return mediaRepo.findById(mediaId).map(media -> {
            media.setMediaUrl(updatedMedia.getMediaUrl());
            media.setMediaType(updatedMedia.getMediaType());
            media.setCaptionEnglish(updatedMedia.getCaptionEnglish());
            media.setCaptionOdia(updatedMedia.getCaptionOdia());
            media.setAltText(updatedMedia.getAltText());
            media.setDisplayOrder(updatedMedia.getDisplayOrder());
            return ResponseEntity.ok(mediaRepo.save(media));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/gallery/media/{mediaId}")
    public ResponseEntity<?> deleteMedia(@PathVariable UUID mediaId) {
        return mediaRepo.findById(mediaId).map(media -> {
            mediaRepo.delete(media);
            return ResponseEntity.ok(Map.of("message", "Media deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ===== CONTACT SUBMISSIONS (8 family - read/admin only) =====
    @GetMapping("/contacts")
    public ResponseEntity<?> listContacts(
            @RequestParam(required = false) Boolean unreadOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<?> results = Boolean.TRUE.equals(unreadOnly) 
            ? contactRepo.findByIsReadFalseOrderBySubmittedAtDesc(pageable)
            : contactRepo.findAllByOrderBySubmittedAtDesc(pageable);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/contacts/{id}")
    public ResponseEntity<?> getContact(@PathVariable UUID id) {
        return contactRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/contacts/{id}/mark-read")
    public ResponseEntity<?> markAsRead(@PathVariable UUID id) {
        return contactRepo.findById(id).map(contact -> {
            contact.setIsRead(true);
            contact.setReadAt(LocalDateTime.now());
            return ResponseEntity.ok(contactRepo.save(contact));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/contacts/{id}/notes")
    public ResponseEntity<?> updateContactNotes(@PathVariable UUID id, @RequestBody Map<String, String> body) {
        return contactRepo.findById(id).map(contact -> {
            contact.setAdminNotes(body.get("notes"));
            return ResponseEntity.ok(contactRepo.save(contact));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/contacts/{id}")
    public ResponseEntity<?> deleteContact(@PathVariable UUID id) {
        return contactRepo.findById(id).map(contact -> {
            contactRepo.delete(contact);
            return ResponseEntity.ok(Map.of("message", "Contact deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }
}
