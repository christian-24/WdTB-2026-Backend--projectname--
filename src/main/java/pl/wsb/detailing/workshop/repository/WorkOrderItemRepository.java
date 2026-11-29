package pl.wsb.detailing.workshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.detailing.catalog.entity.ServiceCategory;
import pl.wsb.detailing.workshop.entity.WorkOrderItem;

import java.util.List;

public interface WorkOrderItemRepository extends JpaRepository<WorkOrderItem, Long> {

    // P1: pozycje zleceń z usługami danej kategorii (przez relację serviceOffering), od najwyższej ceny jednostkowej
    List<WorkOrderItem> findByServiceOffering_CategoryOrderByUnitPriceDesc(ServiceCategory category);
}
