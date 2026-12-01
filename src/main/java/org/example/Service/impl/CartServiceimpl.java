package org.example.Service.impl;

import lombok.RequiredArgsConstructor;
import org.example.DTO.CartDTO;
import org.example.Entity.CartEntity;
import org.example.Repository.CartRepository;
import org.example.Service.CartService;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class CartServiceimpl implements CartService {

    final CartRepository repository;

    @Override
    public boolean addToCart(CartDTO cartDTO) {
        ModelMapper mapper = new ModelMapper();
        CartEntity cartEntity = mapper.map(cartDTO, CartEntity.class);
        repository.save(cartEntity);
        return true;
    }

    @Override
    public boolean removeCartItemById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public CartDTO getCartItemById(Integer id) {
        ModelMapper mapper = new ModelMapper();
        Optional<CartEntity> cartEntity = repository.findById(id);
        CartDTO cartDTO = mapper.map(cartEntity, CartDTO.class);
        return cartDTO;
    }

    @Override
    public List<CartDTO> getAllCart() {
        ModelMapper mapper = new ModelMapper();
        Iterable<CartEntity> cartEntities = repository.findAll();
        List<CartDTO> cartDTOList = new ArrayList<>();
        cartEntities.forEach(cartEntity ->
                cartDTOList.add(mapper.map(cartEntity, CartDTO.class)));
        return cartDTOList;
    }

    @Override
    public boolean updateToCart() {
        return false;
    }
}
