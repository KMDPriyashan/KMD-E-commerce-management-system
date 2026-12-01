package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.DTO.CustomerDTO;
import org.example.Service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping(name = "/customer")
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService service;

    @PostMapping("/add")
    boolean addCustomer(CustomerDTO customerDTO){
        boolean b = service.addCustomer(customerDTO);
        return b;
        
    }
    @DeleteMapping("/remove/{id}")
    boolean removeCustomerById(@PathVariable Integer id){
        boolean b = service.removeCustomerById(id);
        return b;
    }

    @GetMapping("/get/{id}")
    CustomerDTO getCustomerById(@PathVariable Integer id){
        CustomerDTO customerById = service.getCustomerById(id);
        return customerById;
    }

    @GetMapping("/all-customer")
    List<CustomerDTO> getAllCustomer(){
        List<CustomerDTO> allCustomer = service.getAllCustomer();
        return allCustomer;
    }

    @PatchMapping("/update")
    boolean updateCustomer(){
        return  false;
    }


}
