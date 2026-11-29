-- P1: w data.sql obie pozycje z ceramiką mają tę samą cenę (2200 zł), więc kolejność nie byłaby sprawdzona.
-- Dodatkowa pozycja: ceramika do zlecenia 2 (Octavia floty) w wyższej cenie.
insert into work_order_item (work_order_id, service_offering_id, quantity, unit_price, discount_percent) values
    (2, 3, 1, 2500.00, 0);
