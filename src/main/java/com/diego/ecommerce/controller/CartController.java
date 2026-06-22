package com.diego.ecommerce.controller;

import com.diego.ecommerce.dto.CartItemRequest;
import com.diego.ecommerce.dto.CartResponse;
import com.diego.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CartController {

    private final CartService cartService;

    private String currentEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @GetMapping
    public CartResponse getCart() {
        return cartService.getCart(currentEmail());
    }

    @PostMapping("/add")
    public CartResponse addItem(@Valid @RequestBody CartItemRequest request) {
        return cartService.addItem(currentEmail(), request);
    }

    @PutMapping("/update/{itemId}")
    public CartResponse updateItem(@PathVariable Long itemId, @RequestParam Integer cantidad) {
        return cartService.updateItem(currentEmail(), itemId, cantidad);
    }

    @DeleteMapping("/remove/{itemId}")
    public CartResponse removeItem(@PathVariable Long itemId) {
        return cartService.removeItem(currentEmail(), itemId);
    }
}
