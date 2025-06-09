package com.josef.dash_apis.repositories;

import com.josef.dash_apis.models.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerModel, Long> {
    CustomerModel findByCustomerId(Long id);
    CustomerModel findByEmail(String email);
}
