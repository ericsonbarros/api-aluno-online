package br.com.alunoonline.api.service;

import br.com.alunoonline.api.model.Disciplina;
import br.com.alunoonline.api.repository.DisciplinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service // onde você escreve a lógica de negócio do seu sistema.
public class DisciplinaService {

    @Autowired // Injeção de Dependências
    private DisciplinaRepository disciplinaRepository;

    // Metodos

    // CRIAR DISCIPLINA
    public void criarDisciplina(Disciplina disciplina){disciplinaRepository.save(disciplina);}

}
