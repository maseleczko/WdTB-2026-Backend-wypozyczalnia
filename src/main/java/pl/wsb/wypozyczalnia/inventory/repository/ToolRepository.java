package pl.wsb.wypozyczalnia.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.wypozyczalnia.inventory.entity.Tool;

public interface ToolRepository extends JpaRepository<Tool, Long> {
}
