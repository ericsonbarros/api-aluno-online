package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.service.AlunoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController // transforma uma classe Java em um endpoint de API.
@RequestMapping("/alunos") //  usada para definir o "endereço" (a rota) que o usuário deve acessar.
public class AlunoController {


    // @Autowired // Injeção de Dependências.
    private final AlunoService alunoService;

    // Métodos

    //CRIAR ALUNOS
    @PostMapping // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.CREATED) // retornar quando o metodo for executado com sucesso.
    // @RequestBody - converte a requisição de aluno de JSON para Java.
    public void criarAluno(@RequestBody Aluno aluno){
        alunoService.criarAluno(aluno);
    }

    // BUSCAR  TODOS ALUNOS
    @GetMapping  // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.OK) // retornar quando o metodo for executado com sucesso.
    public List<Aluno> listarAlunos(){
        return alunoService.buscarTodosAlunos();
    }

    // BUSCAR POR ALUNO ID
    @GetMapping("/{id}") // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.OK) // retornar quando o metodo for executado com sucesso.
    public Optional<Aluno> buscarAlunoPorId(@PathVariable Long id){
        return alunoService.buscarAlunoPorId(id);
    }

    // DELETAR ALUNO POR ID
    @DeleteMapping("/{id}") // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.NO_CONTENT) // retornar quando o metodo for executado com sucesso.
    public void deletarAlunoPorId(@PathVariable Long id){
        alunoService.deletarAlunoPorId(id);
    }

    // ATUALIZAR ALUNO
    @PutMapping("/{id}") // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.NO_CONTENT) // retornar quando o metodo for executado com sucesso.
    public void atualizarAlunoPorId(@RequestBody Aluno aluno, @PathVariable Long id){
        alunoService.atualizarAlunoPorId(id, aluno);

    }

}
