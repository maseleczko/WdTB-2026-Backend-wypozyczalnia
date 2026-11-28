package pl.wsb.wypozyczalnia.rental.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3RentalRepositoryTest {

    @Autowired
    private RentalRepository rentals;

    @Test
    @DisplayName("P3 Ile wypożyczeń ma każdy klient z wypożyczeniami i jaka jest ich łączna wartość?")
    void p3RentalSummaryPerCustomer() {
        assertThat(rentals.summarizeRentalsByCustomer())
                .extracting(CustomerRentalSummary::getCustomerEmail, CustomerRentalSummary::getRentalCount,
                        CustomerRentalSummary::getTotalValue)
                .containsExactly(
                        tuple("anna@example.com", 2L, new BigDecimal("190.00")),
                        tuple("jan@example.com", 1L, new BigDecimal("70.00")));
    }
}
