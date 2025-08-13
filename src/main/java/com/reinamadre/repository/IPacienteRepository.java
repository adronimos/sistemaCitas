package com.reinamadre.repository;

import com.reinamadre.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface IPacienteRepository extends JpaRepository<Paciente, Long> {

    @Query("SELECT p FROM Paciente p WHERE p.nombre = :nombre")
    Optional<Paciente> findByNombre(String nombre);
}
