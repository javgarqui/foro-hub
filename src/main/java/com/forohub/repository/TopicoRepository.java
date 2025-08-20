package com.forohub.repository;

import com.forohub.model.Topico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    // Buscar por título (case-insensitive)
    List<Topico> findByTituloContainingIgnoreCase(String titulo);

    // Top 10 recientes por fecha
    List<Topico> findTop10ByOrderByFechaCreacionDesc();
}
