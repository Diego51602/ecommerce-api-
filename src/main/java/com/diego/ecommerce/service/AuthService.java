package com.diego.ecommerce.service;

import com.diego.ecommerce.dto.AuthResponse;
import com.diego.ecommerce.dto.LoginRequest;
import com.diego.ecommerce.dto.RegisterRequest;
import com.diego.ecommerce.entity.Cart;
import com.diego.ecommerce.entity.Role;
import com.diego.ecommerce.entity.User;
import com.diego.ecommerce.repository.CartRepository;
import com.diego.ecommerce.repository.UserRepository;
import com.diego.ecommerce.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("El email ya está registrado");
        }

        User user = User.builder()
                .nombre(request.nombre())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .role(Role.USER)
                .build();

        user = userRepository.save(user);

        Cart cart = Cart.builder().user(user).build();
        cartRepository.save(cart);

        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getNombre(), user.getEmail(), user.getRole().name());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token, user.getNombre(), user.getEmail(), user.getRole().name());
    }
}
