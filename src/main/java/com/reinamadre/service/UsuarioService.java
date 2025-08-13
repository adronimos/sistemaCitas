package com.reinamadre.service;

import com.reinamadre.dto.UsuarioRequest;
import com.reinamadre.dto.UsuarioResponse;
import com.reinamadre.model.Usuario;
import com.reinamadre.repository.IUsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private final IUsuarioRepository repository;
    private final GestorClaveService gestorClaveService;

    public UsuarioService(
        IUsuarioRepository repository,
        GestorClaveService gestorClaveService
    ) {
        this.repository = repository;
        this.gestorClaveService = gestorClaveService;
    }

    @Transactional
    public List<UsuarioResponse> findAll() {
        List<Usuario> usuarios = this.repository.findAll();
        List<UsuarioResponse> usuariosResponse = usuarios.stream().map(usuario -> new UsuarioResponse(
                usuario.getId(),
                usuario.getCorreo(),
                usuario.getCuenta(),
                usuario.isActivo()
        )).toList();
        return usuariosResponse;
    }

    @Transactional
    public UsuarioResponse create(UsuarioRequest request) throws Exception {
        if(request == null || request.getCorreo() == null || request.getClave() == null) {
            throw new IllegalArgumentException("El correo y la clave son obligatorios");
        }

        Usuario persistido = this.repository.save(new Usuario(
                request.getCorreo(),
                this.gestorClaveService.hashClave(request.getClave())
        ));

        UsuarioResponse response = new UsuarioResponse(
                persistido.getId(),
                persistido.getCorreo(),
                persistido.getCuenta(),
                persistido.isActivo()
        );
        return response;

    }

}
