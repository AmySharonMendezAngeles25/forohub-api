package com.aluracursos.foro.controller;

import com.aluracursos.foro.model.Topico;
import com.aluracursos.foro.model.dto.DatosRegistroTopico;
import com.aluracursos.foro.model.dto.DatosActualizarTopico;
import com.aluracursos.foro.repository.TopicoRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    // =========================
    // LISTAR TODOS
    // =========================
    @GetMapping
    public Page<Topico> listar(@PageableDefault(size = 10) Pageable pageable) {
        return repository.findAll(pageable);
    }

    // =========================
    // DETALLAR POR ID
    // =========================
    @GetMapping("/{id}")
    public ResponseEntity<Topico> detallar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // =========================
    // CREAR TÓPICO
    // =========================
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody @Valid DatosRegistroTopico datos) {

        if (repository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            return ResponseEntity.badRequest()
                    .body("Ya existe un tópico con el mismo título y mensaje.");
        }

        Topico topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());
        topico.setFechaCreacion(LocalDateTime.now());
        topico.setStatus("ABIERTO");

        repository.save(topico);

        URI url = URI.create("/topicos/" + topico.getId());
        return ResponseEntity.created(url).body(topico);
    }

    // =========================
    // ACTUALIZAR TÓPICO
    // =========================
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id,
                                        @RequestBody @Valid DatosActualizarTopico datos) {

        Optional<Topico> optionalTopico = repository.findById(id);

        // Verificar si existe
        if (!optionalTopico.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        // Validar duplicado (misma regla del POST)
        if (repository.existsByTituloAndMensajeAndIdNot(
                datos.titulo(), datos.mensaje(), id)) {

            return ResponseEntity.badRequest()
                    .body("Ya existe otro tópico con el mismo título y mensaje.");
        }

        Topico topico = optionalTopico.get();

        // Actualizar campos
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(datos.autor());
        topico.setCurso(datos.curso());

        repository.save(topico);

        return ResponseEntity.ok(topico);
    }

    // =========================
    // ELIMINAR TÓPICO
    // =========================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        Optional<Topico> topicoOptional = repository.findById(id);

        if (topicoOptional.isPresent()) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204
        }

        return ResponseEntity.notFound().build(); // 404
    }
}