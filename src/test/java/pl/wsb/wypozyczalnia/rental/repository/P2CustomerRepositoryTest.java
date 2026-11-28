package pl.wsb.wypozyczalnia.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.wypozyczalnia.rental.entity.Customer;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("P2 Którzy klienci mają wypożyczenia z terminem zwrotu w podanym okresie?")
    void p2CustomersWithRentalsDueInPeriod() {
        LocalDate firstDueDate = LocalDate.of(2026, 10, 23);
        LocalDate lastDueDate = LocalDate.of(2026, 10, 26);

        assertThat(customers.findCustomersWithRentalsDueBetween(firstDueDate, lastDueDate))
                .extracting(Customer::getEmail)
                .containsExactly("anna@example.com", "jan@example.com");

        assertThat(customers.findCustomersWithRentalsDueBetween(firstDueDate, firstDueDate))
                .extracting(Customer::getEmail)
                .containsExactly("jan@example.com");

        LocalDate dayWithoutRentalsDue = firstDueDate.plusDays(1);
        assertThat(customers.findCustomersWithRentalsDueBetween(dayWithoutRentalsDue, dayWithoutRentalsDue))
                .isEmpty();
    }
}
