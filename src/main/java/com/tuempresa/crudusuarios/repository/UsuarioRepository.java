package com.tuempresa.crudusuarios.repository;

import com.tuempresa.crudusuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}