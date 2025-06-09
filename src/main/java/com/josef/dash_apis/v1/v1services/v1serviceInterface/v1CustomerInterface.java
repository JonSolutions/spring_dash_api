package com.josef.dash_apis.v1.v1services.v1serviceInterface;

import com.josef.dash_apis.v1.v1dtos.v1CustomerDTO;

import java.util.List;

public interface v1CustomerInterface {
    public v1CustomerDTO getCustomerById(Long id);
    public List<v1CustomerDTO> getAllCustomers();
    public v1CustomerDTO addCustomer(v1CustomerDTO v1CustomerDTO);
    public v1CustomerDTO updateCustomer(Long id, v1CustomerDTO v1CustomerDTO);
    public void deleteCustomer(Long id);
    public void deleteAllCustomers();
}
