package com.appsweb.tarea4.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.appsweb.tarea4.product.repository.ProductoRepository;
import com.appsweb.tarea4.services.ProductoService;
import com.appsweb.tarea4.product.Pedido;
import com.appsweb.tarea4.product.Producto;
import com.appsweb.tarea4.product.repository.PedidoRepository;


@Controller
public class AppController {
    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private ProductoService productoService;

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @GetMapping("/agregar-pedido")
    public String agregarPedido() {
        return "agregar-pedido";
    }

    @Autowired
    private PedidoRepository pedidoRepository;

    @GetMapping("/ver-pedidos")
    public String verPedidos(Model model, @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, 20);
        Page<Pedido> pedidosPage = pedidoRepository.findAll(pageable);
        model.addAttribute("productos", pedidosPage.getContent());
        model.addAttribute("hasPrevious", pedidosPage.hasPrevious());
        model.addAttribute("hasNext", pedidosPage.hasNext());
        return "ver-pedidos";
    }

    
}


