package com.diego.ecommerce;

import com.diego.ecommerce.entity.*;
import com.diego.ecommerce.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        if (!userRepository.existsByEmail("admin@ecommerce.com")) {
            User admin = User.builder()
                    .nombre("Admin")
                    .email("admin@ecommerce.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            System.out.println("✅ Admin creado: admin@ecommerce.com / admin123");
        }

        if (categoryRepository.count() == 0) {
            Category electronics = categoryRepository.save(Category.builder().nombre("Electrónicos").build());
            Category clothing = categoryRepository.save(Category.builder().nombre("Ropa").build());
            Category books = categoryRepository.save(Category.builder().nombre("Libros").build());

            productRepository.saveAll(List.of(
                    Product.builder().nombre("Laptop Gaming").descripcion("Laptop para gaming de alta performance").precio(25000.0).stock(10).category(electronics).activo(true).build(),
                    Product.builder().nombre("Auriculares Bluetooth").descripcion("Auriculares inalámbricos premium").precio(1500.0).stock(25).category(electronics).activo(true).build(),
                    Product.builder().nombre("Smartphone Pro").descripcion("Smartphone de última generación").precio(18000.0).stock(15).category(electronics).activo(true).build(),
                    Product.builder().nombre("Camiseta Polo").descripcion("Camiseta de algodón premium").precio(350.0).stock(50).category(clothing).activo(true).build(),
                    Product.builder().nombre("Jeans Slim Fit").descripcion("Pantalón de mezclilla ajustado").precio(850.0).stock(30).category(clothing).activo(true).build(),
                    Product.builder().nombre("Clean Code").descripcion("Robert C. Martin — programación limpia").precio(450.0).stock(20).category(books).activo(true).build()
            ));

            System.out.println("✅ Categorías y productos de ejemplo creados");
        }
    }
}
