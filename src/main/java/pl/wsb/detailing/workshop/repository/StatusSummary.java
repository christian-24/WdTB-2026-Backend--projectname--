package pl.wsb.detailing.workshop.repository;

import pl.wsb.detailing.workshop.entity.WorkOrderStatus;

import java.math.BigDecimal;

/** Jeden wiersz zestawienia P3: status zlecenia, liczba zleceń i ich łączna wartość. */
public interface StatusSummary {

    WorkOrderStatus getStatus();

    long getOrders();

    BigDecimal getTotalValue();
}
