package mate.academy.booklibrary.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.List;
import mate.academy.booklibrary.AbstractIntegrationTest;
import mate.academy.booklibrary.dto.CreateBookRequestDto;
import mate.academy.booklibrary.dto.UpdateBookRequestDto;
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
        scripts = {"/sql/cleanup.sql", "/sql/insert-book.sql"},
        executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD
)
@Sql(
        scripts = "/sql/cleanup.sql",
        executionPhase = Sql.ExecutionPhase.AFTER_TEST_METHOD
)
class BookControllerTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    @WithMockUser(roles = "USER")
    void getAll_returnsBooks() throws Exception {
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id").value(9001))
                .andExpect(jsonPath("$.content[0].title").value("Test Book"));
    }

    @Test
    @WithMockUser(roles = "USER")
    void getBookById_notFound() throws Exception {
        mockMvc.perform(get("/books/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createBook_returnsCreatedBook() throws Exception {
        CreateBookRequestDto request = new CreateBookRequestDto();
        request.setTitle("Created Book");
        request.setAuthor("Created Author");
        request.setIsbn("9789000000002");
        request.setPrice(new BigDecimal("25.99"));
        request.setCategoryIds(List.of(9001L));

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Created Book"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createBook_invalidRequest_returnsBadRequest() throws Exception {
        CreateBookRequestDto request = new CreateBookRequestDto();

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @WithMockUser(roles = "USER")
    void createBook_withoutAdminRole_returnsForbidden() throws Exception {
        CreateBookRequestDto request = new CreateBookRequestDto();
        request.setTitle("Forbidden Book");
        request.setAuthor("Test Author");
        request.setIsbn("9789000000003");
        request.setPrice(new BigDecimal("19.99"));
        request.setCategoryIds(List.of(9001L));

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void updateBook_returnsUpdatedBook() throws Exception {
        UpdateBookRequestDto request = new UpdateBookRequestDto();
        request.setTitle("Updated Book");
        request.setAuthor("Updated Author");
        request.setIsbn("9789000000004");
        request.setPrice(new BigDecimal("29.99"));
        request.setCategoryIds(List.of(9001L));

        mockMvc.perform(put("/books/9001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated Book"));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void deleteBook_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/books/9001"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void deleteBook_notFound() throws Exception {
        mockMvc.perform(delete("/books/999999"))
                .andExpect(status().isNotFound());
    }
}

