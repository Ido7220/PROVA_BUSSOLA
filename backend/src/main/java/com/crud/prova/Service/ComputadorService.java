package com.crud.prova.Service;

import com.crud.prova.Model.Computador;
import com.crud.prova.Repository.ComputadorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComputadorService {

    @Autowired
    private ComputadorRepository repository;

    //Criar/salvar(CREATE)
    public Computador salvar(Computador computador){
        return repository.save(computador);
    }


    public List<Computador> listarTodos(){
        return repository.findAll();
    }


    public Optional<Computador>buscarPorId(Long id){
        return repository.findById(id);
    }



    //UPDATE
    public Computador atualizar(Long id, Computador computadorAtualizado){
        Computador computador = repository.findById(id).orElseThrow(() -> new RuntimeException("Computador não encontrado" + id));
        computador.setNome(computadorAtualizado.getNome());
        computador.setCor(computadorAtualizado.getCor());
        computador.setDataFabricacao(computadorAtualizado.getDataFabricacao());

        return repository.save(computador);
    }

    //Deletar(DELETE)
    public void deletar(Long id){
        repository.deleteById(id);
    }
}
