package com.crud.prova.Service;

import com.crud.prova.Model.Computador;
import com.crud.prova.Model.Periferico;
import com.crud.prova.Repository.ComputadorRepository;
import com.crud.prova.Repository.PerifericoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PerifericoService {

    @Autowired
    private PerifericoRepository perifericoRepository;

    @Autowired
    private ComputadorRepository computadorRepository;

    public Periferico salvar(Long computadorId, Periferico periferico){
        Computador computador = computadorRepository.findById(computadorId).orElseThrow(() -> new RuntimeException("Computador não encontrado com id" + computadorId));
        return perifericoRepository.save(periferico);
    }

    public List<Periferico> listarPorComputador(Long computadorId){
        return perifericoRepository.findById(computadorId);
    }

    public Optional<Periferico> buscarPorId(Long id) {
        return perifericoRepository.findById(id);
    }

    //UPDATE
    public Periferico atualizar(Long id, Periferico dadosAtualizados) {
        Periferico periferico = perifericoRepository.findById(id).orElseThrow(()-> new RuntimeException("Periférico não encontrado" + id));
        periferico.setNome(dadosAtualizados.getNome());
        return perifericoRepository.save(periferico);
    }

    //Deletar
    public void deletar(Long id) {
        Periferico periferico = perifericoRepository.findById(id).orElse(null);
        Computador computador = periferico.getComputador();
        computador.removePeriferico(periferico);
        perifericoRepository.deleteById(id);
    }
}
