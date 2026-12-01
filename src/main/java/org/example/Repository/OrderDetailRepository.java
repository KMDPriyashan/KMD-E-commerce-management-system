package org.example.Repository;

import org.example.Entity.OrderDetailEntity;
import org.springframework.data.repository.CrudRepository;

public interface OrderDetailRepository extends
        CrudRepository<OrderDetailEntity, Integer> {
}
