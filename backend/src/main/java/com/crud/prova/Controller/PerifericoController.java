package com.crud.prova.Controller;

import com.crud.prova.Model.Periferico;
import com.crud.prova.Service.PerifericoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "https://localhost:4200")
public class PerifericoController {

    @Autowired
    private PerifericoService perifericoService;

    @GetMapping("/computadores/{computadorId}/perifericos")
    public ResponseEntity<List<Periferico>> listarPorComputador(@PathVariable Long computadorId){
        return ResponseEntity.ok(perifericoService.listarPorComputador(computadorId));
    }

    @GetMapping("/perifericos/{id}")
    public ResponseEntity<Periferico> buscarPorId(@PathVariable Long id) {
        return perifericoService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/computadores/{computadorId}/perifericos")
    public ResponseEntity<Periferico> criar(@PathVariable Long computadorId, @RequestBody Periferico periferico) {
        try {
            Periferico salvo = perifericoService.salvar(computadorId, periferico);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }


    }

    @PutMapping("/perifericos/{id}")
    public ResponseEntity<Periferico> atualizar (@PathVariable Long id,
                                                 @RequestBody Periferico periferico){
        try {
            return ResponseEntity.ok(perifericoService.atualizar(id, periferico));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
