package com.example.demo.repository;

import com.example.demo.model.Usuario;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class UserRepositoryImpl implements UserRepository {
    @Override
    public Optional<Usuario> findById(Long id) {
        // Simulação apenas para o Spring não dar erro ao subir
        return Optional.empty();
    }
}
