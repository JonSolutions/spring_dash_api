package com.josef.dash_apis.services.service_implementation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.josef.dash_apis.dtos.CustomerDTO;
import com.josef.dash_apis.models.CustomerModel;
import com.josef.dash_apis.repositories.CustomerRepository;
import com.josef.dash_apis.services.service_interface.CustomerInterface;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService implements CustomerInterface {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){this.customerRepository = customerRepository;}

    public CustomerDTO getCustomerById(Long id){
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found");
        }
        return CustomerDTO.fromCustomerModel_toCustomerDTO(customerRepository.findByCustomerId(id));
    }

    public List<CustomerDTO> getAllCustomers(){
        return customerRepository.findAll().stream()
                .map(CustomerDTO::fromCustomerModel_toCustomerDTO)
                .collect(Collectors.toList());
    }

    public CustomerDTO addCustomer(CustomerDTO customerDTO){
        CustomerModel newCustomer = CustomerModel.fromCustomerDTO_toCustomerModel(customerDTO);
        customerRepository.save(newCustomer);
        try {
            try {
                File file = new File("customer_data.txt");
            } catch (Exception e) {
                System.out.println("File already exists");
            }
            try(FileWriter fw = new FileWriter("customer_data.txt", true)){
                BufferedWriter writer = new BufferedWriter(fw);
                ObjectMapper objectMapper = new ObjectMapper();
                objectMapper.registerModule(new JavaTimeModule());
                writer.write(objectMapper.writeValueAsString(newCustomer) + "\n");
                writer.close();
                System.out.println("Customer data successfully written to file");
            } catch (IOException e) {
                System.out.println("Error writing to file");
                throw new RuntimeException(e);
            }
        }catch (Exception e){e.printStackTrace();}
        return CustomerDTO.fromCustomerModel_toCustomerDTO(newCustomer);
    }

    public CustomerDTO updateCustomer(Long id,CustomerDTO customerDTO){
        CustomerModel existingCustomer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer with ID " + id + " not found"));

        // Update the existing customer's fields
        existingCustomer.setCompanyName(customerDTO.getCompanyName());
        existingCustomer.setContactName(customerDTO.getContactName());
        existingCustomer.setContactTitle(customerDTO.getContactTitle());
        existingCustomer.setAddress(customerDTO.getAddress());
        existingCustomer.setCity(customerDTO.getCity());
        existingCustomer.setRegion(customerDTO.getRegion());
        existingCustomer.setPostalCode(customerDTO.getPostalCode());
        existingCustomer.setCountry(customerDTO.getCountry());
        existingCustomer.setPhone(customerDTO.getPhone());
        existingCustomer.setEmail(customerDTO.getEmail());
        existingCustomer.setCreditLimit(customerDTO.getCreditLimit());
        existingCustomer.setCustomerType(customerDTO.getCustomerType());

        customerRepository.save(existingCustomer);
        return CustomerDTO.fromCustomerModel_toCustomerDTO(existingCustomer);
    }

    public void deleteCustomer(Long id){
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found");
        }
        customerRepository.deleteById(id);
    }

    public void deleteAllCustomers(){
        customerRepository.deleteAll();
    }
}
