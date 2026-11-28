package org.example.Service;

import org.example.DTO.CustomerDTO;

import java.util.List;

public interface CustomerService {
    boolean addCustomer(CustomerDTO customerDTO);
    boolean removeCustomerById(Integer id);
    CustomerDTO getCustomerById(Integer id);
    List<CustomerDTO> getAllCustomer();
    boolean updateCustomer();

}
