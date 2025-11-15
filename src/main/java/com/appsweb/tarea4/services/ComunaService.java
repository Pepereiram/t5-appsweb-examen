package com.appsweb.tarea4.services;

import com.appsweb.tarea4.product.Comuna;
import com.appsweb.tarea4.product.repository.ComunaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class ComunaService {

    @Autowired
    private ComunaRepository comunaRepository;

    public String getNombreComunaById(Integer id) {
        Comuna comuna = comunaRepository.findById(id).orElse(null);
        return comuna != null ? comuna.getNombre() : "Desconocida";
    }

    public Integer findComunaIdByNombre(String nombre) {
        Comuna comuna = comunaRepository.findByNombre(nombre);
        return comuna != null ? comuna.getId() : null;
    }
}
