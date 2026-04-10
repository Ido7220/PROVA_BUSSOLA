package com.crud.prova.Repository;

import com.crud.prova.Model.Periferico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerifericoRepository extends JpaRepository<Periferico,Long> {
}
