package pl.wsb.wypozyczalnia.rental.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Wypożyczenie przypisane do jednego klienta; klient może mieć wiele wypożyczeń. */
@Entity
@Table(name = "rental")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rental_number", nullable = false, unique = true, length = 30)
    private String rentalNumber;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "returned_date")
    private LocalDate returnedDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private RentalStatus status;

    @Column(name = "total_cost", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalCost;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @OneToMany(mappedBy = "rental")
    private List<RentalItem> items = new ArrayList<>();

    protected Rental() {
    }

    public Rental(String rentalNumber, LocalDate startDate, LocalDate dueDate,
                  LocalDate returnedDate, String status, BigDecimal totalCost, Customer customer) {
        this.rentalNumber = rentalNumber;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.returnedDate = returnedDate;
        this.status = RentalStatus.valueOf(status);
        this.totalCost = totalCost;
        this.customer = customer;
    }

    public Long getId() {
        return id;
    }

    public String getRentalNumber() {
        return rentalNumber;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public String getStatus() {
        return status.name();
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<RentalItem> getItems() {
        return List.copyOf(items);
    }
}
