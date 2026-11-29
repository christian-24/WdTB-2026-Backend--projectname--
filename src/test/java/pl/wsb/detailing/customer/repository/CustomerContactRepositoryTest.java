package pl.wsb.detailing.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.customer.entity.CustomerContact;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CustomerContactRepositoryTest {

    @Autowired
    private CustomerContactRepository contacts;

    @Test
    @DisplayName("Historia kontaktów z klientem, od najnowszego")
    void contactHistoryNewestFirst() {
        // data.sql: klient 3 (TL Transport) – mail 10.11 i telefon 12.11
        assertThat(contacts.findByCustomer_IdOrderByContactedAtDesc(3L))
                .extracting(CustomerContact::getSubject)
                .containsExactly("Odwołanie prania tapicerki", "Oferta na ceramikę dla floty");
    }

    @Test
    @DisplayName("Kontakty do ponowienia najpóźniej w podanym dniu")
    void followUpsDueByDay() {
        // data.sql: follow-upy 19.11, 24.11 i 26.11; do 24.11 włącznie są dwa
        assertThat(contacts.findByFollowUpOnLessThanEqual(LocalDate.of(2026, 11, 24)))
                .extracting(CustomerContact::getFollowUpOn)
                .containsExactlyInAnyOrder(LocalDate.of(2026, 11, 19), LocalDate.of(2026, 11, 24));
    }
}
