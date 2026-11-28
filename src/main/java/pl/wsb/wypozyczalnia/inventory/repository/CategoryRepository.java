package pl.wsb.wypozyczalnia.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.wypozyczalnia.inventory.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
