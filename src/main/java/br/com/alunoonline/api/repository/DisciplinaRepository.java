package br.com.alunoonline.api.repository;

import br.com.alunoonline.api.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // responsável pelo acesso aos dados (DAO - Data Access Object).
public interface DisciplinaRepository extends JpaRepository<Disciplina,Long> {
}
