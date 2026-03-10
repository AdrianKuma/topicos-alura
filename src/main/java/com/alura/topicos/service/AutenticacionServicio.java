package com.alura.topicos.service;

import com.alura.topicos.repository.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionServicio implements UserDetailsService {
    @Autowired
    private UsuarioRepositorio usuarioRepositorio;



    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {
        UserDetails usuario = usuarioRepositorio.findByEmail(email);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + email);
        }
        return usuario;
    }


}
