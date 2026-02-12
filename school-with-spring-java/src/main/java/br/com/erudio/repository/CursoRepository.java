package br.com.erudio.repository;

import br.com.erudio.model.Cursos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CursoRepository extends JpaRepository<Cursos, Long> {

    List<Cursos> findByNomeContainingIgnoreCase(String nome);

}
