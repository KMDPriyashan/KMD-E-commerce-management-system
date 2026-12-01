package org.example.Repository;


import org.example.Entity.OrderEntity;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository extends
        CrudRepository<OrderEntity, Integer> {
}
