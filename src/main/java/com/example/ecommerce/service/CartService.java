package com.example.ecommerce.service;

import com.example.ecommerce.dto.AddToCartRequest;
import com.example.ecommerce.dto.CartItemResponse;
import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.CartItemRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartRepo;
    private final ProductRepository productRepo;

    public CartService(CartItemRepository cartRepo, ProductRepository productRepo) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
    }


    public void addToCart(AddToCartRequest dto) {

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() < dto.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        CartItem item = cartRepo.findByUserIdAndProductId(
                dto.getUserId(), dto.getProductId());

        if (item == null) {
            item = new CartItem();
            item.setUserId(dto.getUserId());
            item.setProductId(dto.getProductId());
            item.setQuantity(dto.getQuantity());
        } else {
            item.setQuantity(item.getQuantity() + dto.getQuantity());
        }

        cartRepo.save(item);
    }

    public List<CartItemResponse> getCartByUserId(String userId) {

        List<CartItem> cartItems = cartRepo.findByUserId(userId);
        List<CartItemResponse> response = new ArrayList<>();

        for (CartItem item : cartItems) {

            Product product = productRepo.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            CartItemResponse dto = new CartItemResponse();
            dto.setProductId(product.getId());
            dto.setProductName(product.getName());
            dto.setPrice(product.getPrice());
            dto.setQuantity(item.getQuantity());

            response.add(dto);
        }

        return response;
    }


    public void clearCart(String userId) {
        cartRepo.deleteByUserId(userId);
    }
}