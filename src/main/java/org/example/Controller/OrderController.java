package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.DTO.OrderDTO;
import org.example.Service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    final OrderService service;

    @PostMapping("/add")
    boolean addOrders(OrderDTO orderDTO){
        return service.addOrders(orderDTO);
    }

    @DeleteMapping("delete/{id}")
    boolean removeOrderById(@PathVariable Integer id){
        return service.removeOrderById(id);
    }

    @GetMapping("/get/{id}")
    OrderDTO getOrderById(@PathVariable Integer id){
        OrderDTO orderById = service.getOrderById(id);
        return orderById;
    }

    @GetMapping("/get-all")
    List<OrderDTO> getAllOrder(){
        List<OrderDTO> allOrder = service.getAllOrder();
        return allOrder;
    }

    @PatchMapping("/update")
    boolean updateOrder(){
        return service.updateOrder();

    }


}
