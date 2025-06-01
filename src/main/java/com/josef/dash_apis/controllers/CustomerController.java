package com.josef.dash_apis.controllers;

import com.josef.dash_apis.dtos.CustomerDTO;
import com.josef.dash_apis.services.service_implementation.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@Tag(name = "Customer Controller", description = "Operations on customers")
public class CustomerController {

    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Operation(summary = "Fetch a customer by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Customer found"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomer(@PathVariable Long id) {
            return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    @Operation(summary = "List all customers", responses = {
            @ApiResponse(responseCode = "200", description = "List of customers")
    })
    @GetMapping("/all")
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        return customerService.getAllCustomers() != null ? ResponseEntity.ok(customerService.getAllCustomers()) : ResponseEntity.notFound().build();
    }


    @PostMapping("/add")
    @Operation(summary = "Create a new customer", responses = {
            @ApiResponse(responseCode = "200", description = "Customer created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    public ResponseEntity<CustomerDTO> addNewCustomer(@RequestBody @Valid CustomerDTO customerDTO) {
        return ResponseEntity.ok(customerService.addCustomer(customerDTO));
    }

    @Operation(summary = "Update existing customer", responses = {
            @ApiResponse(responseCode = "200", description = "Customer updated"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(@PathVariable Long id, @RequestBody @Valid CustomerDTO customerDTO) {
        return ResponseEntity.ok(customerService.updateCustomer(id, customerDTO));
    }

    @Operation(summary = "Delete a customer by ID", responses = {
            @ApiResponse(responseCode = "204", description = "Customer deleted"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Delete all customers", responses = {
            @ApiResponse(responseCode = "204", description = "All customers deleted")
    })
    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllCustomers() {
        customerService.deleteAllCustomers();
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Root endpoint test message")
    @GetMapping("")
    public ResponseEntity<String> getHelloApi() {
        String message = """
                Hello Josef!! Your Api works just fine. Possible endpoints include:
                1. customers/all,
                2. customers/{id},
                3. customers/add,
                4. customers/update/{id},
                5. customers/delete/{id},
                6. customers/delete/all""";
        return ResponseEntity.ok(message);
    }
}
