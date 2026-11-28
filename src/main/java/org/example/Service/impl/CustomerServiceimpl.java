package org.example.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.DTO.CustomerDTO;
import org.example.Entity.CustomerEntity;
import org.example.Repository.CustomerRepository;
import org.example.Service.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceimpl implements CustomerService {

    final CustomerRepository repository;

    @Override
    public boolean addCustomer(CustomerDTO customerDTO) {
        ModelMapper mapper = new ModelMapper();
        CustomerEntity entity = mapper.map(customerDTO,CustomerEntity.class);
        repository.save(entity);
        return true;
    }

    @Override
    public boolean removeCustomerById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public CustomerDTO getCustomerById(Integer id) {
        ModelMapper mapper = new ModelMapper();
        Optional<CustomerEntity> customerEntity = repository.findById(id);
        CustomerDTO customerDTO = mapper.map(customerEntity, CustomerDTO.class);
        return customerDTO;
    }

    @Override
    public List<CustomerDTO> getAllCustomer() {
        ModelMapper mapper = new ModelMapper();
        Iterable<CustomerEntity> customerEntities = repository.findAll();
        List<CustomerDTO> customerDTOList = new ArrayList<>();
        customerEntities.forEach(customerEntity ->
                customerDTOList.add(mapper.map(customerEntity,CustomerDTO.class)));
        return customerDTOList;
    }

    @Override
    public boolean updateCustomer() {
        return false;
    }
}
