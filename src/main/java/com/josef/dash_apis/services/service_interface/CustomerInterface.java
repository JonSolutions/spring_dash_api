package com.josef.dash_apis.services.service_interface;

import com.josef.dash_apis.dtos.CustomerDTO;

import java.util.List;

public interface CustomerInterface {
    public CustomerDTO getCustomerById(Long id);
    public List<CustomerDTO> getAllCustomers();
    public CustomerDTO addCustomer(CustomerDTO customerDTO);
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDTO);
    public void deleteCustomer(Long id);
    public void deleteAllCustomers();
}
