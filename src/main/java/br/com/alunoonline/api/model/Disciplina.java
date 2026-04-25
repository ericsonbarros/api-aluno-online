package br.com.alunoonline.api.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // serve para indicar que uma classe Java é uma entidade.
@Data // serve para criar Get, Set e contrutor automatico.
@AllArgsConstructor // Gera um construtor com todos os argumentos da classe.
@NoArgsConstructor // Gera um construtor vazio (sem argumentos).
@Table(name = "disciplina") // Gera a tabela para o banco de dados.
public class Disciplina {

    // Atributos

    @Id // serve para definir qual atributo da sua classe será a chave primária.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // indicar que o valor da chave primária será gerado automaticamente pelo sistema.
    private Long id;
    private String nome;
    private String descricao;
    private Integer cargaHoraria;
    @ManyToOne // mapear relacionamentos do tipo "muitos para um" entre duas entidades.
    @JoinColumn(name = "professor_id") // definir qual coluna no banco de dados será a chave estrangeira (Foreign Key) de um relacionamento.
    private Professor professor;
}
