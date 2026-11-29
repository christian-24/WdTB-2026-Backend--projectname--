package pl.wsb.detailing.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.detailing.customer.entity.Vehicle;
import pl.wsb.detailing.workshop.entity.WorkOrderStatus;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // P2: auta z co najmniej jednym zleceniem w danym statusie; każde auto raz, mimo kilku pasujących zleceń
    @Query("""
            select distinct v
            from WorkOrder w join w.vehicle v
            where w.status = :status
            """)
    List<Vehicle> withOrderInStatus(@Param("status") WorkOrderStatus status);
}
