package com.proyecto.svc_prestamos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.svc_prestamos.model.Prestamo;

public interface PrestamoRepository extends JpaRepository<Prestamo, String>{

    Optional<Prestamo> findById(String id);

}
