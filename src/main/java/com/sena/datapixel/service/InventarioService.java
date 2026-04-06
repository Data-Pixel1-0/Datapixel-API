package com.sena.datapixel.service;


import com.sena.datapixel.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventarioService {
    @Autowired
    private ProductoRepository productoRepository;

    public String procesarEscaneo(String codigo, Integer cantidad) {
        return productoRepository.findByCodigoBarras(codigo)
                .map(p -> {
                    p.setStockActual(cantidad);
                    productoRepository.save(p);
                    if (p.getStockActual() <= p.getStockMinimo()) {
                        return "ALERTA: Stock bajo para " + p.getNombre() + " (Quedan: " + cantidad + ")";
                    }
                    return "Inventario actualizado: " + p.getNombre();
                }).orElse("ERROR: El código " + codigo + " no existe en el sistema.");
    }
}