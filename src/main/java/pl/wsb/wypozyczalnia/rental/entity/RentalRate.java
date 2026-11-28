package pl.wsb.wypozyczalnia.rental.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;

/** Stawka ustalona dla pozycji wypożyczenia i liczba rozliczonych dób. */
@Embeddable
public class RentalRate {

    @Column(name = "daily_rate_at_rental", nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @Column(name = "rental_days", nullable = false)
    private int rentalDays;

    protected RentalRate() {
    }

    public RentalRate(BigDecimal dailyRate, int rentalDays) {
        this.dailyRate = dailyRate;
        this.rentalDays = rentalDays;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public int getRentalDays() {
        return rentalDays;
    }
}
