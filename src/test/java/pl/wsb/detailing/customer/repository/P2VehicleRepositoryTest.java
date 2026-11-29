package pl.wsb.detailing.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.customer.entity.Vehicle;
import pl.wsb.detailing.workshop.entity.WorkOrderStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicles;

    @Test
    @DisplayName("P2 Które pojazdy mają co najmniej jedno zlecenie o podanym statusie (np. PICKED_UP)? Każdy pojazd tylko raz.")
    void p2VehiclesWithOrderInStatus() {
        List<Vehicle> found = vehicles.withOrderInStatus(WorkOrderStatus.PICKED_UP);

        // data.sql: odebrane zlecenia 11/001 i 09/002 (BMW DW 1234A) oraz 10/003 (Octavia DW 5K822); BMW tylko raz
        assertThat(found).extracting(Vehicle::getPlateNumber)
                .containsExactlyInAnyOrder("DW 1234A", "DW 5K822");
    }
}
