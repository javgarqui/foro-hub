package com.forohub.controller;

import com.forohub.model.Topico;
import com.forohub.service.TopicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService service;

    @PostMapping
    public Topico crear(@Valid @RequestBody Topico topico) {
        return service.crearTopico(topico);
    }

    @GetMapping
    public List<Topico> listarTodos() {
        return service.listarTopicos();
    }

    @GetMapping("/recientes")
    public List<Topico> top10Recientes() {
        return service.listarTop10PorFecha();
    }

    @GetMapping("/buscar")
    public List<Topico> buscarPorTitulo(@RequestParam String titulo) {
        return service.buscarPorTitulo(titulo);
    }

    @GetMapping("/{id}")
    public Topico detalle(@PathVariable Long id) {
        return service.obtenerTopicoPorId(id)
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado con id: " + id));
    }

    @PutMapping("/{id}")
    public Topico actualizar(@PathVariable Long id, @Valid @RequestBody Topico topico) {
        return service.actualizarTopico(id, topico);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        service.eliminarTopico(id);
        return ResponseEntity.ok("Tópico eliminado correctamente");
    }
}
