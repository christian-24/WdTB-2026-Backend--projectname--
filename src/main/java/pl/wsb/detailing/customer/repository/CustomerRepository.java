package pl.wsb.detailing.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.detailing.customer.entity.Customer;
import pl.wsb.detailing.customer.entity.CustomerSource;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // klienci z danego źródła, którzy zgodzili się na marketing (np. kampania na Instagramie)
    List<Customer> findBySourceAndMarketingConsentTrue(CustomerSource source);
}
