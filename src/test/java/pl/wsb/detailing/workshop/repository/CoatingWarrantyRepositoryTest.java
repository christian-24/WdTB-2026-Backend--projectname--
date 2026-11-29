package pl.wsb.detailing.workshop.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.workshop.entity.CoatingWarranty;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CoatingWarrantyRepositoryTest {

    @Autowired
    private CoatingWarrantyRepository warranties;

    @Test
    @DisplayName("Gwarancje z przeglądem w podanym okresie, od najbliższego")
    void inspectionsInPeriod() {
        // data.sql: przeglądy 09.09.2027, 07.10.2027 i 04.11.2027; we wrześniu–październiku dwa
        assertThat(warranties.findByNextInspectionOnBetweenOrderByNextInspectionOnAsc(
                        LocalDate.of(2027, 9, 1), LocalDate.of(2027, 10, 31)))
                .extracting(CoatingWarranty::getCertificateNumber)
                .containsExactly("GW/2026/0003", "GW/2026/0005");
    }
}
