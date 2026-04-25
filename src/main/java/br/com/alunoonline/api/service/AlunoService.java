package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service // onde você escreve a lógica de negócio do seu sistema.
public class AlunoService {

    @Autowired // Injeção de Dependências
    AlunoRepository alunoRepository;

    // Metodos

        // CRIAR ALUNOS
    public void criarAluno(Aluno aluno){
        alunoRepository.save(aluno);
    }

    // BUSCAR  todos os alunos - lista de alunos
    public List<Aluno> buscarTodosAlunos(){
         return alunoRepository.findAll();
    }

    // BUSCAR ALUNO POR ID
    public Optional<Aluno> buscarAlunoPorId(Long id) {
        return alunoRepository.findById(id);
    }

    // DELETAR ALUNO
    public void deletarAlunoPorId(Long id) {
        alunoRepository.deleteById(id);
    }

    // ATUALIZAR ALUNO
    public void atualizarAlunoPorId(Long  id, Aluno alunoDoFront){
        Optional<Aluno> AlunoDoBanco = buscarAlunoPorId(id);

        // Validar o aluno no banco de dados
        if (AlunoDoBanco.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Aluno nao encontrado no bando de dados!"
            );
        }
        Aluno alunoParaEditar = AlunoDoBanco.get();

        // Alterar cada um dos dados
        alunoParaEditar.setNomeCompleto(alunoDoFront.getNomeCompleto());
        alunoParaEditar.setEmail(alunoDoFront.getEmail());
        alunoParaEditar.setCpf(alunoDoFront.getCpf());
        alunoRepository.save(alunoParaEditar);
    }

}
