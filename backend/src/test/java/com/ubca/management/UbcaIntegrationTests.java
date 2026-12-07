package com.ubca.management;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import com.ubca.management.entity.Ministry;
import com.ubca.management.repository.MinistryRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
class UbcaIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MinistryRepository ministryRepository;

    // Public API Tests
    @Test
    void testPublicHealthEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/health"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void testPublicSettingsEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/settings"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.phoneNumber").exists());
    }

    @Test
    void testPublicMessagesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/messages"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicMinistriesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/ministries"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicHomeComposite() throws Exception {
        mockMvc.perform(get("/api/v1/public/home"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.leadershipMessages").isArray())
            .andExpect(jsonPath("$.ministries").isArray());
    }

    // Admin API Tests (Authorization)
    @Test
    void testAdminApiRequiresAuthentication() throws Exception {
        mockMvc.perform(get("/api/v1/admin/ministries"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void testAdminListMinistriesWithAuth() throws Exception {
        mockMvc.perform(get("/api/v1/admin/ministries")
            .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin", "admin")))
            .andExpect(status().isOk());
    }

    // Admin CRUD Test
    @Test
    void testAdminMinistryCreate() throws Exception {
        String ministryJson = """
            {
                "slug": "test-ministry",
                "titleEnglish": "Test Ministry",
                "titleOdia": "ପରୀକ୍ଷା ମନ୍ତ୍ରଣାଳୟ",
                "descriptionEnglish": "Test Description",
                "descriptionOdia": "ପରୀକ୍ଷା ବର୍ଣ୍ଣନା",
                "category": "Ministry",
                "displayOrder": 99,
                "isPublished": false
            }
            """;

        mockMvc.perform(post("/api/v1/admin/ministries")
            .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin", "admin"))
            .contentType(MediaType.APPLICATION_JSON)
            .content(ministryJson))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.slug").value("test-ministry"));
    }

    @Test
    void testAdminMinistryUpdate() throws Exception {
        // Create a ministry first
        Ministry ministry = new Ministry();
        ministry.setSlug("update-test");
        ministry.setTitleEnglish("Original Title");
        ministry.setDescriptionEnglish("Original Description");
        ministry.setIsPublished(false);
        ministry.setCreatedAt(LocalDateTime.now());
        ministry.setUpdatedAt(LocalDateTime.now());
        Ministry saved = ministryRepository.save(ministry);

        String updateJson = """
            {
                "slug": "update-test",
                "titleEnglish": "Updated Title",
                "descriptionEnglish": "Updated Description",
                "isPublished": true
            }
            """;

        mockMvc.perform(put("/api/v1/admin/ministries/" + saved.getId())
            .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin", "admin"))
            .contentType(MediaType.APPLICATION_JSON)
            .content(updateJson))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.titleEnglish").value("Updated Title"));
    }

    @Test
    void testAdminMinistryDelete() throws Exception {
        // Create a ministry
        Ministry ministry = new Ministry();
        ministry.setSlug("delete-test");
        ministry.setTitleEnglish("To Delete");
        ministry.setDescriptionEnglish("Will be deleted");
        ministry.setIsPublished(false);
        ministry.setCreatedAt(LocalDateTime.now());
        ministry.setUpdatedAt(LocalDateTime.now());
        Ministry saved = ministryRepository.save(ministry);

        mockMvc.perform(delete("/api/v1/admin/ministries/" + saved.getId())
            .with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic("admin", "admin")))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Ministry deleted"));
    }

    // Public Access Control Test
    @Test
    void testPublicApiDoesNotRequireAuth() throws Exception {
        mockMvc.perform(get("/api/v1/public/association"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicSearchEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/search?query=youth"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicContactForm() throws Exception {
        mockMvc.perform(post("/api/v1/public/contact/submit")
            .contentType(MediaType.APPLICATION_FORM_URLENCODED)
            .param("name", "Test User")
            .param("email", "test@example.com")
            .param("subject", "Test Subject")
            .param("message", "Test Message"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.message").value("Contact form submitted successfully"));
    }
}
