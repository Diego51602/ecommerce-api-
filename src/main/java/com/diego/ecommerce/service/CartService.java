package com.diego.ecommerce.service;

import com.diego.ecommerce.dto.CartItemRequest;
import com.diego.ecommerce.dto.CartItemResponse;
import com.diego.ecommerce.dto.CartResponse;
import com.diego.ecommerce.entity.Cart;
import com.diego.ecommerce.entity.CartItem;
import com.diego.ecommerce.entity.Product;
import com.diego.ecommerce.entity.User;
import com.diego.ecommerce.repository.CartRepository;
import com.diego.ecommerce.repository.ProductRepository;
import com.diego.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartResponse getCart(String email) {
        return toResponse(getOrCreateCart(email));
    }

    public CartResponse addItem(String email, CartItemRequest request) {
        Cart cart = getOrCreateCart(email);
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (!product.getActivo()) {
            throw new RuntimeException("Producto no disponible");
        }

        CartItem existing = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(request.productId()))
                .findFirst().orElse(null);

        if (existing != null) {
            int newCantidad = existing.getCantidad() + request.cantidad();
            if (newCantidad > product.getStock()) {
                throw new RuntimeException("Stock insuficiente. Disponible: " + product.getStock());
            }
            existing.setCantidad(newCantidad);
        } else {
            if (request.cantidad() > product.getStock()) {
                throw new RuntimeException("Stock insuficiente. Disponible: " + product.getStock());
            }
            CartItem newItem = CartItem.builder()
                    .cart(cart)
                    .product(product)
                    .cantidad(request.cantidad())
                    .build();
            cart.getItems().add(newItem);
        }

        return toResponse(cartRepository.save(cart));
    }

    public CartResponse updateItem(String email, Long itemId, Integer cantidad) {
        Cart cart = getOrCreateCart(email);
        CartItem item = cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Item no encontrado en el carrito"));

        if (cantidad > item.getProduct().getStock()) {
            throw new RuntimeException("Stock insuficiente. Disponible: " + item.getProduct().getStock());
        }

        item.setCantidad(cantidad);
        return toResponse(cartRepository.save(cart));
    }

    public CartResponse removeItem(String email, Long itemId) {
        Cart cart = getOrCreateCart(email);
        cart.getItems().removeIf(item -> item.getId().equals(itemId));
        return toResponse(cartRepository.save(cart));
    }

    public void clearCart(String email) {
        Cart cart = getOrCreateCart(email);
        cart.getItems().clear();
        cartRepository.save(cart);
    }

    private Cart getOrCreateCart(String email) {
        return cartRepository.findByUser_Email(email).orElseGet(() -> {
            User user = userRepository.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            return cartRepository.save(Cart.builder().user(user).build());
        });
    }

    private CartResponse toResponse(Cart cart) {
        List<CartItemResponse> items = cart.getItems().stream()
                .map(item -> new CartItemResponse(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getProduct().getNombre(),
                        item.getProduct().getPrecio(),
                        item.getCantidad(),
                        item.getProduct().getPrecio() * item.getCantidad()
                ))
                .toList();

        double total = items.stream().mapToDouble(CartItemResponse::subtotal).sum();
        return new CartResponse(cart.getId(), items, total);
    }
}
