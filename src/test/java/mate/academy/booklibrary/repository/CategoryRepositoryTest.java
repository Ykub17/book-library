package mate.academy.booklibrary.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import mate.academy.booklibrary.AbstractIntegrationTest;
import mate.academy.booklibrary.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class CategoryRepositoryTest extends AbstractIntegrationTest {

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
        long initialCount = categoryRepository.count();

        Category category = new Category();
        category.setName("Science");
        category.setDescription("Science books");
        categoryRepository.save(category);

        List<Category> categories = categoryRepository.findAll();

        assertThat(categories).hasSize((int) initialCount + 1);
        assertThat(categories)
                .extracting(Category::getName)
                .contains("Science");
    }
}
