package com.appsweb.tarea4.controllers;

import com.appsweb.tarea4.product.NotaProducto;
import com.appsweb.tarea4.services.NotaProductoService;
import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.services.ProductoService;
import com.appsweb.tarea4.services.ComunaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Map;

@Controller
public class NotaProductoController {

    @Autowired
    private final NotaProductoService notaProductoService;

    @Autowired
    private final ProductoService productoService;

    @Autowired
    private final ComunaService comunaService;

    @Autowired
    public NotaProductoController(NotaProductoService notaProductoService,
                                ProductoService productoService,
                                ComunaService comunaService) {
        this.notaProductoService = notaProductoService;
        this.productoService = productoService;
        this.comunaService = comunaService;
    }

    @GetMapping("/ver-notas")
    public String verNotas(Model model, @RequestParam(defaultValue = "0") int page) {
        int pageSize = 5;
        List<Producto> productos = productoService.getProductsPage(page, pageSize);

        if (productos.isEmpty()) {
            System.out.println("No se encontraron productos.");
        } else {
            System.out.println("Productos encontrados: " + productos.size());
            for (Producto producto : productos) {
                System.out.println("Producto: " + producto.getNombreProductor());
            }
        }

        Map<Integer, String> comunas = new HashMap<>();
        for (Producto producto : productos) {
            String comunaNombre = comunaService.getNombreComunaById(producto.getComunaId());
            comunas.put(producto.getId(), comunaNombre);
        }

        // Crear un mapa para asociar productos con sus promedios de notas
        Map<Integer, Double> averageNotas = new HashMap<>();
        for (Producto producto : productos) {
            Double averageNota = notaProductoService.getAverageNota(producto.getId());
            averageNotas.put(producto.getId(), averageNota != null ? averageNota : 0.0);
        }

        model.addAttribute("productos", productos);
        model.addAttribute("averageNotas", averageNotas);
        model.addAttribute("comunas", comunas);
        model.addAttribute("currentPage", page);
        return "ver-notas";
    }

    

    @PostMapping("/evaluar")
    public String evaluarProducto(@RequestParam("id_producto") Integer id_producto, 
                                  @RequestParam("nota") Integer nota, 
                                  Model model) {
        NotaProducto nuevaNota = new NotaProducto();
        nuevaNota.setId_producto(id_producto);
        nuevaNota.setNota(nota);
        notaProductoService.saveNotaProducto(nuevaNota);

        return "redirect:/ver-notas";
    }

}