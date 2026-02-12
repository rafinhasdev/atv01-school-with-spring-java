package br.com.erudio.services;

import br.com.erudio.exception.ResourceNotFoundException;
import br.com.erudio.model.Cursos;
import br.com.erudio.repository.CursoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;


@Service
public class CursosServices {

    private Logger logger = LoggerFactory.getLogger(CursosServices.class.getName());

    @Autowired
    CursoRepository repository;

    public List<Cursos> findAll(){
        logger.info("On in FindAll");

        return repository.findAll();
    }

    public List<Cursos> findByNome(String nome){
        logger.info("Searching courses by name");

        List<Cursos> cursos = repository.findByNomeContainingIgnoreCase(nome);

        if (cursos.isEmpty()){
            throw new ResourceNotFoundException("No courses found with this name!");
        }

        return cursos;
    }

    public Cursos findById(Long id){
        logger.info("On in findById");

        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));
    }

    public Cursos create(Cursos cursos){
        logger.info("On in Create");

        return repository.save(cursos);
    }

    public Cursos update(Cursos cursos){
        logger.info("On in Update");
        Cursos entity = repository.findById(cursos.getId()).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID!"));

        entity.setCodigo(cursos.getCodigo());
        entity.setNome(cursos.getNome());

        return repository.save(entity);

    }

    public void delete(Long id){
        repository.deleteById(id);
    }

}
