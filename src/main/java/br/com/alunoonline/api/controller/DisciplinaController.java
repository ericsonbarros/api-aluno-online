package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.model.Disciplina;
import br.com.alunoonline.api.service.DisciplinaService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController // transforma uma classe Java em um endpoint de API.
@RequestMapping("/disciplinas") //  usada para definir o "endereço" (a rota) que o usuário deve acessar.
public class DisciplinaController {

   //  @Autowired // Injeção de Dependências.
    private final DisciplinaService disciplinaService;

    // Métodos

    //CRIAR DISCIPLINA
    @PostMapping // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.CREATED) // retornar quando o metodo for executado com sucesso.
    // @RequestBody - converte a requisição de aluno de JSON para Java.
    public void criarDisciplina(@RequestBody Disciplina disciplina){disciplinaService.criarDisciplina(disciplina);}
}
