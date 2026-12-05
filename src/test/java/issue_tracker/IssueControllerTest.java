package issue_tracker;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.http.MediaType;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import org.springframework.security.test.context.support.WithMockUser;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@WithMockUser
public class IssueControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllIssuesTest() throws Exception {
        mockMvc.perform(get("/api/issues").principal(() -> "testuser2"))
        .andExpect(status().isOk());
    }

    @Test
void getAllIssuesEmptyTest() throws Exception {
    mockMvc.perform(get("/api/issues").principal(() -> "testuser2"))
        .andExpect(status().isOk());
}

@Test
void createIssueTest() throws Exception {
    String issueJson = """
            {
                "title": "Login issue",
                "description": "Unable to login",
                "status": "OPEN",
                "priority": "HIGH"
            }
            """;

    mockMvc.perform(post("/api/issues").principal(() -> "testuser2")
            .contentType(MediaType.APPLICATION_JSON)
            .content(issueJson))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Login issue")));
}

@Test
void getIssueByIdNotFoundTest() throws Exception {
    mockMvc.perform(get("/api/issues/999999").principal(() -> "testuser2"))
            .andExpect(status().isNotFound());
}
@Test
void deleteIssueTest() throws Exception {
    mockMvc.perform(delete("/api/issues/999999").principal(() -> "testuser2"))
            .andExpect(status().isNotFound());
}

@Test
void updateIssueTest() throws Exception {
    String issueJson = """
            {
                "title": "Updated login issue",
                "description": "Updated description",
                "status": "OPEN",
                "priority": "HIGH"
            }
            """;

    mockMvc.perform(put("/api/issues/999999").principal(() -> "testuser2")
            .contentType(MediaType.APPLICATION_JSON)
            .content(issueJson))
            .andExpect(status().isNotFound());
}
}
    

