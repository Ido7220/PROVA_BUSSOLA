package com.crud.prova.Controller;

import com.crud.prova.Model.Computador;
import com.crud.prova.Service.ComputadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/computadores")
public class ComputadorController {
    @Autowired
    private ComputadorService service;

    //Criar
    @PostMapping
    public Computador criar(@RequestBody Computador computador){

        return service.salvar(computador);
    }

    //Listar
    @GetMapping
    public List<Computador> listar(){
        return service.listarTodos();
    }



    //Atualizar
    @PutMapping("/{id}")
    public Computador atualizar(@PathVariable Long id, @RequestBody Computador computador){
        computador.setId(id);
        return service.salvar(id);
    }

    //Deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }
}
