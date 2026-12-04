package org.example.Service;

import org.example.DTO.CustomerDTO;
import org.example.DTO.OrderDetailDTO;

import java.util.List;

public interface OrderDetailService {

    boolean addOrderDetail(OrderDetailDTO orderDetailDTO);
    boolean removeOrderDetailsById(Integer id);
    OrderDetailDTO getOrderDetailsById(Integer id);
    List<OrderDetailDTO> getAllOrderDetails();
    boolean updateOrderDetails();
}
