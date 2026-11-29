package pl.wsb.detailing.workshop.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.workshop.entity.WorkOrderStatus;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3WorkOrderRepositoryTest {

    @Autowired
    private WorkOrderRepository orders;

    @Test
    @DisplayName("P3 Ile zleceń i jaka łączna wartość przypada na każdy status zlecenia? Od największej sumy.")
    void p3SummaryByStatus() {
        List<StatusSummary> summary = orders.summaryByStatus();

        // data.sql: PICKED_UP 3 zlecenia (2380 + 4500 + 1980), pozostałe statusy po jednym zleceniu
        assertThat(summary).extracting(StatusSummary::getStatus).containsExactly(
                WorkOrderStatus.PICKED_UP, WorkOrderStatus.CONFIRMED, WorkOrderStatus.IN_PROGRESS,
                WorkOrderStatus.CANCELLED, WorkOrderStatus.NEW);
        assertThat(summary).extracting(StatusSummary::getOrders).containsExactly(3L, 1L, 1L, 1L, 1L);
        assertThat(summary).extracting(StatusSummary::getTotalValue)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("8860.00"), new BigDecimal("4500.00"), new BigDecimal("900.00"),
                        new BigDecimal("450.00"), new BigDecimal("180.00"));
    }
}
