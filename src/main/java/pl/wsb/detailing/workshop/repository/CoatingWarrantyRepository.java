package pl.wsb.detailing.workshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.detailing.workshop.entity.CoatingWarranty;

import java.time.LocalDate;
import java.util.List;

public interface CoatingWarrantyRepository extends JpaRepository<CoatingWarranty, Long> {

    // gwarancje z przeglądem w podanym okresie: do kogo zadzwonić z przypomnieniem
    List<CoatingWarranty> findByNextInspectionOnBetweenOrderByNextInspectionOnAsc(LocalDate from, LocalDate to);
}
