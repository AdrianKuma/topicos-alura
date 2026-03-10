package com.alura.topicos.dto;
import java.time.LocalDateTime;

import com.alura.topicos.model.StatusTopico;
import com.alura.topicos.model.Topico;

public record  TopicoResponseDTO (
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaDeCreacion,
        StatusTopico status,
        String autor,
        String nombreCurso

){

    public TopicoResponseDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getStatus(),
                topico.getAutor() != null ? topico.getAutor().getNombre() : null,
                topico.getNombreCurso()
        );
    }

}
