package mate.academy.booklibrary.repository;

import mate.academy.booklibrary.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
