package com.aluracursos.foro.repository;

import com.aluracursos.foro.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // Validar duplicado al CREAR
    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    // Validar duplicado al ACTUALIZAR (evita compararse consigo mismo)
    boolean existsByTituloAndMensajeAndIdNot(String titulo, String mensaje, Long id);
}
