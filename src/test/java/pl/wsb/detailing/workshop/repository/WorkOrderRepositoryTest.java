package pl.wsb.detailing.workshop.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.workshop.entity.WorkOrder;
import pl.wsb.detailing.workshop.entity.WorkOrderStatus;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class WorkOrderRepositoryTest {

    @Autowired
    private WorkOrderRepository orders;

    @Test
    @DisplayName("Historia zleceń auta po numerze rejestracyjnym")
    void ordersOfVehicle() {
        // data.sql: BMW DW 1234A – folia we wrześniu i ceramika w listopadzie
        assertThat(orders.findByVehicle_PlateNumber("DW 1234A"))
                .extracting(WorkOrder::getOrderNumber)
                .containsExactlyInAnyOrder("ZL/2026/09/002", "ZL/2026/11/001");
    }

    @Test
    @DisplayName("Zlecenia detailera w danym statusie")
    void ordersOfDetailerInStatus() {
        // data.sql: Krystian prowadził dwa zlecenia, oba odebrane
        assertThat(orders.findByAssignedTo_EmailAndStatus("wrx81871@student.wroclaw.merito.pl", WorkOrderStatus.PICKED_UP))
                .extracting(WorkOrder::getOrderNumber)
                .containsExactlyInAnyOrder("ZL/2026/09/002", "ZL/2026/11/001");
    }
}
