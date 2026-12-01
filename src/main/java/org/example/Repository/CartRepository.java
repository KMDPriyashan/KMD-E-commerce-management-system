package org.example.Repository;

import org.example.Entity.CartEntity;
import org.springframework.data.repository.CrudRepository;

public interface CartRepository extends
        CrudRepository<CartEntity, Integer> {
}
