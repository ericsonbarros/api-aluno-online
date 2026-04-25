package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service // onde você escreve a lógica de negócio do seu sistema.
public class ProfessorService {

    @Autowired // Injeção de Dependências
    ProfessorRepository professorRepository;

    // Metodos

    // CRIAR PROFESSORES
    public void criarprofessor(Professor professor) {professorRepository.save(professor);}

    // BUSCAR  todos os professores - lista de professores
    public List<Professor> buscarTodosProfessores() {
        return professorRepository.findAll();
    }

    // BUSCAR PROFESSOR POR ID
    public Optional<Professor> buscarProfessorPorId(Long id) {
        return professorRepository.findById(id);
    }

    // DELETAR PROFESSOR
    public void  deletarProfessorPorId(Long id) {
        professorRepository.deleteById(id);
    }

    // ATUALIZAR PROFESSOR
    public void atualizarProfessorPorId(Long  id, Professor professorDoFront){
        Optional<Professor> ProfessorDoBanco = buscarProfessorPorId(id);

        // Validar o aluno no banco de dados
        if(ProfessorDoBanco.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Professor nao encontrado no bando de dados!"
            );
        }
        Professor professorParaEditar = ProfessorDoBanco.get();

        // Alterar cada um dos dados
        professorParaEditar.setNomeCompleto(professorDoFront.getNomeCompleto());
        professorParaEditar.setEmail(professorDoFront.getEmail());
        professorParaEditar.setCpf(professorDoFront.getCpf());
        professorRepository.save(professorParaEditar);

    }
}
