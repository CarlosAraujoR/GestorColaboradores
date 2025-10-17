package com.gestioncol.demo.services;

import com.gestioncol.demo.model.Usuario;
import com.gestioncol.demo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepo;

    public AuthService(UsuarioRepository usuarioRepo) {
        this.usuarioRepo = usuarioRepo;
    }

    public Optional<Usuario> login(String username, String password) {
        return usuarioRepo.findByUsername(username)
                .filter(u -> u.getPassword().equals(password));
    }
}
