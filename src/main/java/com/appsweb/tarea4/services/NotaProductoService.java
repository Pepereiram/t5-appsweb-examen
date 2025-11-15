package com.appsweb.tarea4.services;

import com.appsweb.tarea4.product.NotaProducto;
import com.appsweb.tarea4.product.repository.NotaProductoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotaProductoService {

    @Autowired
    private final NotaProductoRepository notaProductoRepository;

    @Autowired
    public NotaProductoService(NotaProductoRepository notaProductoRepository) {
        this.notaProductoRepository = notaProductoRepository;
    }

    public Double getAverageNota(Integer id_producto) {
        Double averageNota = notaProductoRepository.findAverageNotaByProductoId(id_producto);
        return averageNota != null ? averageNota : 0.0;
    }

    public NotaProducto saveNotaProducto(NotaProducto notaProducto) {
        return notaProductoRepository.save(notaProducto);
    }

    public List<NotaProducto> getAllNotas() {
        return notaProductoRepository.findAll();
    }

    public Optional<NotaProducto> findById(Long id) {
        return notaProductoRepository.findById(id);
    }

    public void deleteById(Long id) {
        notaProductoRepository.deleteById(id);
    }
}