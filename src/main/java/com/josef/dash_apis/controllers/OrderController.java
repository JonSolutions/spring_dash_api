package com.josef.dash_apis.controllers;

import com.josef.dash_apis.dtos.OrderDTO;
import com.josef.dash_apis.services.service_implementation.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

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
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @Operation(summary = "List all orders", responses = {
            @ApiResponse(responseCode = "200", description = "List of orders")
    })
    @GetMapping("/all")
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        return orderService.getAllOrders() != null ? ResponseEntity.ok(orderService.getAllOrders()) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Create a new order", responses = {
            @ApiResponse(responseCode = "200", description = "Order created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping("/add")
    public ResponseEntity<OrderDTO> addOrder(@RequestBody @Valid OrderDTO orderDTO) {
        return orderService.addOrder(orderDTO) != null ? ResponseEntity.ok(orderService.addOrder(orderDTO)) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Create multiple new orders", responses = {
            @ApiResponse(responseCode = "200", description = "Orders created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping("/add/multiple")
    public ResponseEntity<List<OrderDTO>> addOrders(@RequestBody @Valid List<OrderDTO> orderDTOs) {
        return orderService.addOrders(orderDTOs) != null ? ResponseEntity.ok(orderService.addOrders(orderDTOs)) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Update existing order", responses = {
            @ApiResponse(responseCode = "200", description = "Order updated"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    @PutMapping("/update/{id}")
    public ResponseEntity<OrderDTO> updateOrder(@PathVariable Long id, @Valid OrderDTO orderDTO) {
        return orderService.updateOrder(id, orderDTO) != null ? ResponseEntity.ok(orderService.updateOrder(id, orderDTO)) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Delete an order by ID", responses = {
            @ApiResponse(responseCode = "204", description = "Order deleted"),
            @ApiResponse(responseCode = "404", description = "Order not found")
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteOrder(Long id) {
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Delete all orders", responses = {
            @ApiResponse(responseCode = "204", description = "All orders deleted")
    })
    @DeleteMapping("/delete/all")
    public ResponseEntity<Void> deleteAllOrders() {
        orderService.deleteAllOrders();
        return ResponseEntity.noContent().build();
    }
}
