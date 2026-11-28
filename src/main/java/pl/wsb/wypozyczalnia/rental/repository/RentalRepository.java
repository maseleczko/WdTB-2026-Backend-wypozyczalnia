package pl.wsb.wypozyczalnia.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.wypozyczalnia.rental.entity.Rental;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByCustomer_EmailOrderByStartDateDescRentalNumberAsc(String email);

    @Query("""
            select c.email as customerEmail, count(r) as rentalCount, sum(r.totalCost) as totalValue
            from Rental r join r.customer c
            group by c.email
            order by sum(r.totalCost) desc, c.email
            """)
    List<CustomerRentalSummary> summarizeRentalsByCustomer();
}
