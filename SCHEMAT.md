# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 · kolumny: 37 · relacje: 4 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| category | Category | 5 | — |
| customer | Customer | 6 | user_account_id |
| rental | Rental | 8 | customer_id |
| rental_item | RentalItem | 6 | rental_id, tool_id |
| tool | Tool | 7 | category_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    category {
        Long id PK
        boolean active
        String code
        String description
        String name
    }
    customer {
        Long id PK
        String email
        String first_name
        String last_name
        String phone
        Long user_account_id FK
    }
    rental {
        Long id PK
        Long customer_id FK
        LocalDate due_date
        String rental_number
        LocalDate returned_date
        LocalDate start_date
        RentalStatus status
        BigDecimal total_cost
    }
    rental_item {
        Long id PK
        BigDecimal daily_rate_at_rental
        int rental_days
        Long rental_id FK
        LocalDate returned_date
        Long tool_id FK
    }
    tool {
        Long id PK
        String brand
        Long category_id FK
        BigDecimal daily_rate
        String inventory_number
        String name
        boolean technically_available
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    category |o--o{ tool : "category_id"
    customer ||--o{ rental : "customer_id"
    rental ||--o{ rental_item : "rental_id"
    tool ||--o{ rental_item : "tool_id"
    user_account |o--o| customer : "user_account_id"
```
