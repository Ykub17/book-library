package mate.academy.booklibrary.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import mate.academy.booklibrary.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class CategoryRepositoryTest {
    @Container
    static final MySQLContainer<?> MYSQL =
            new MySQLContainer<>("mysql:8.0.46")
                    .withDatabaseName("book_library")
                    .withUsername("test")
                    .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", MYSQL::getJdbcUrl);
        registry.add("spring.datasource.username", MYSQL::getUsername);
        registry.add("spring.datasource.password", MYSQL::getPassword);
    }

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void save_validCategory_returnsSavedCategory() {
        Category category = new Category();
        category.setName("Fantasy");
        category.setDescription("Fantasy books");

        Category savedCategory = categoryRepository.save(category);

        assertThat(savedCategory.getId()).isNotNull();
        assertThat(savedCategory.getName()).isEqualTo("Fantasy");
    }

    @Test
    void findAll_returnsAllCategories() {
        Category category = new Category();
        category.setName("Science");
        category.setDescription("Science books");
        categoryRepository.save(category);

        List<Category> categories = categoryRepository.findAll();

        assertThat(categories).hasSize(1);
        assertThat(categories.get(0).getName()).isEqualTo("Science");
    }
}

