package com.alura.topicos.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "topicos")
public class Topico {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String titulo;


    @Column(nullable = false, columnDefinition = "TEXT")
    private String mensaje;


    private LocalDateTime fechaDeCreacion;
    @Enumerated(EnumType.STRING)
    private StatusTopico status = StatusTopico.NO_RESPONDIDO;


    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Usuario autor;


    private String nombreCurso;


    @PrePersist
    public void prePersist() {
        this.fechaDeCreacion = LocalDateTime.now();
    }


    public Topico() {}


    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String t) { this.titulo = t; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String m) { this.mensaje = m; }
    public LocalDateTime getFechaDeCreacion() { return fechaDeCreacion; }
    public StatusTopico getStatus() { return status; }
    public void setStatus(StatusTopico s) { this.status = s; }
    public Usuario getAutor() { return autor; }
    public void setAutor(Usuario a) { this.autor = a; }
    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String c) { this.nombreCurso = c; }


}
