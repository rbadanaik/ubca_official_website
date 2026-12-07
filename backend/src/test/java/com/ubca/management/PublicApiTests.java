package com.ubca.management;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
class PublicApiTests {

    @Autowired
    private MockMvc mockMvc;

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
    void testPublicProjectsEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/projects"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicMissionOutreachEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/mission-outreach"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicHomeComposite() throws Exception {
        mockMvc.perform(get("/api/v1/public/home"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicSearchEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/search?query=test"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicContactInfoEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/contact"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicContactSubmit() throws Exception {
        mockMvc.perform(post("/api/v1/public/contact/submit")
            .param("name", "Test User")
            .param("email", "test@ubca.org")
            .param("phone", "9999999999")
            .param("subject", "Test Subject")
            .param("message", "Test Message"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicChurchesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/churches"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicResourcesEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/resources"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicGalleryAlbumsEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/gallery/albums"))
            .andExpect(status().isOk());
    }

    @Test
    void testPublicAssociationEndpoint() throws Exception {
        mockMvc.perform(get("/api/v1/public/association"))
            .andExpect(status().isOk());
    }
}
