package pl.wsb.detailing.catalog.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.catalog.entity.ServiceCategory;
import pl.wsb.detailing.catalog.entity.ServiceOffering;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ServiceOfferingRepositoryTest {

    @Autowired
    private ServiceOfferingRepository offerings;

    @Test
    @DisplayName("Cennik kategorii zawiera aktywne usługi")
    void activeOfferingsOfCategory() {
        // data.sql: jedna usługa WASH, aktywna
        assertThat(offerings.findByCategoryAndActiveTrueOrderByBasePriceAsc(ServiceCategory.WASH))
                .extracting(ServiceOffering::getName)
                .containsExactly("Mycie detailingowe premium");
    }

    @Test
    @DisplayName("Usługa wycofana z cennika nie trafia do wyniku")
    void inactiveOfferingIsSkipped() {
        // data.sql: pranie tapicerki (INTERIOR) ma active = false
        assertThat(offerings.findByCategoryAndActiveTrueOrderByBasePriceAsc(ServiceCategory.INTERIOR)).isEmpty();
    }
}
