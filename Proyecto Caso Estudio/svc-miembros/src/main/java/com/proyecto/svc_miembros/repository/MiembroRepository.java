package com.proyecto.svc_miembros.repository;

import com.proyecto.svc_miembros.model.Miembro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MiembroRepository extends JpaRepository<Miembro, String> {

    Optional<Miembro> findById(String id);

}
