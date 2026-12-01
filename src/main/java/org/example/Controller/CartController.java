package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.DTO.CartDTO;
import org.example.Service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    final CartService service;

    @PostMapping("/addToCart")
    public boolean addToCart(CartDTO cartDTO){
        return service.addToCart(cartDTO);
    }

    @GetMapping("/delete/{id}")
    public boolean removeCartItemById(@PathVariable Integer id){
        return service.removeCartItemById(id);

    }

    @GetMapping("/get/{id}")
    public CartDTO getCartItemById(@PathVariable Integer id){
        CartDTO cartItemById = service.getCartItemById(id);
        return cartItemById;
    }

    @GetMapping("/get-all")
    public List<CartDTO> getAllCart(){
        List<CartDTO> allCart = service.getAllCart();
        return allCart;
    }

    @PatchMapping("/update")
    public boolean updateToCart(){
        return false;
    }
}
