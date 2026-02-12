package br.com.erudio.services;


import br.com.erudio.exception.ResourceNotFoundException;
import br.com.erudio.model.Professores;
import br.com.erudio.repository.ProfessoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProfessoresServices {

    @Autowired
    ProfessoresRepository repository;

    public List<Professores> findAll(){
        return repository.findAll();
    }

    public Professores findById(Long id){
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this Id!"));
    }

    public Professores create(Professores professores){
        return repository.save(professores);
    }

    public Professores update(Professores professores){

        var entity = repository.findById(professores.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this Id!"));
        entity.setNome(professores.getNome());
        entity.setMatricula(professores.getMatricula());

        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

}
