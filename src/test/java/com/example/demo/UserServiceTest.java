package com.example.demo;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository; // Criando o Mock (Passo 2)

    @InjectMocks
    private UserService userService;

    @Test
    void quandoBuscarIdExistente_deveRetornarUsuario() {
        Usuario mockUsuario = new Usuario(1L, "Luiz Maranhão", 25);
        // Configurando o Mock (when/thenReturn)
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUsuario));

        Usuario resultado = userService.getUserById(1L);

        assertNotNull(resultado);
        assertEquals("Luiz Maranhão", resultado.nome());
        // Verificando se o repositório foi chamado (verify)
        verify(userRepository).findById(1L);
    }

    @Test
    void quandoIdNaoExiste_deveLancarExcecao() {
        // Testando a Exceção (Passo 1)
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getUserById(99L));
    }
}
