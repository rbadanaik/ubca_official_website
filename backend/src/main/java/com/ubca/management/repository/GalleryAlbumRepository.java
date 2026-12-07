package com.ubca.management.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.GalleryAlbum;

@Repository
public interface GalleryAlbumRepository extends JpaRepository<GalleryAlbum, UUID> {
    Optional<GalleryAlbum> findBySlugAndIsPublishedTrue(String slug);

    List<GalleryAlbum> findByIsPublishedTrueOrderByDisplayOrderAsc();
}
