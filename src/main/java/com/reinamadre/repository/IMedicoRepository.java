package com.reinamadre.repository;

import com.reinamadre.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface IMedicoRepository extends JpaRepository<Medico, Long> {

    @Query("SELECT m FROM Medico m WHERE m.nombre = :nombre")
    Optional<Medico> findByNombre(String nombre);

}
