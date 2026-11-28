package pl.wsb.wypozyczalnia.rental.repository;

import java.math.BigDecimal;

public interface CustomerRentalSummary {

    String getCustomerEmail();

    long getRentalCount();

    BigDecimal getTotalValue();
}
