package com.alura.topicos.controller;

import com.alura.topicos.dto.TopicoRequestDTO;
import com.alura.topicos.dto.TopicoResponseDTO;
import com.alura.topicos.service.TopicoServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {


    @Autowired
    private TopicoServicio topicoServicio;



    @PostMapping
    public ResponseEntity<TopicoResponseDTO> registrar(
            @RequestBody @Valid TopicoRequestDTO dto,
            UriComponentsBuilder uriBuilder) {


        TopicoResponseDTO respuesta = topicoServicio.registrar(dto);
        URI uri = uriBuilder.path("/topicos/{id}")
                .buildAndExpand(respuesta.id()).toUri();
        return ResponseEntity.created(uri).body(respuesta); // 201 Created
    }



    @GetMapping
    public ResponseEntity<List<TopicoResponseDTO>> listar() {
        return ResponseEntity.ok(topicoServicio.listarTodos());
    }



    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> detalle(@PathVariable Long id) {
        return ResponseEntity.ok(topicoServicio.detalle(id));
    }



    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> actualizar(
            @PathVariable Long id,
            @RequestBody TopicoRequestDTO dto) {
        return ResponseEntity.ok(topicoServicio.actualizar(id, dto));
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        topicoServicio.eliminar(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }


}
