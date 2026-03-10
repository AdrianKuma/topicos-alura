package com.alura.topicos.controller;

import com.alura.topicos.dto.LoginDTO;
import com.alura.topicos.dto.TokenDTO;
import com.alura.topicos.model.Usuario;
import com.alura.topicos.security.TokenServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthenticacionController {
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private TokenServicio tokenServicio;





    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@RequestBody @Valid LoginDTO loginDTO) {

        var credenciales = new UsernamePasswordAuthenticationToken(
                loginDTO.email(), loginDTO.contrasena()
        );




        var autenticacion = authenticationManager.authenticate(credenciales);


        String token = tokenServicio.generarToken((Usuario) autenticacion.getPrincipal());


        return ResponseEntity.ok(new TokenDTO(token));
    }

}
