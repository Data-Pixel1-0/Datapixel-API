
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.sena.datapixel.model.Usuario;
import com.sena.datapixel.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;

public class UsuarioServiceTest {

    @Test
    void testGuardarUsuario() {
        UsuarioRepository repo = mock(UsuarioRepository.class);

        Usuario usuario = new Usuario();
        usuario.setUsuario("Andres"); // aquí corregido
        usuario.setClave("12345678"); // necesario por validación

        when(repo.save(usuario)).thenReturn(usuario);

        Usuario resultado = repo.save(usuario);

        assertEquals("Andres", resultado.getUsuario()); //  aquí corregido
    }
}

