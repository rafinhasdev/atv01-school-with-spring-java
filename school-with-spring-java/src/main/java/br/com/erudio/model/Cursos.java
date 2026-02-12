package br.com.erudio.model;


import jakarta.persistence.*;
import jdk.jfr.MemoryAddress;

import java.io.Serializable;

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



}
