package com.josef.dash_apis.jwtAuth.services;

import com.josef.dash_apis.jwtAuth.models.CustomUserDetails;
import com.josef.dash_apis.models.CustomerModel;
import com.josef.dash_apis.repositories.CustomerRepository;
import lombok.Locked;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final CustomerRepository customerRepository;

    @Autowired
    public CustomUserDetailsService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        CustomerModel customer = customerRepository.findByEmail(username);
        return new CustomUserDetails(customer);
    }
}
