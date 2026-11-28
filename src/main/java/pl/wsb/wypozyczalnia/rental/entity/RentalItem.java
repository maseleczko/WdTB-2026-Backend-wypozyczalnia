package pl.wsb.wypozyczalnia.rental.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import pl.wsb.wypozyczalnia.inventory.entity.Tool;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Egzemplarz narzędzia ujęty w wypożyczeniu razem ze stawką i datą zwrotu. */
@Entity
@Table(name = "rental_item", uniqueConstraints = @UniqueConstraint(columnNames = {"rental_id", "tool_id"}))
public class RentalItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rental_id", nullable = false)
    private Rental rental;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tool_id", nullable = false)
    private Tool tool;

    @Column(name = "daily_rate_at_rental", nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyRateAtRental;

    @Column(name = "rental_days", nullable = false)
    private int rentalDays;

    @Column(name = "returned_date")
    private LocalDate returnedDate;

    protected RentalItem() {
    }

    public RentalItem(Rental rental, Tool tool, BigDecimal dailyRateAtRental, int rentalDays,
                      LocalDate returnedDate) {
        this.rental = rental;
        this.tool = tool;
        this.dailyRateAtRental = dailyRateAtRental;
        this.rentalDays = rentalDays;
        this.returnedDate = returnedDate;
    }

    public Long getId() {
        return id;
    }

    public Rental getRental() {
        return rental;
    }

    public Tool getTool() {
        return tool;
    }

    public BigDecimal getDailyRateAtRental() {
        return dailyRateAtRental;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }
}
