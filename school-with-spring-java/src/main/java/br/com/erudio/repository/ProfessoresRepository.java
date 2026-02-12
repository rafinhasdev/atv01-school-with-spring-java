package br.com.erudio.repository;

import br.com.erudio.model.Professores;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessoresRepository extends JpaRepository<Professores, Long> {}
