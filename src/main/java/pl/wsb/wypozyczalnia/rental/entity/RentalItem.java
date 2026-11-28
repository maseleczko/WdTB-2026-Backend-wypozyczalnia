package pl.wsb.wypozyczalnia.rental.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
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

    @Embedded
    private RentalRate rate;

    @Column(name = "returned_date")
    private LocalDate returnedDate;

    protected RentalItem() {
    }

    public RentalItem(Rental rental, Tool tool, RentalRate rate, LocalDate returnedDate) {
        this.rental = rental;
        this.tool = tool;
        this.rate = rate;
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

    public RentalRate getRate() {
        return rate;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }
}
