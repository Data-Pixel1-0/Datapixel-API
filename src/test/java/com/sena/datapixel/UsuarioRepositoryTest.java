package com.sena.datapixel;

import com.sena.datapixel.model.Usuario;
import com.sena.datapixel.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    public void testGuardarUsuario() {
        // 1. Creamos el objeto
        Usuario user = new Usuario();
        user.setUsuario("profe_test");
        user.setClave("clave12345");

        // 2. Lo guardamos
        Usuario guardado = usuarioRepository.save(user);

        // 3. Verificamos que funcionó (esto es lo que el profe quiere ver)
        assertNotNull(guardado.getId(), "El ID no debería ser nulo tras guardar");
        assertEquals("profe_test", guardado.getUsuario());
    }
}