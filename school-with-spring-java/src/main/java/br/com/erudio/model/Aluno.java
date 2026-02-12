package br.com.erudio.model;


import jakarta.persistence.*;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "Aluno")
public class Aluno implements Serializable {

    private static final long SerialVersionUID = 1l;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @ManyToMany
    @JoinColumn(name = "id_curso")
    private Cursos cursos;

    @ManyToMany
    @JoinColumn(
            name = "Alunos_Disciplinas",
            joinsColumns = @JoinColumn(name = "id_alunos"),
            inverseJoinColumns = @JoinColumn(name = "id_disciplinas")
    )
    private Set<Disciplina> disciplina = new HashSet<>();

    // Construtores
    public Aluno() {
    }

    public Aluno(String nome, Cursos curso) {
        this.nome = nome;
        this.curso = curso;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Cursos getCurso() {
        return curso;
    }

    public void setCurso(Cursos curso) {
        this.curso = curso;
    }

    public Set<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(Set<Disciplina> disciplinas) {
        this.disciplinas = disciplinas;
    }
}
