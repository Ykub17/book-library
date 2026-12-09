
package mate.academy.booklibrary.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import mate.academy.booklibrary.AbstractIntegrationTest;
import mate.academy.booklibrary.dto.CategoryRequestDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(
        scripts = {"/sql/cleanup.sql", "/sql/insert-category.sql"},
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Sql(
        scripts = "/sql/cleanup.sql",
        executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD
)
class CategoryControllerTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    @WithMockUser(roles = "USER")
    void getAll_returnsCategories() throws Exception {
        mockMvc.perform(get("/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(9002))
                .andExpect(jsonPath("$[0].name").value("Test Category"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void getById_returnsCategory() throws Exception {
        mockMvc.perform(get("/categories/9002"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(9002))
                .andExpect(jsonPath("$.name").value("Test Category"))
                .andExpect(jsonPath("$.description").value("Category description"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void getById_notFound() throws Exception {
        mockMvc.perform(get("/categories/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void create_returnsCreatedCategory() throws Exception {
        CategoryRequestDto request = new CategoryRequestDto();
        request.setName("Created Category");
        request.setDescription("Created description");

        mockMvc.perform(post("/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Created Category"))
                .andExpect(jsonPath("$.description").value("Created description"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void create_invalidRequest_returnsBadRequest() throws Exception {
        CategoryRequestDto request = new CategoryRequestDto();
        request.setDescription("Description without a name");

        mockMvc.perform(post("/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "USER")
    void create_withoutAdminRole_returnsForbidden() throws Exception {
        CategoryRequestDto request = new CategoryRequestDto();
        request.setName("Forbidden Category");
        request.setDescription("Should not be created");

        mockMvc.perform(post("/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void update_returnsUpdatedCategory() throws Exception {
        CategoryRequestDto request = new CategoryRequestDto();
        request.setName("Updated Category");
        request.setDescription("Updated description");

        mockMvc.perform(put("/categories/9002")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(9002))
                .andExpect(jsonPath("$.name").value("Updated Category"))
                .andExpect(jsonPath("$.description").value("Updated description"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void delete_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/categories/9002"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void delete_notFound() throws Exception {
        mockMvc.perform(delete("/categories/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getBooksByCategoryId_returnsBooks() throws Exception {
        mockMvc.perform(get("/categories/9002/books"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getBooksByCategoryId_notFound() throws Exception {
        mockMvc.perform(get("/categories/999999/books"))
                .andExpect(status().isNotFound());
    }
}
