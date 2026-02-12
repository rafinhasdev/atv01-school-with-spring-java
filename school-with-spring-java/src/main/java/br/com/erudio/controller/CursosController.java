package br.com.erudio.controller;


import br.com.erudio.model.Cursos;
import br.com.erudio.services.CursosServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursosController {

    @Autowired
    private CursosServices services;
    private Logger logger = LoggerFactory.getLogger(CursosController.class.getName());

    @GetMapping(value = "/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Cursos findById(@PathVariable("id") Long id) {
        return services.findById(id);
    }

    @GetMapping(
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public List<Cursos> findAll(){
        return services.findAll();
    }

    @GetMapping(params = "nome", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Cursos> findByNome(@RequestParam String nome){ return services.findByNome(nome);}

    @PostMapping(
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Cursos create(@RequestBody Cursos cursos) {
        return services.create(cursos);
    }

    @PutMapping(
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Cursos update(@RequestBody Cursos cursos) { return services.update(cursos); }

    @DeleteMapping(
            value = "/{id}"
    )
    public ResponseEntity<?> delete(@PathVariable("id") Long id){ services.delete(id); return ResponseEntity.noContent().build(); }

}
