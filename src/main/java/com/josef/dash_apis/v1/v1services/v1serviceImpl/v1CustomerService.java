package com.josef.dash_apis.v1.v1services.v1serviceImpl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.josef.dash_apis.v1.v1dtos.v1CustomerDTO;
import com.josef.dash_apis.models.CustomerModel;
import com.josef.dash_apis.repositories.CustomerRepository;
import com.josef.dash_apis.v1.v1services.v1serviceInterface.v1CustomerInterface;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.josef.dash_apis.config.SecurityConfig.passwordEncoder;

@Service
public class v1CustomerService implements v1CustomerInterface {
    private final CustomerRepository customerRepository;

    public v1CustomerService(CustomerRepository customerRepository){this.customerRepository = customerRepository;}

    public v1CustomerDTO getCustomerById(Long id){
        if (!customerRepository.existsById(id)) {
            throw new RuntimeException("Customer not found");
        }
        return v1CustomerDTO.fromCustomerModel_toCustomerDTO(customerRepository.findByCustomerId(id));
    }

    public List<v1CustomerDTO> getAllCustomers(){
        return customerRepository.findAll().stream()
                .map(v1CustomerDTO::fromCustomerModel_toCustomerDTO)
                .collect(Collectors.toList());
    }

    public v1CustomerDTO addCustomer(v1CustomerDTO v1CustomerDTO){
        CustomerModel newCustomer = CustomerModel.fromCustomerDTO_toCustomerModel(v1CustomerDTO);
        newCustomer.setPassword(passwordEncoder().encode(v1CustomerDTO.getPassword()));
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
        return com.josef.dash_apis.v1.v1dtos.v1CustomerDTO.fromCustomerModel_toCustomerDTO(newCustomer);
    }

    public List<v1CustomerDTO> addCustomers(List<v1CustomerDTO> v1CustomerDTOList){
        List<v1CustomerDTO> customerDTOs = new ArrayList<>(List.of());
        for(v1CustomerDTO v1customerDTO : v1CustomerDTOList){
            customerDTOs.add(addCustomer(v1customerDTO));
        }
        return customerDTOs;
    }

    public v1CustomerDTO updateCustomer(Long id, v1CustomerDTO v1CustomerDTO){
        CustomerModel existingCustomer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer with ID " + id + " not found"));

        // Update the existing customer's fields
        existingCustomer.setCompanyName(v1CustomerDTO.getCompanyName());
        existingCustomer.setContactName(v1CustomerDTO.getContactName());
        existingCustomer.setContactTitle(v1CustomerDTO.getContactTitle());
        existingCustomer.setAddress(v1CustomerDTO.getAddress());
        existingCustomer.setCity(v1CustomerDTO.getCity());
        existingCustomer.setRegion(v1CustomerDTO.getRegion());
        existingCustomer.setPostalCode(v1CustomerDTO.getPostalCode());
        existingCustomer.setCountry(v1CustomerDTO.getCountry());
        existingCustomer.setPhone(v1CustomerDTO.getPhone());
        existingCustomer.setEmail(v1CustomerDTO.getEmail());
        existingCustomer.setCreditLimit(v1CustomerDTO.getCreditLimit());
        existingCustomer.setCustomerType(v1CustomerDTO.getCustomerType());

        customerRepository.save(existingCustomer);
        return v1CustomerDTO.fromCustomerModel_toCustomerDTO(existingCustomer);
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
