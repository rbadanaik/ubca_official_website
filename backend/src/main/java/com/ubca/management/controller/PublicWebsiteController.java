package com.ubca.management.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ubca.management.entity.Church;
import com.ubca.management.entity.ContactSubmission;
import com.ubca.management.entity.GalleryAlbum;
import com.ubca.management.entity.GalleryMedia;
import com.ubca.management.entity.LeadershipMessage;
import com.ubca.management.entity.Ministry;
import com.ubca.management.entity.Project;
import com.ubca.management.entity.PublicResource;
import com.ubca.management.service.PublicWebsiteService;

@RestController
@RequestMapping("/api/v1/public")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PublicWebsiteController {

    private final PublicWebsiteService publicWebsiteService;

    public PublicWebsiteController(PublicWebsiteService publicWebsiteService) {
        this.publicWebsiteService = publicWebsiteService;
    }

    // 1. Home Page Composite
    @GetMapping("/home")
    public ResponseEntity<Map<String, Object>> getHomePage() {
        Map<String, Object> homeData = new HashMap<>();
        
        publicWebsiteService.getWebsiteSettings().ifPresent(settings -> 
            homeData.put("websiteSettings", settings));
        
        homeData.put("leadershipMessages", publicWebsiteService.getPublishedMessages());
        homeData.put("ministries", publicWebsiteService.getPublishedMinistries());
        homeData.put("featuredProjects", publicWebsiteService.getPublishedProjects());
        publicWebsiteService.getPublicPageBySlug("about").ifPresent(about ->
            homeData.put("aboutSummary", about.getContentEnglish().substring(0, Math.min(300, about.getContentEnglish().length()))));
        
        return ResponseEntity.ok(homeData);
    }

    // 2. Website Settings
    @GetMapping("/settings")
    public ResponseEntity<?> getWebsiteSettings() {
        return publicWebsiteService.getWebsiteSettings()
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // 3. Leadership Messages
    @GetMapping("/messages")
    public ResponseEntity<?> getLeadershipMessages() {
        List<LeadershipMessage> messages = publicWebsiteService.getPublishedMessages();
        return ResponseEntity.ok(messages);
    }

    // 4. Association Overview
    @GetMapping("/association")
    public ResponseEntity<?> getAssociationOverview() {
        Map<String, Object> overview = new HashMap<>();
        publicWebsiteService.getPublicPageBySlug("about").ifPresentOrElse(
            about -> {
                overview.put("history", about.getContentEnglish());
                overview.put("historyOdia", about.getContentOdia());
            },
            () -> overview.put("history", "")
        );
        publicWebsiteService.getPublicPageBySlug("vision").ifPresentOrElse(
            vision -> {
                overview.put("vision", vision.getContentEnglish());
                overview.put("visionOdia", vision.getContentOdia());
            },
            () -> overview.put("vision", "")
        );
        publicWebsiteService.getPublicPageBySlug("mission").ifPresentOrElse(
            mission -> {
                overview.put("mission", mission.getContentEnglish());
                overview.put("missionOdia", mission.getContentOdia());
            },
            () -> overview.put("mission", "")
        );
        return ResponseEntity.ok(overview);
    }

    // 5. Churches Directory (paginated, searchable)
    @GetMapping("/churches")
    public ResponseEntity<?> searchChurches(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        
        if ("branch".equalsIgnoreCase(type)) {
            return ResponseEntity.ok(publicWebsiteService.searchPublishedChurches(search, pageable));
        } else if ("main_line".equalsIgnoreCase(type)) {
            List<Church> mainLineChurches = publicWebsiteService.getPublishedChurchesByType(Church.ChurchType.MAIN_LINE);
            return ResponseEntity.ok(mainLineChurches);
        }
        
        return ResponseEntity.ok(publicWebsiteService.searchPublishedChurches(search, pageable));
    }

    // 6. Church Detail
    @GetMapping("/churches/{id}")
    public ResponseEntity<?> getChurchDetail(@PathVariable String id) {
        try {
            var church = publicWebsiteService.getPublishedChurchesByType(Church.ChurchType.MAIN_LINE)
                .stream()
                .filter(c -> c.getId().toString().equals(id))
                .findFirst();
            if (church.isPresent()) {
                return ResponseEntity.ok(church.get());
            }
        } catch (Exception e) {
            // Ignore
        }
        return ResponseEntity.notFound().build();
    }

    // 7. Ministries List
    @GetMapping("/ministries")
    public ResponseEntity<?> getMinistries() {
        List<Ministry> ministries = publicWebsiteService.getPublishedMinistries();
        return ResponseEntity.ok(ministries);
    }

    // 8. Ministry Detail
    @GetMapping("/ministries/{slug}")
    public ResponseEntity<?> getMinistry(@PathVariable String slug) {
        return publicWebsiteService.getPublishedMinistry(slug)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // 9. Mission & Outreach
    @GetMapping("/mission-outreach")
    public ResponseEntity<?> getMissionOutreach() {
        return publicWebsiteService.getPublishedMission()
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // 10. Projects List
    @GetMapping("/projects")
    public ResponseEntity<?> getProjects() {
        List<Project> projects = publicWebsiteService.getPublishedProjects();
        return ResponseEntity.ok(projects);
    }

    // 11. Project Detail
    @GetMapping("/projects/{slug}")
    public ResponseEntity<?> getProjectDetail(@PathVariable String slug) {
        return publicWebsiteService.getPublishedProject(slug)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // 12. Resources
    @GetMapping("/resources")
    public ResponseEntity<?> getResources(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        
        if (category != null && !category.isEmpty()) {
            try {
                PublicResource.ResourceCategory resourceCategory = PublicResource.ResourceCategory.valueOf(category.toUpperCase());
                return ResponseEntity.ok(publicWebsiteService.getPublishedResourcesByCategory(resourceCategory, pageable));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body("Invalid category");
            }
        }
        
        return ResponseEntity.ok(publicWebsiteService.getPublishedResources(pageable));
    }

    // 13. Gallery Albums
    @GetMapping("/gallery/albums")
    public ResponseEntity<?> getGalleryAlbums() {
        List<GalleryAlbum> albums = publicWebsiteService.getPublishedAlbums();
        return ResponseEntity.ok(albums);
    }

    // 14. Gallery Album Detail with Media
    @GetMapping("/gallery/albums/{slug}")
    public ResponseEntity<?> getGalleryAlbumDetail(@PathVariable String slug) {
        var album = publicWebsiteService.getPublishedAlbum(slug);
        if (album.isPresent()) {
            GalleryAlbum galleryAlbum = album.get();
            List<GalleryMedia> media = publicWebsiteService.getAlbumMedia(galleryAlbum.getId());
            
            Map<String, Object> albumDetail = new HashMap<>();
            albumDetail.put("album", galleryAlbum);
            albumDetail.put("media", media);
            return ResponseEntity.ok(albumDetail);
        }
        return ResponseEntity.notFound().build();
    }

    // 15. Contact Information
    @GetMapping("/contact")
    public ResponseEntity<?> getContactInfo() {
        return publicWebsiteService.getWebsiteSettings()
            .map(settings -> {
                Map<String, Object> contactInfo = new HashMap<>();
                contactInfo.put("phone", settings.getPhoneNumber());
                contactInfo.put("email", settings.getEmailAddress());
                contactInfo.put("registerOfficeAddress", settings.getRegisterOfficeAddressEnglish());
                contactInfo.put("registerOfficeAddressOdia", settings.getRegisterOfficeAddressOdia());
                contactInfo.put("adminOfficeAddress", settings.getAdminOfficeAddressEnglish());
                contactInfo.put("adminOfficeAddressOdia", settings.getAdminOfficeAddressOdia());
                contactInfo.put("whatsapp", settings.getWhatsappNumber());
                contactInfo.put("facebook", settings.getFacebookUrl());
                contactInfo.put("youtube", settings.getYoutubeUrl());
                return ResponseEntity.ok(contactInfo);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    // 16. Submit Contact Form
    @PostMapping("/contact/submit")
    public ResponseEntity<?> submitContactForm(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam(required = false) String phone,
            @RequestParam String subject,
            @RequestParam String message) {
        
        try {
            ContactSubmission submission = publicWebsiteService.saveContactSubmission(name, email, phone, subject, message);
            Map<String, Object> response = new HashMap<>();
            response.put("id", submission.getId());
            response.put("message", "Contact form submitted successfully");
            response.put("submittedAt", submission.getSubmittedAt());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error submitting contact form");
        }
    }

    // 17. Unified Search
    @GetMapping("/search")
    public ResponseEntity<?> search(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Map<String, Object> searchResults = new HashMap<>();
        
        // Search churches
        Page<Church> churches = publicWebsiteService.searchPublishedChurches(query, pageable);
        searchResults.put("churches", churches.getContent());
        
        // Search ministries by name
        List<Ministry> ministries = publicWebsiteService.getPublishedMinistries()
            .stream()
            .filter(m -> m.getTitleEnglish().toLowerCase().contains(query.toLowerCase()))
            .toList();
        searchResults.put("ministries", ministries);
        
        // Search projects by name
        List<Project> projects = publicWebsiteService.getPublishedProjects()
            .stream()
            .filter(p -> p.getTitleEnglish().toLowerCase().contains(query.toLowerCase()))
            .toList();
        searchResults.put("projects", projects);
        
        return ResponseEntity.ok(searchResults);
    }

    // 18. Health Check
    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "UBCA Public API is running");
        return ResponseEntity.ok(health);
    }
}
