package com.appsweb.tarea4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ui.Model;


import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.product.Tipo;
import com.appsweb.tarea4.product.repository.ProductoRepository;
import com.appsweb.tarea4.services.ComunaService;
import com.appsweb.tarea4.services.ProductoService;
import com.appsweb.tarea4.services.FotoService;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ProductoController {
    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ComunaService comunaService;

    @Autowired
    private FotoService fotoService;

    @GetMapping("/agregar-producto")
    public String agregarProducto() {
        return "agregar-producto";
    }

    @PostMapping("/agregar-producto")
    public String agregarProducto(
            @RequestParam("product") List<String> tiposProducto,
            @RequestParam("producto[]") List<String> productos,
            @RequestParam("description") String descripcion,
            @RequestParam("region") String region,
            @RequestParam("comuna") String comuna,
            @RequestParam("nombre-productor") String nombreProductor,
            @RequestParam("email-productor") String emailProductor,
            @RequestParam("celular-productor") String celularProductor,
            @RequestParam("picture-1") MultipartFile picture1,
            @RequestParam(value = "picture-2", required = false) MultipartFile picture2,
            @RequestParam(value = "picture-3", required = false) MultipartFile picture3,
            Model model) {
        
        try {
            // Obtener ID de la comuna
            Integer comunaId = comunaService.findComunaIdByNombre(comuna);

            if (comunaId == null) {
                model.addAttribute("message", "Comuna no encontrada.");
                return "agregar-producto";
            }
            
            Tipo tipoProducto = Tipo.valueOf(tiposProducto.get(0).toLowerCase());
            // Crear el producto
            Producto producto = new Producto();
            producto.setTipo(tipoProducto); // Puedes manejar múltiples tipos si es necesario
            producto.setDescripcion(descripcion);
            producto.setComunaId(comunaId);
            producto.setNombreProductor(nombreProductor);
            producto.setEmailProductor(emailProductor);
            producto.setCelularProductor(celularProductor);

            // Guardar el producto
            producto = productoService.saveProducto(producto);

            // Guardar las imágenes
            fotoService.saveFotoReal(picture1, producto.getId());
            if (picture2 != null) {
                fotoService.saveFotoReal(picture2, producto.getId());
            }
            if (picture3 != null) {
                fotoService.saveFotoReal(picture3, producto.getId());
            }

            model.addAttribute("message", "Producto agregado exitosamente");
        } catch (Exception e) {
            model.addAttribute("message", "Error al agregar el producto");
            e.printStackTrace();
        }
        return "agregar-producto";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(Model model, IllegalArgumentException ex) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
