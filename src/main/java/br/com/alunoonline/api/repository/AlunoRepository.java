package br.com.alunoonline.api.repository;

import br.com.alunoonline.api.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // responsável pelo acesso aos dados (DAO - Data Access Object).
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
