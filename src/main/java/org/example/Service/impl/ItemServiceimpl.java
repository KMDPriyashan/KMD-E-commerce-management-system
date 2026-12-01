package org.example.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.DTO.ItemDTO;
import org.example.Entity.ItemEntity;
import org.example.Repository.ItemRepository;
import org.example.Service.ItemService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemServiceimpl implements ItemService {

    final ItemRepository repository;


    @Override
    public boolean addItem(ItemDTO itemDTO) {
        ModelMapper mapper = new ModelMapper();
        ItemEntity entity = mapper.map(itemDTO, ItemEntity.class);
        repository.save(entity);
        return true;
    }

    @Override
    public boolean removeItemById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public ItemDTO getItemById(Integer id) {
        ModelMapper mapper = new ModelMapper();
        Optional<ItemEntity> itemEntity = repository.findById(id);
        return mapper.map(itemEntity, ItemDTO.class);
    }

    @Override
    public List<ItemDTO> getAllItem() {
        List<ItemEntity> itemEntityList = repository.findAll();
        ModelMapper mapper = new ModelMapper();
        List<ItemDTO> itemDTOList = new ArrayList<>();
        itemEntityList.forEach(itemEntity ->
                itemDTOList.add(mapper.map(itemEntity,ItemDTO.class)));
        return itemDTOList;
    }

    @Override
    public boolean updateItem() {
        return false;
    }
}
