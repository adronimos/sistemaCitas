package com.reinamadre.repository;

import com.reinamadre.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ICitaRepository extends JpaRepository<Cita, Long> {

    @Query("SELECT C FROM Cita C WHERE C.status = true")
    List<Cita> findAllActive();

    @Query("SELECT C FROM Cita C WHERE C.status = false")
    List<Cita> findAllInActive();

    @Query("SELECT C FROM Cita C " +
            "WHERE C.medico.id = :id " +
            "AND (C.fechaHoraInicio BETWEEN :fechaHoraInicio AND :fechaHoraFin OR C.fechaHoraFin BETWEEN :fechaHoraInicio AND :fechaHoraFin)")
    Optional<Cita> validarTraslape(Long id, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin);
}
