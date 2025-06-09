package com.josef.dash_apis.v1.v1controllers;

import com.josef.dash_apis.v1.v1dtos.v1CustomerDTO;
import com.josef.dash_apis.v1.v1services.v1serviceImpl.v1CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/customers")
@Tag(name = "Customer Controller", description = "Operations on customers")
public class v1CustomerController {

    private final v1CustomerService v1CustomerService;
    public v1CustomerController(v1CustomerService v1CustomerService) {
        this.v1CustomerService = v1CustomerService;
    }


    @Operation(summary = "Fetch a customer by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Customer found"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable Long id) {
            return ResponseEntity.ok(v1CustomerService.getCustomerById(id));
    }


    @Operation(summary = "List all customers", responses = {
            @ApiResponse(responseCode = "200", description = "List of customers")
    })
    @GetMapping("/all")
    public ResponseEntity<?> getAllCustomers() {
        return v1CustomerService.getAllCustomers() != null ? ResponseEntity.ok(v1CustomerService.getAllCustomers()) : ResponseEntity.notFound().build();
    }


    @PostMapping("/add")
    @Operation(summary = "Create a new customer", responses = {
            @ApiResponse(responseCode = "200", description = "Customer created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    public ResponseEntity<?> addNewCustomer(@RequestBody @Valid v1CustomerDTO v1CustomerDTO) {
        return ResponseEntity.ok(v1CustomerService.addCustomer(v1CustomerDTO));
    }

    @Operation(summary = "Adds multiple customers simultaneously", responses = {
            @ApiResponse(responseCode = "201", description = "Customers created"),
            @ApiResponse(responseCode = "400", description = "Invalid Request body")
    })
    @PostMapping("/add/multiple")
    public List<v1CustomerDTO> addCustomers(@RequestBody List<v1CustomerDTO> v1CustomerDTOList) {
        return v1CustomerService.addCustomers(v1CustomerDTOList);
    }

    @Operation(summary = "Update existing customer", responses = {
            @ApiResponse(responseCode = "200", description = "Customer updated"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Long id, @RequestBody @Valid v1CustomerDTO v1CustomerDTO) {
        return ResponseEntity.ok(v1CustomerService.updateCustomer(id, v1CustomerDTO));
    }


    @Operation(summary = "Delete a customer by ID", responses = {
            @ApiResponse(responseCode = "204", description = "Customer deleted"),
            @ApiResponse(responseCode = "404", description = "Customer not found")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        v1CustomerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(summary = "Delete all customers", responses = {
            @ApiResponse(responseCode = "204", description = "All customers deleted")
    })
    @DeleteMapping("/delete/all")
    public ResponseEntity<?> deleteAllCustomers() {
        v1CustomerService.deleteAllCustomers();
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
