package com.diego.ecommerce.service;

import com.diego.ecommerce.dto.OrderItemResponse;
import com.diego.ecommerce.dto.OrderResponse;
import com.diego.ecommerce.entity.*;
import com.diego.ecommerce.repository.CartRepository;
import com.diego.ecommerce.repository.OrderRepository;
import com.diego.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public OrderResponse checkout(String email) {
        Cart cart = cartRepository.findByUser_Email(email)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }

        for (CartItem item : cart.getItems()) {
            if (item.getCantidad() > item.getProduct().getStock()) {
                throw new RuntimeException("Stock insuficiente para: " + item.getProduct().getNombre());
            }
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0.0;

        Order order = Order.builder()
                .user(cart.getUser())
                .status(OrderStatus.PENDIENTE)
                .fecha(LocalDateTime.now())
                .total(0.0)
                .build();

        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            double precio = product.getPrecio();

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .cantidad(cartItem.getCantidad())
                    .precioUnitario(precio)
                    .build();

            orderItems.add(orderItem);
            total += precio * cartItem.getCantidad();

            product.setStock(product.getStock() - cartItem.getCantidad());
            productRepository.save(product);
        }

        order.setItems(orderItems);
        order.setTotal(total);
        Order savedOrder = orderRepository.save(order);

        cart.getItems().clear();
        cartRepository.save(cart);

        return toResponse(savedOrder);
    }

    public List<OrderResponse> getMyOrders(String email) {
        return orderRepository.findByUser_EmailOrderByFechaDesc(email).stream()
                .map(this::toResponse)
                .toList();
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public OrderResponse updateStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        order.setStatus(status);
        return toResponse(orderRepository.save(order));
    }

    private OrderResponse toResponse(Order order) {
        List<OrderItemResponse> items = order.getItems().stream()
                .map(item -> new OrderItemResponse(
                        item.getProduct().getId(),
                        item.getProduct().getNombre(),
                        item.getCantidad(),
                        item.getPrecioUnitario(),
                        item.getPrecioUnitario() * item.getCantidad()
                ))
                .toList();

        return new OrderResponse(
                order.getId(),
                order.getUser().getEmail(),
                items,
                order.getTotal(),
                order.getStatus().name(),
                order.getFecha().toString()
        );
    }
}
