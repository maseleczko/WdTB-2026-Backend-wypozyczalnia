-- Pozycje dla przykładowych wypożyczeń i narzędzi z data.sql.
insert into rental_item (rental_id, tool_id, daily_rate_at_rental, rental_days, returned_date)
select r.id, t.id, demo.daily_rate, demo.rental_days, r.returned_date
from (values
    ('WYP-2026-001', 'NAR-001', 45.00, 3),
    ('WYP-2026-002', 'NAR-003', 35.00, 2),
    ('WYP-2026-003', 'NAR-002', 55.00, 1)
) demo(rental_number, inventory_number, daily_rate, rental_days)
join rental r on r.rental_number = demo.rental_number
join tool t on t.inventory_number = demo.inventory_number;
