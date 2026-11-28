-- Kategorie narzędzi i pozycje wypożyczeń uzupełniają dane z data.sql.
insert into category (code, name, description, active) values
    ('WIERTARKI', 'Wiertarki i wkrętarki', 'Narzędzia do wiercenia i wkręcania', true),
    ('UDAROWE', 'Narzędzia udarowe', 'Narzędzia do wiercenia w betonie i kucia', true),
    ('SZLIFIERKI', 'Szlifierki', 'Narzędzia do szlifowania powierzchni', true);

update tool set category_id = (select id from category where code = 'WIERTARKI')
where inventory_number = 'NAR-001';
update tool set category_id = (select id from category where code = 'UDAROWE')
where inventory_number = 'NAR-002';
update tool set category_id = (select id from category where code = 'SZLIFIERKI')
where inventory_number = 'NAR-003';

insert into user_account (email, display_name, role, created_at)
select email, concat(first_name, ' ', last_name), 'USER', current_timestamp
from customer
where email = 'anna@example.com';

update customer set user_account_id = (select id from user_account where email = 'anna@example.com')
where email = 'anna@example.com';

insert into rental_item (rental_id, tool_id, daily_rate_at_rental, rental_days, returned_date)
select r.id, t.id, demo.daily_rate, demo.rental_days, r.returned_date
from (values
    ('WYP-2026-001', 'NAR-001', 45.00, 3),
    ('WYP-2026-002', 'NAR-003', 35.00, 2),
    ('WYP-2026-003', 'NAR-002', 55.00, 1)
) demo(rental_number, inventory_number, daily_rate, rental_days)
join rental r on r.rental_number = demo.rental_number
join tool t on t.inventory_number = demo.inventory_number;
