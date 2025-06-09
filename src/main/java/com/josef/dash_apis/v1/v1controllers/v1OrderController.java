package com.josef.dash_apis.v1.v1controllers;

import com.josef.dash_apis.v1.v1dtos.v1OrderDTO;
import com.josef.dash_apis.v1.v1services.v1serviceImpl.v1OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/orders")
@RequiredArgsConstructor
public class v1OrderController {

    private final v1OrderService v1OrderService;


    @Operation(summary = "Root endpoint test message")
    @GetMapping("")
    public ResponseEntity<String> getHelloApi() {
        String message = """
                Hello Josef!! Your Api works just fine. Possible endpoints include:
        """
                + "1. orders/all, \n"
                + "2. orders/{id}, \n"
                + "3. orders/add, \n"
                + "4. orders/update/{id}, \n"
                + "5. orders/delete/{id}, \n"
                + "6. orders/delete/all";
        return ResponseEntity.ok(message);
    }


    @Operation(summary = "Fetch an order by ID", responses = {
            @ApiResponse(responseCode = "200", description = "Order found"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<v1OrderDTO> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(v1OrderService.getOrderById(id));
    }


    @Operation(summary = "List all orders", responses = {
            @ApiResponse(responseCode = "200", description = "List of orders")
    })
    @GetMapping("/all")
    public ResponseEntity<List<v1OrderDTO>> getAllOrders() {
        return v1OrderService.getAllOrders() != null ? ResponseEntity.ok(v1OrderService.getAllOrders()) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Create a new order", responses = {
            @ApiResponse(responseCode = "200", description = "Order created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping("/add")
    public ResponseEntity<v1OrderDTO> addOrder(@RequestBody @Valid v1OrderDTO v1OrderDTO) {
        return v1OrderService.addOrder(v1OrderDTO) != null ? ResponseEntity.ok(v1OrderService.addOrder(v1OrderDTO)) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Create multiple new orders", responses = {
            @ApiResponse(responseCode = "200", description = "Orders created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping("/add/multiple")
    public ResponseEntity<List<v1OrderDTO>> addOrders(@RequestBody @Valid List<v1OrderDTO> v1OrderDTOS) {
        return v1OrderService.addOrders(v1OrderDTOS) != null ? ResponseEntity.ok(v1OrderService.addOrders(v1OrderDTOS)) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Update existing order", responses = {
            @ApiResponse(responseCode = "200", description = "Order updated"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<v1OrderDTO> updateOrder(@PathVariable Long id, @Valid v1OrderDTO v1OrderDTO) {
        return v1OrderService.updateOrder(id, v1OrderDTO) != null ? ResponseEntity.ok(v1OrderService.updateOrder(id, v1OrderDTO)) : ResponseEntity.notFound().build();
    }


    @Operation(summary = "Delete an order by ID", responses = {
            @ApiResponse(responseCode = "204", description = "Order deleted"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteOrder(Long id) {
        v1OrderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }


    @Operation(summary = "Delete all orders", responses = {
            @ApiResponse(responseCode = "204", description = "All orders deleted")
    })
    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllOrders() {
        v1OrderService.deleteAllOrders();
        return ResponseEntity.noContent().build();
    }

}
