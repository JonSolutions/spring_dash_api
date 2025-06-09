package com.josef.dash_apis.v1.v1services.v1serviceImpl;

import com.josef.dash_apis.v1.v1dtos.v1OrderDTO;
import com.josef.dash_apis.models.OrderModel;
import com.josef.dash_apis.repositories.OrderRepository;
import com.josef.dash_apis.v1.v1services.v1serviceInterface.v1OrderInterface;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class v1OrderService implements v1OrderInterface {

    private final OrderRepository orderRepository;

    public v1OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    public v1OrderDTO getOrderById(Long id) {
        return orderRepository.findById(id).map(v1OrderDTO::fromOrderModel_toOrderDTO).orElseThrow(() -> new RuntimeException("Order not found"));
//        return OrderDTO.fromOrderModel_toOrderDTO(orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found")));
    }

    public List<v1OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream().map(v1OrderDTO::fromOrderModel_toOrderDTO).collect(Collectors.toList());
    }

    public v1OrderDTO addOrder(v1OrderDTO v1OrderDTO) {
        OrderModel newOrder = OrderModel.fromOrderDTO_toOrderModel(v1OrderDTO);
        orderRepository.save(newOrder);
        return v1OrderDTO.fromOrderModel_toOrderDTO(newOrder);
    }

    public List<v1OrderDTO> addOrders(List<v1OrderDTO> v1OrderDTOS) {
        List<v1OrderDTO> myDTOs = new ArrayList<>(List.of());
        for (v1OrderDTO v1OrderDTO : v1OrderDTOS) {
            myDTOs.add(addOrder(v1OrderDTO));
        }
        return myDTOs;
    }

    public v1OrderDTO updateOrder(Long id, v1OrderDTO v1OrderDTO) {
        OrderModel existingOrder = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order with ID " + id + " not found"));
        existingOrder.setCustomerId(v1OrderDTO.getCustomerId());
        existingOrder.setEmployeeId(v1OrderDTO.getEmployeeId());
        existingOrder.setOrderDate(v1OrderDTO.getOrderDate());
        existingOrder.setRequiredDate(v1OrderDTO.getRequiredDate());
        existingOrder.setShippedDate(v1OrderDTO.getShippedDate());
        existingOrder.setShipVia(v1OrderDTO.getShipVia());
        existingOrder.setFreight(v1OrderDTO.getFreight());
        existingOrder.setShipName(v1OrderDTO.getShipName());
        existingOrder.setShipAddress(v1OrderDTO.getShipAddress());
        existingOrder.setShipCity(v1OrderDTO.getShipCity());
        existingOrder.setShipRegion(v1OrderDTO.getShipRegion());
        existingOrder.setShipPostalCode(v1OrderDTO.getShipPostalCode());
        existingOrder.setShipCountry(v1OrderDTO.getShipCountry());
        existingOrder.setOrderStatus(v1OrderDTO.getOrderStatus());
        existingOrder.setTotalAmount(v1OrderDTO.getTotalAmount());
        orderRepository.save(existingOrder);
        return v1OrderDTO.fromOrderModel_toOrderDTO(existingOrder);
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
