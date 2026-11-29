package pl.wsb.detailing.workshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.detailing.workshop.entity.WorkOrder;
import pl.wsb.detailing.workshop.entity.WorkOrderStatus;

import java.util.List;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    // historia zleceń auta po numerze rejestracyjnym (przez relację vehicle)
    List<WorkOrder> findByVehicle_PlateNumber(String plateNumber);

    // zlecenia detailera w danym statusie (przez relację assignedTo → user_account)
    List<WorkOrder> findByAssignedTo_EmailAndStatus(String email, WorkOrderStatus status);

    // P3: ile zleceń i za ile w każdym statusie, od największej łącznej wartości
    @Query("""
            select w.status as status, count(w) as orders, sum(w.totalPrice) as totalValue
            from WorkOrder w
            group by w.status
            order by sum(w.totalPrice) desc
            """)
    List<StatusSummary> summaryByStatus();
}
