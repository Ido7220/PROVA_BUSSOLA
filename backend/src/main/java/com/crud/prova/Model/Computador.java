package com.crud.prova.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "computador")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Computador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cor;

    @Column(name = "data_fabricacao", nullable = false)
    private Integer dataFabricacao;

    @OneToMany(mappedBy = "computador", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Periferico> perifericos = new ArrayList<>();


    public void addPeriferico(Periferico item) {
        perifericos.add(item);
        item.setComputador(this);
    }

    public void removePeriferico(Periferico tem) {
        perifericos.remove(tem);
        tem.setComputador(null);
    }
}
