package org.example.Controller;


import lombok.RequiredArgsConstructor;
import org.example.DTO.OrderDetailDTO;
import org.example.Service.OrderDetailService;
import org.example.Service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order-detail")
@CrossOrigin
@RequiredArgsConstructor
public class OrderDetailController {

    final OrderDetailService service;

    @PostMapping("/add")
    public boolean addOrderDetail(OrderDetailDTO orderDetailDTO){
        return service.addOrderDetail(orderDetailDTO);
    }
    @DeleteMapping("/delete/{id}")
    public boolean removeOrderDetailsById(@PathVariable Integer id){
        return service.removeOrderDetailsById(id);
    }
    @GetMapping("/get/{id}")
    public OrderDetailDTO getOrderDetailsById(@PathVariable Integer id){
        OrderDetailDTO detailDTO = service.getOrderDetailsById(id);
        return detailDTO;
    }

    @GetMapping("/get-all")
    public List<OrderDetailDTO> getAllOrderDetails(){
        List<OrderDetailDTO> orderDetailDTOList = service.getAllOrderDetails();
        return orderDetailDTOList;
    }

    @PatchMapping("/update")
    public boolean updateOrderDetails(){
        return false;
    }


}
