package com.gestioncol.demo.controller;

import com.gestioncol.demo.model.Usuario;
import com.gestioncol.demo.services.AuthService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.security.Key;
import java.util.Date;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private static final String SECRET = "esta_es_mi_clave_secreta_muy_larga_1234";
    private static final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET.getBytes());

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario, HttpServletResponse response) {
        Optional<Usuario> userOpt = authService.login(usuario.getUsername(), usuario.getPassword());

        if (userOpt.isPresent()) {
            return Jwts.builder()
                    .setSubject(usuario.getUsername())
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 3600_000)) // 1 hora
                    .signWith(SECRET_KEY)
                    .compact();
        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return "Usuario o contraseña incorrectos";
        }
    }


}
