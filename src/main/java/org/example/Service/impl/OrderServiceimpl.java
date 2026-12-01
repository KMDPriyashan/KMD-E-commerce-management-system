package org.example.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.DTO.ItemDTO;
import org.example.DTO.OrderDTO;
import org.example.Entity.OrderEntity;
import org.example.Repository.OrderRepository;
import org.example.Service.OrderService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceimpl implements OrderService {

    final OrderRepository repository;

    @Override
    public boolean addOrders(OrderDTO orderDTO) {
        ModelMapper mapper = new ModelMapper();
        OrderEntity mapped = mapper.map(orderDTO, OrderEntity.class);
        repository.save(mapped);
        return true;
    }

    @Override
    public boolean removeOrderById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public OrderDTO getOrderById(Integer id) {
        ModelMapper mapper = new ModelMapper();
        Optional<OrderEntity> orderEntity = repository.findById(id);
        OrderDTO map = mapper.map(orderEntity, OrderDTO.class);
        return map;
    }

    @Override
    public List<OrderDTO> getAllOrder() {
        ModelMapper mapper = new ModelMapper();
        Iterable<OrderEntity> orderEntityIterable = repository.findAll();
        List<OrderDTO> orderDTOList = new ArrayList<>();
        orderEntityIterable.forEach(orderEntity ->
                orderDTOList.add(mapper.map(orderEntity, OrderDTO.class)));
        return orderDTOList;
    }

    @Override
    public boolean updateOrder() {
        return false;
    }
}
