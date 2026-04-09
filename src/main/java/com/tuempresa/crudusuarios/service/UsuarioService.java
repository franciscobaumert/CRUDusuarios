package com.tuempresa.crudusuarios.service;

import com.tuempresa.crudusuarios.model.Usuario;
import com.tuempresa.crudusuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listar() { return repository.findAll(); }
    public Usuario guardar(Usuario usuario) { return repository.save(usuario); }
    public void eliminar(Long id) { repository.deleteById(id); }
}