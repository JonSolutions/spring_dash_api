package com.josef.dash_apis.services.service_implementation;

import com.josef.dash_apis.dtos.OrderDTO;
import com.josef.dash_apis.models.OrderModel;
import com.josef.dash_apis.repositories.OrderRepository;
import com.josef.dash_apis.services.service_interface.OrderInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService implements OrderInterface {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public OrderDTO getOrderById(Long id) {
        return orderRepository.findById(id).map(OrderDTO::fromOrderModel_toOrderDTO).orElseThrow(() -> new RuntimeException("Order not found"));
//        return OrderDTO.fromOrderModel_toOrderDTO(orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found")));
    }

    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream().map(OrderDTO::fromOrderModel_toOrderDTO).collect(Collectors.toList());
    }

    public OrderDTO addOrder(OrderDTO orderDTO) {
        OrderModel newOrder = OrderModel.fromOrderDTO_toOrderModel(orderDTO);
        orderRepository.save(newOrder);
        return OrderDTO.fromOrderModel_toOrderDTO(newOrder);
    }

    public List<OrderDTO> addOrders(List<OrderDTO> orderDTOs) {
        List<OrderDTO> myDTOs = new ArrayList<>(List.of());
        for (OrderDTO orderDTO : orderDTOs) {
            myDTOs.add(addOrder(orderDTO));
        }
        return myDTOs;
    }

    public OrderDTO updateOrder(Long id, OrderDTO orderDTO) {
        OrderModel existingOrder = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order with ID " + id + " not found"));
        existingOrder.setCustomerId(orderDTO.getCustomerId());
        existingOrder.setEmployeeId(orderDTO.getEmployeeId());
        existingOrder.setOrderDate(orderDTO.getOrderDate());
        existingOrder.setRequiredDate(orderDTO.getRequiredDate());
        existingOrder.setShippedDate(orderDTO.getShippedDate());
        existingOrder.setShipVia(orderDTO.getShipVia());
        existingOrder.setFreight(orderDTO.getFreight());
        existingOrder.setShipName(orderDTO.getShipName());
        existingOrder.setShipAddress(orderDTO.getShipAddress());
        existingOrder.setShipCity(orderDTO.getShipCity());
        existingOrder.setShipRegion(orderDTO.getShipRegion());
        existingOrder.setShipPostalCode(orderDTO.getShipPostalCode());
        existingOrder.setShipCountry(orderDTO.getShipCountry());
        existingOrder.setOrderStatus(orderDTO.getOrderStatus());
        existingOrder.setTotalAmount(orderDTO.getTotalAmount());
        orderRepository.save(existingOrder);
        return OrderDTO.fromOrderModel_toOrderDTO(existingOrder);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found");
        }
        orderRepository.deleteById(id);
    }

    public void deleteAllOrders() {
        orderRepository.deleteAll();
    }

}
