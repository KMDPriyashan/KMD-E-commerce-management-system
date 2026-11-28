package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.DTO.ItemDTO;
import org.example.Service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/item")
@RequiredArgsConstructor
public class ItemController {

    final ItemService service;

    @PostMapping("/add")
    boolean addItem(ItemDTO itemDTO){
        boolean addItem = service.addItem(itemDTO);
        return addItem;
    }

    @DeleteMapping("/delete/{id}")
    boolean removeItemById(@PathVariable Integer id){
        boolean removeItemById = service.removeItemById(id);
        return removeItemById;
    }

    @GetMapping("/get/{id}")
    ItemDTO getItemById(@PathVariable Integer id){
        ItemDTO itemById = service.getItemById(id);
        return itemById;
    }

    @GetMapping("get-all")
    List<ItemDTO> getAllItem(){
        List<ItemDTO> allItem = service.getAllItem();
        return allItem;
    }

    @PatchMapping("/update")
    boolean updateItem(){
        boolean b = service.updateItem();
        return b;

    }

}
