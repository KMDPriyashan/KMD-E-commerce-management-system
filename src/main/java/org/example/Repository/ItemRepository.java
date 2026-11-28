package org.example.Repository;

import org.example.Entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends
        JpaRepository<ItemEntity, Integer> {
}
