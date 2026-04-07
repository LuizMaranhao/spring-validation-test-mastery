package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UserService userService;

    public UsuarioController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um usuário pelo ID")
    public Usuario buscarPorId(@PathVariable Long id) {
        return userService.getUserById(id);
    }
}
