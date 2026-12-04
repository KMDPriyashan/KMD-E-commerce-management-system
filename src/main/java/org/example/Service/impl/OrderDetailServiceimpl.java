package org.example.Service.impl;


import lombok.RequiredArgsConstructor;
import org.example.DTO.OrderDetailDTO;
import org.example.Entity.OrderDetailEntity;
import org.example.Repository.OrderDetailRepository;
import org.example.Service.OrderDetailService;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class OrderDetailServiceimpl implements OrderDetailService {

    final OrderDetailRepository repository;


    @Override
    public boolean addOrderDetail(OrderDetailDTO orderDetailDTO) {
        ModelMapper mapper = new ModelMapper();
        OrderDetailEntity orderDetailEntity = mapper.map(orderDetailDTO, OrderDetailEntity.class);
        repository.save(orderDetailEntity);
        return true;
    }

    @Override
    public boolean removeOrderDetailsById(Integer id) {
        repository.findById(id);
        return true;
    }

    @Override
    public OrderDetailDTO getOrderDetailsById(Integer id) {
        Optional<OrderDetailEntity> orderDetailEntity = repository.findById(id);
        ModelMapper mapper = new ModelMapper();
        OrderDetailDTO orderDetailDTO = mapper.map(orderDetailEntity, OrderDetailDTO.class);
        return orderDetailDTO;
    }

    @Override
    public List<OrderDetailDTO> getAllOrderDetails() {
        Iterable<OrderDetailEntity> orderDetailEntities = repository.findAll();
        ModelMapper mapper = new ModelMapper();
        List<OrderDetailDTO> orderDetailDTOList = new ArrayList<>();
        orderDetailEntities.forEach(orderDetailEntity ->
                orderDetailDTOList.add(mapper.map(orderDetailEntity, OrderDetailDTO.class)));
        return orderDetailDTOList;
    }

    @Override
    public boolean updateOrderDetails() {
        return false;
    }
}
