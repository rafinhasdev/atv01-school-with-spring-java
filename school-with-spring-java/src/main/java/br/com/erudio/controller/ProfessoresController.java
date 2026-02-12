package br.com.erudio.controller;


import br.com.erudio.model.Professores;
import br.com.erudio.services.ProfessoresServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessoresController {

    @Autowired
    private ProfessoresServices services;

    @GetMapping(value = "/{id}",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public Professores findById(@PathVariable("id") Long id) { return services.findById(id); }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Professores> findAll(){ return services.findAll(); }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public Professores create(@RequestBody Professores professores){ return services.create(professores); }

    @PutMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Professores update(@RequestBody Professores professores) {
        return services.update(professores);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        services.delete(id);
        return ResponseEntity.noContent().build();
    }

}
