package com.ubca.management;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
class AdminApiAuthTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testAdminApiRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/v1/admin/ministries"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void testAdminApiWithValidCredentials() throws Exception {
        mockMvc.perform(get("/api/v1/admin/ministries")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminListMinistriesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/admin/ministries")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminListChurchesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/admin/churches")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminListProjectsEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/admin/projects")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminListResourcesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/admin/resources")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminListContactsEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/admin/contacts")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminCreateMinistry() throws Exception {
        String ministryJson = """
            {
                "slug": "test-ministry-""" + System.currentTimeMillis() + """
                ",
                "titleEnglish": "Test Ministry",
                "descriptionEnglish": "Test Description",
                "isPublished": false
            }
            """;

        mockMvc.perform(post("/api/v1/admin/ministries")
            .with(httpBasic("admin", "admin"))
            .contentType(MediaType.APPLICATION_JSON)
            .content(ministryJson))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminGetWebsiteSettings() throws Exception {
        mockMvc.perform(get("/api/v1/admin/website-settings")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.phoneNumber").exists());
    }

    @Test
    void testAdminAccessDeniedWithoutRole() throws Exception {
        mockMvc.perform(get("/api/v1/admin/ministries")
            .with(httpBasic("user", "password")))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void testAdminListGalleryAlbums() throws Exception {
        mockMvc.perform(get("/api/v1/admin/gallery/albums")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    @Test
    void testAdminListMessages() throws Exception {
        mockMvc.perform(get("/api/v1/admin/messages")
            .with(httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }
}
