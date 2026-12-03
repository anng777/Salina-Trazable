package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.VerificacionConsumidor;
import com.example.salinatrazable.domain.enums.ResultadoVerificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de acceso a datos de {@link VerificacionConsumidor}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface VerificacionConsumidorRepository extends JpaRepository<VerificacionConsumidor, Long> {

    /**
     * Devuelve las ultimas diez verificaciones.
     */
    List<VerificacionConsumidor> findTop10ByOrderByFechaVerificacionDesc();

    /**
     * Cuenta las verificaciones por resultado.
     */
    long countByResultado(ResultadoVerificacion resultado);
}
