package pl.wsb.wypozyczalnia.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.wypozyczalnia.rental.entity.Rental;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @DisplayName("P1 Jakie wypożyczenia ma klient o podanym adresie e-mail, od najnowszego?")
    void p1RentalsOfCustomer() {
        assertThat(rentals.findByCustomer_EmailOrderByStartDateDescRentalNumberAsc("anna@example.com"))
                .extracting(Rental::getRentalNumber)
                .containsExactly("WYP-2026-003", "WYP-2026-001");
    }
}
