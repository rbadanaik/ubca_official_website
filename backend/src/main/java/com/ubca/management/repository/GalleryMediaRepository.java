package com.ubca.management.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ubca.management.entity.GalleryMedia;

@Repository
public interface GalleryMediaRepository extends JpaRepository<GalleryMedia, UUID> {
    List<GalleryMedia> findByAlbumIdOrderByDisplayOrderAsc(UUID albumId);
}
