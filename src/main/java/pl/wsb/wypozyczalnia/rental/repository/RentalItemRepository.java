package pl.wsb.wypozyczalnia.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.wypozyczalnia.rental.entity.RentalItem;

public interface RentalItemRepository extends JpaRepository<RentalItem, Long> {
}
