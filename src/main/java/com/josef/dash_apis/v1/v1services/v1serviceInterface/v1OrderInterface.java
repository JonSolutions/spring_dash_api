package com.josef.dash_apis.v1.v1services.v1serviceInterface;

import com.josef.dash_apis.v1.v1dtos.v1OrderDTO;

import java.util.List;

public interface v1OrderInterface {
    public v1OrderDTO getOrderById(Long id);
    public List<v1OrderDTO> getAllOrders();
    public v1OrderDTO addOrder(v1OrderDTO v1OrderDTO);
    public List<v1OrderDTO> addOrders(List<v1OrderDTO> v1OrderDTOS);
    public v1OrderDTO updateOrder(Long id, v1OrderDTO v1OrderDTO);
    public void deleteOrder(Long id);
    public void deleteAllOrders();
}
