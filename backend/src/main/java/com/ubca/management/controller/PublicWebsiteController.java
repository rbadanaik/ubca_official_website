package com.ubca.management.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.ubca.management.entity.Ministry;
import com.ubca.management.entity.Project;
import com.ubca.management.service.PublicWebsiteService;

@RestController
@RequestMapping("/api/v1/public")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PublicWebsiteController {

    private final PublicWebsiteService publicWebsiteService;

    public PublicWebsiteController(PublicWebsiteService publicWebsiteService) {
        this.publicWebsiteService = publicWebsiteService;
    }

    // Churches Directory (paginated, searchable)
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

    // Ministries List
    @GetMapping("/ministries")
    public ResponseEntity<?> getMinistries() {
        List<Ministry> ministries = publicWebsiteService.getPublishedMinistries();
        return ResponseEntity.ok(ministries);
    }

    // Ministry Detail
    @GetMapping("/ministries/{slug}")
    public ResponseEntity<?> getMinistry(@PathVariable String slug) {
        return publicWebsiteService.getPublishedMinistry(slug)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // Projects List
    @GetMapping("/projects")
    public ResponseEntity<?> getProjects() {
        List<Project> projects = publicWebsiteService.getPublishedProjects();
        return ResponseEntity.ok(projects);
    }

    // Project Detail
    @GetMapping("/projects/{slug}")
    public ResponseEntity<?> getProjectDetail(@PathVariable String slug) {
        return publicWebsiteService.getPublishedProject(slug)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // Gallery Albums
    @GetMapping("/gallery/albums")
    public ResponseEntity<?> getGalleryAlbums() {
        List<GalleryAlbum> albums = publicWebsiteService.getPublishedAlbums();
        return ResponseEntity.ok(albums);
    }

    // Gallery Album Detail with Media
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

    // Submit Contact Form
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

    // Health Check
    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "UBCA Public API is running");
        return ResponseEntity.ok(health);
    }
}
