package com.appsweb.tarea4.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.appsweb.tarea4.product.Foto;
import com.appsweb.tarea4.services.ComentarioService;
import com.appsweb.tarea4.services.FotoService;
import com.appsweb.tarea4.product.Log;
import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.services.LogService;
import com.appsweb.tarea4.services.ProductoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Controller
public class AdminController {

    @Autowired
    private FotoService fotoService;

    @Autowired
    private LogService logService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ComentarioService comentarioService;

    @GetMapping("/admin")
    public String admin(@AuthenticationPrincipal User user, Model model) {
        if (user != null && user.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
            List<Foto> fotos = fotoService.findAll();

            Map<Integer, String> descripciones = new HashMap<>();
            Map<Integer, String> correos = new HashMap<>();
            for (Foto foto : fotos) {
                Producto producto = productoService.findById(foto.getProductoId());
                descripciones.put(foto.getProductoId(), producto.getDescripcion());
                correos.put(foto.getProductoId(), producto.getEmailProductor());
            }

            model.addAttribute("fotos", fotos);
            model.addAttribute("descripciones", descripciones);
            model.addAttribute("correos", correos);

            return "admin";
        }
        return "redirect:/login";
    }

    @PostMapping("/admin/eliminar")
    public String eliminarFoto(@RequestParam("fotoId") Integer fotoId, @RequestParam("motivo") String motivo, @AuthenticationPrincipal UserDetails userDetails) {
        // Log para depuración
        System.out.println("Usuario autenticado: " + userDetails.getUsername());
        Foto foto = fotoService.getFotoById(fotoId);
        if (foto != null) {
            // Eliminar comentarios asociados
            comentarioService.deleteComentariosByFotoId(fotoId);
            // Eliminar foto
            fotoService.deleteFoto(foto);
            String mensaje = "Eliminada foto " + fotoId + " por usuario " + userDetails.getUsername() + ", motivo: " + motivo;
            Log log = new Log();
            log.setFecha(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            log.setMensaje(mensaje);
            logService.saveLog(log);
        }
        return "redirect:/admin";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
