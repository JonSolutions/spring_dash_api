package com.josef.dash_apis.services.service_interface;

import com.josef.dash_apis.dtos.OrderDTO;

import java.util.List;

public interface OrderInterface {
    public OrderDTO getOrderById(Long id);
    public List<OrderDTO> getAllOrders();
    public OrderDTO addOrder(OrderDTO orderDTO);
    public List<OrderDTO> addOrders(List<OrderDTO> orderDTOs);
    public OrderDTO updateOrder(Long id, OrderDTO orderDTO);
    public void deleteOrder(Long id);
    public void deleteAllOrders();
}
