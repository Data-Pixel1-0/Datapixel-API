
package com.sena.datapixel.controller;

import com.sena.datapixel.model.Producto;
import com.sena.datapixel.repository.ProductoRepository;
import com.sena.datapixel.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventario")
@CrossOrigin(origins = "*")
public class InventarioController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private InventarioService inventarioService;

    @GetMapping("/productos")
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @PostMapping("/guardar")
    public Producto guardar(@RequestBody Producto p) {
        return productoRepository.save(p);
    }

    // Esta es la ruta que usaría el robot (RF04)
    @PostMapping("/escaneo-robot")
    public String escaneo(@RequestBody Map<String, Object> payload) {
        String codigo = payload.get("codigo").toString();
        Integer cantidad = Integer.parseInt(payload.get("cantidad").toString());
        return inventarioService.procesarEscaneo(codigo, cantidad);
    }
    @Autowired
    private com.sena.datapixel.repository.UsuarioRepository usuarioRepository;

    @GetMapping("/usuarios")
    public List<com.sena.datapixel.model.Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @PostMapping("/usuarios/registro")
    public com.sena.datapixel.model.Usuario registrarUsuario(@RequestBody com.sena.datapixel.model.Usuario u) {
        return usuarioRepository.save(u);
    }

    @PostMapping("/usuarios/login")
    public String login(@RequestBody Map<String, String> credenciales) {
        String user = credenciales.get("username");
        String pass = credenciales.get("password");


        return usuarioRepository.findByUsuario(user)
                .map(u -> {
                    if (u.getClave().equals(pass)) {
                        return "BIENVENIDO: " + u.getUsuario() + " (Rol: " + u.getRol() + ")";
                    }
                    return "ERROR: Contraseña incorrecta.";
                }).orElse("ERROR: El usuario no existe.");
    }
}