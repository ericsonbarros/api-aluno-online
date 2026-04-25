package br.com.alunoonline.api.controller;

import br.com.alunoonline.api.model.Aluno;
import br.com.alunoonline.api.model.Professor;
import br.com.alunoonline.api.service.ProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController // transforma uma classe Java em um endpoint de API.
@RequestMapping("/professores") //  usada para definir o "endereço" (a rota) que o usuário deve acessar.
public class ProfessorController {

    // @Autowired // Injeção de Dependências.
    private final ProfessorService professorService;

    // Métodos

    //CRIAR PROFESSOR
    @PostMapping // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.CREATED)  // retornar quando o metodo for executado com sucesso.
    // @RequestBody - converte a requisição de aluno de JSON para Java.
    public void criarProfessor(@RequestBody Professor professor) {
        professorService.criarprofessor(professor);
    }

    // BUSCAR  TODOS PROFESSORES
    @GetMapping  // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.OK) // retornar quando o metodo for executado com sucesso.
    public List<Professor> listarProfessores() {
        return professorService.buscarTodosProfessores();
    }

    // BUSCAR PROFESSOR POR  ID
    @GetMapping("/{id}") // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.OK) // retornar quando o metodo for executado com sucesso.
    public Optional<Professor> buscarProfessorPorId(@PathVariable Long id) {
        return professorService.buscarProfessorPorId(id);
    }

    // DELETAR PROFESSOR POR ID
    @DeleteMapping("/{id}") // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.NO_CONTENT) // retornar quando o metodo for executado com sucesso.
    public void deletarProfessorPorId(@PathVariable Long id) {
        professorService.deletarProfessorPorId(id);
    }

    // ATUALIZAR PROFESSOR
    @PutMapping("/{id}") // atalho moderno para lidar com requisições HTTP.
    @ResponseStatus(HttpStatus.NO_CONTENT) // retornar quando o metodo for executado com sucesso.
    public void atualizarProfessorPorId(@RequestBody Professor professor, @PathVariable Long id) {
        professorService.atualizarProfessorPorId(id, professor);
    }
}
