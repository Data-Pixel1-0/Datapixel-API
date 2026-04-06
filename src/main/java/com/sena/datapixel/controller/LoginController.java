package com.sena.datapixel.controller;

import com.sena.datapixel.model.Usuario;
import com.sena.datapixel.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Optional;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public String iniciarSesion(@RequestParam String usuario,
                                @RequestParam String clave,
                                Model model) {

        Optional<Usuario> userOpt = usuarioRepository.findByUsuario(usuario);

        if (userOpt.isPresent() && userOpt.get().getClave().equals(clave)) {
            return "redirect:/dashboard";
        } else {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "index";
        }
    }

    @PostMapping("/registrar")
    public String registrarUsuario(@RequestParam String usuario,
                                   @RequestParam String clave,
                                   Model model) {
        try {
            Usuario nuevoUsuario = new Usuario();
            nuevoUsuario.setUsuario(usuario);
            nuevoUsuario.setClave(clave);

            usuarioRepository.save(nuevoUsuario);

            model.addAttribute("mensaje", "Registro exitoso. ¡Inicia sesión!");
            return "index";
        } catch (Exception e) {
            model.addAttribute("error", "Error: El usuario ya existe o fallo de base de datos");
            return "registro";
        }
    }
}