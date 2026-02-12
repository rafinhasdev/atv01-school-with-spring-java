package br.com.erudio.model;


import jakarta.persistence.*;
import jdk.jfr.MemoryAddress;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "Cursos")
public class Cursos implements Serializable {
    private static final long SerialVersionUID = 1l;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String codigo;

    public Cursos() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cursos cursos = (Cursos) o;
        return Objects.equals(getId(), cursos.getId()) && Objects.equals(getNome(), cursos.getNome()) && Objects.equals(getCodigo(), cursos.getCodigo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNome(), getCodigo());
    }
}
