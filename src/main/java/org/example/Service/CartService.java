package org.example.Service;

import org.example.DTO.CartDTO;

import java.util.List;

public interface CartService {
    boolean addToCart(CartDTO cartDTO);
    boolean removeCartItemById(Integer id);
    CartDTO getCartItemById(Integer id);
    List<CartDTO> getAllCart();
    boolean updateToCart();
}
