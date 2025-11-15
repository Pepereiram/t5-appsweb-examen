package com.appsweb.tarea4.controllers;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.appsweb.tarea4.product.Comentario;
import com.appsweb.tarea4.product.Foto;
import com.appsweb.tarea4.services.FotoService;
import com.appsweb.tarea4.services.ComentarioService;
import com.appsweb.tarea4.product.FotoConComentario;


@Controller
public class FotoController {

    @Autowired
    private FotoService fotoService;

    @Autowired
    private ComentarioService comentarioService;

    private static final int PAGE_SIZE = 20;

    public FotoController(FotoService fotoService, ComentarioService comentarioService) {
        this.fotoService = fotoService;
        this.comentarioService = comentarioService;

    }

    @GetMapping("/subir-foto")
    public String showUploadForm() {
        return "subir-foto";
    }

    @PostMapping("/subir-foto")
    public String handleFileUpload(@RequestParam("file") MultipartFile file, Model model) {
        try {
            fotoService.saveFoto(file);
            model.addAttribute("message", "Foto subida y procesada exitosamente");
        } catch (IOException e) {
            model.addAttribute("message", "Error al procesar la foto");
        }
        return "subir-foto";
    }

    @GetMapping("/fotos")
    public String mostrarFotos(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, PAGE_SIZE);
        Page<Foto> fotoPage = fotoService.getPaginas(pageable);

        List<FotoConComentario> fotosConComentario = fotoPage.getContent().stream()
                .map(foto -> new FotoConComentario(foto, comentarioService.contarComentariosPorFoto(foto.getId())))
                .collect(Collectors.toList());

        model.addAttribute("fotosConComentario", fotosConComentario);
        model.addAttribute("currentPage", fotoPage.getNumber());
        model.addAttribute("totalPages", fotoPage.getTotalPages());

        return "fotos";
    }

    @GetMapping("uploads/medium/{nombreArchivo}")
    public String mostrarFoto(@PathVariable String nombreArchivo, Model model) {
        Foto foto = fotoService.getFotoByNombreArchivo(nombreArchivo); // Obtener la foto por nombre de archivo
        List<Comentario> comentarios = comentarioService.getComentariosByFotoId(foto.getId()); // Obtener comentarios por foto

        model.addAttribute("foto", foto);
        model.addAttribute("comentarios", comentarios);
        model.addAttribute("nuevoComentario", new Comentario());
        return "ver-foto";
    }

    @PostMapping("/uploads/medium/{nombreArchivo}/comentarios")
    public String agregarComentario(@PathVariable String nombreArchivo,
                                    @RequestParam("nombre") String nombre,
                                    @RequestParam("comentario") String comentario,
                                    @RequestParam("fecha") String fecha,
                                    @RequestParam("idFoto") int idFoto) {

        Comentario nuevoComentario = new Comentario(nombre, LocalDateTime.now(), comentario, idFoto);
        comentarioService.guardarComentario(nuevoComentario);
        return "redirect:/fotos/" + nombreArchivo;
    }

}