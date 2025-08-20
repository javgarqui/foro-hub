package com.forohub.service;

import com.forohub.model.Topico;
import com.forohub.repository.TopicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public TopicoService(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public Topico crearTopico(Topico topico) {
        return topicoRepository.save(topico);
    }

    public List<Topico> listarTopicos() {
        return topicoRepository.findAll();
    }

    public Optional<Topico> obtenerTopicoPorId(Long id) {
        return topicoRepository.findById(id);
    }

    public List<Topico> buscarPorTitulo(String titulo) {
        return topicoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public void eliminarTopico(Long id) {
        topicoRepository.deleteById(id);
    }

    public Topico actualizarTopico(Long id, Topico topicoActualizado) {
        return topicoRepository.findById(id).map(topico -> {
            topico.setTitulo(topicoActualizado.getTitulo());
            topico.setContenido(topicoActualizado.getContenido());
            topico.setAutor(topicoActualizado.getAutor());
            topico.setFechaCreacion(topicoActualizado.getFechaCreacion());
            return topicoRepository.save(topico);
        }).orElseThrow(() -> new RuntimeException("Tópico no encontrado con id: " + id));
    }

    public List<Topico> listarTop10PorFecha() {
        return topicoRepository.findTop10ByOrderByFechaCreacionDesc();
    }
}
