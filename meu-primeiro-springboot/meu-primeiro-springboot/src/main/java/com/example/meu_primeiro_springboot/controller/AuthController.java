package com.example.meu_primeiro_springboot.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.meu_primeiro_springboot.model.Usuario;
import com.example.meu_primeiro_springboot.repository.UsuarioRepository;
import com.example.meu_primeiro_springboot.service.UsuarioService;

import com.security.JwUtil;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")

public class AuthController 

{

    private final UsuarioRepository usuarioRepository;
 
    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService, UsuarioRepository usuarioRepository)
    {

        this.usuarioService = usuarioService;

        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register (@RequestBody Map<String, String> request) 
    {
    
        Usuario usuario = usuarioService.registrarUsuario(request.get("username"), request.get("password"));

        return ResponseEntity.ok(usuario);
        
    }
    
    @PostMapping("/login")
    
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) 
    
    {
    Optional<Usuario> usuario = usuarioService.buscarPorUsername(request.get("username"));

    if (usuario.isPresent()) 
    
    {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // Aqui compara a senha enviada com a senha criptografada no banco
        if (encoder.matches(request.get("password"), usuario.get().getPassword())) 
        
        {
            String token = JwUtil.generateToken(usuario.get().getUsername());
            return ResponseEntity.ok(Map.of("token", token));
        }
    }

    return ResponseEntity.status(401).body("Credenciais inválidas");
    }

}
