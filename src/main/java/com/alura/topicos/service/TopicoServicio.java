package com.alura.topicos.service;

import com.alura.topicos.dto.TopicoRequestDTO;
import com.alura.topicos.dto.TopicoResponseDTO;
import com.alura.topicos.model.Topico;
import com.alura.topicos.model.Usuario;
import com.alura.topicos.repository.UsuarioRepositorio;
import com.alura.topicos.repository.TopicoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class TopicoServicio {
    @Autowired private TopicoRepositorio topicoRepositorio;
    @Autowired private UsuarioRepositorio usuarioRepositorio;


    public TopicoResponseDTO registrar(TopicoRequestDTO dto) {

        topicoRepositorio.findByTituloAndMensaje(dto.titulo(), dto.mensaje())
                .ifPresent(t -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT, "Tópico duplicado");
                });



        Usuario autor = usuarioRepositorio.findById(dto.idUsuario())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Usuario no encontrado"));



        Topico topico = new Topico();
        topico.setTitulo(dto.titulo());
        topico.setMensaje(dto.mensaje());
        topico.setAutor(autor);


        topico.setNombreCurso(dto.nombreCurso());


        return new TopicoResponseDTO(topicoRepositorio.save(topico));
    }


    public List<TopicoResponseDTO> listarTodos() {
        return topicoRepositorio.findAll()
                .stream()
                .map(TopicoResponseDTO::new)
                .toList();
    }


    public TopicoResponseDTO detalle(Long id) {
        return topicoRepositorio.findById(id)
                .map(TopicoResponseDTO::new)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tópico no encontrado"));
    }


    public TopicoResponseDTO actualizar(Long id, TopicoRequestDTO dto) {
        Topico topico = topicoRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tópico no encontrado"));


        if (dto.titulo() != null) topico.setTitulo(dto.titulo());
        if (dto.mensaje() != null) topico.setMensaje(dto.mensaje());
        if (dto.nombreCurso() != null) topico.setNombreCurso(dto.nombreCurso());


        return new TopicoResponseDTO(topicoRepositorio.save(topico));
    }


    public void eliminar(Long id) {
        if (!topicoRepositorio.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Tópico no encontrado");
        }
        topicoRepositorio.deleteById(id);
    }

}
