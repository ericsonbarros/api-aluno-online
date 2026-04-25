package br.com.alunoonline.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // serve para criar Get, Set e contrutor automatico.
@Entity // serve para indicar que uma classe Java é uma entidade.
@AllArgsConstructor // Gera um construtor com todos os argumentos da classe.
@NoArgsConstructor // Gera um construtor vazio (sem argumentos).
@Table(name = "professor") // Gera a tabela para o banco de dados.
public class Professor {

    // Atributos

    @Id // serve para definir qual atributo da sua classe será a chave primária.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // indicar que o valor da chave primária será gerado automaticamente pelo sistema.
    private Long id;
    private String nomeCompleto;
    private String email;
    private String cpf;

}
