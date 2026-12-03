package com.example.salinatrazable.repository;

import com.example.salinatrazable.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio de acceso a datos de {@link Cliente}.
 * Forma parte de la capa repository de la arquitectura por capas.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Busca un cliente por correo.
     */
    Optional<Cliente> findByCorreoIgnoreCase(String correo);

    /**
     * Indica si el correo ya esta registrado.
     */
    boolean existsByCorreoIgnoreCase(String correo);
}
