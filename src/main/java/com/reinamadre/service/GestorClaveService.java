package com.reinamadre.service;

import org.springframework.stereotype.Service;
import org.mindrot.jbcrypt.BCrypt;


@Service
public class GestorClaveService {

    public String hashClave(String clave_acceso) {
        return BCrypt.hashpw(clave_acceso, BCrypt.gensalt(12));
    }

    public boolean verificarClave(String clave_acceso, String clave_hash) {
        return BCrypt.checkpw(clave_acceso, clave_hash);
    }

}
