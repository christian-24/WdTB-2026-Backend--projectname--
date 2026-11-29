package pl.wsb.detailing.customer.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.detailing.customer.entity.Customer;
import pl.wsb.detailing.customer.entity.CustomerSource;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customers;

    @Test
    @DisplayName("Klienci z Instagrama ze zgodą marketingową")
    void customersFromSourceWithConsent() {
        // data.sql: z Instagrama jest tylko Marek, ze zgodą
        assertThat(customers.findBySourceAndMarketingConsentTrue(CustomerSource.INSTAGRAM))
                .extracting(Customer::getFullName)
                .containsExactly("Marek Zieliński");
    }

    @Test
    @DisplayName("Klient bez zgody marketingowej nie trafia do wyniku")
    void customerWithoutConsentIsSkipped() {
        // data.sql: z polecenia jest tylko Katarzyna, bez zgody
        assertThat(customers.findBySourceAndMarketingConsentTrue(CustomerSource.REFERRAL)).isEmpty();
    }
}
