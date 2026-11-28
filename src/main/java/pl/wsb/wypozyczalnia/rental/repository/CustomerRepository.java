package pl.wsb.wypozyczalnia.rental.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.wypozyczalnia.rental.entity.Customer;

import java.time.LocalDate;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("""
            select distinct c
            from Rental r join r.customer c
            where r.dueDate between :fromDate and :toDate
            order by c.email
            """)
    List<Customer> findCustomersWithRentalsDueBetween(@Param("fromDate") LocalDate fromDate,
                                                      @Param("toDate") LocalDate toDate);
}
