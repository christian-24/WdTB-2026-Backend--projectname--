package pl.wsb.detailing.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.detailing.catalog.entity.ServiceCategory;
import pl.wsb.detailing.catalog.entity.ServiceOffering;

import java.util.List;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, Long> {

    // aktualny cennik danej kategorii, od najtańszej usługi
    List<ServiceOffering> findByCategoryAndActiveTrueOrderByBasePriceAsc(ServiceCategory category);
}
