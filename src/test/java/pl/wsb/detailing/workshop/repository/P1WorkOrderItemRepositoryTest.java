package pl.wsb.detailing.workshop.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.detailing.catalog.entity.ServiceCategory;
import pl.wsb.detailing.workshop.entity.WorkOrderItem;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1WorkOrderItemRepositoryTest {

    @Autowired
    private WorkOrderItemRepository items;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie pozycje zleceń dotyczą usług z podanej kategorii? Od najwyższej ceny jednostkowej.")
    void p1ItemsOfCategory() {
        List<WorkOrderItem> found = items.findByServiceOffering_CategoryOrderByUnitPriceDesc(ServiceCategory.CERAMIC);

        // data.sql: ceramika w zleceniach 001 i 10/003 (po 2200 zł), p1.sql: ceramika w zleceniu 002 za 2500 zł
        assertThat(found).hasSize(3);
        assertThat(found).allMatch(i -> i.getServiceOffering().getCategory() == ServiceCategory.CERAMIC);
        assertThat(found).extracting(WorkOrderItem::getUnitPrice)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("2500.00"), new BigDecimal("2200.00"), new BigDecimal("2200.00"));
        assertThat(found.get(0).getWorkOrder().getOrderNumber()).isEqualTo("ZL/2026/11/002");
    }
}
