package org.example.Service;

import org.example.DTO.CustomerDTO;
import org.example.DTO.ItemDTO;

import java.util.List;

public interface ItemService {

    boolean addItem(ItemDTO itemDTO);
    boolean removeItemById(Integer id);
    ItemDTO getItemById(Integer id);
    List<ItemDTO> getAllItem();
    boolean updateItem();
}
