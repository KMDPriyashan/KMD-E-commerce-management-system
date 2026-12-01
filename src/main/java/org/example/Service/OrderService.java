package org.example.Service;

import org.example.DTO.ItemDTO;
import org.example.DTO.OrderDTO;

import java.util.List;

public interface OrderService {

    boolean addOrders(OrderDTO orderDTO);
    boolean removeOrderById(Integer id);
    OrderDTO getOrderById(Integer id);
    List<OrderDTO> getAllOrder();
    boolean updateOrder();
}
