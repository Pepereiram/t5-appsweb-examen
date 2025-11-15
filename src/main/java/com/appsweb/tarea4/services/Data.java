package com.appsweb.tarea4.services;

import java.util.List;

public class Data {
    private List<String> nombres;
    private List<String> emails;
    private List<String> celulares;
    private List<String> descripciones;
    private List<Integer> comunas;


    public Data() {
    }

    public Data(List<String> nombres, List<String> emails, List<String> celulares, List<String> descripciones, List<Integer> comunas) {
        this.nombres = nombres;
        this.emails = emails;
        this.celulares = celulares;
        this.descripciones = descripciones;
        this.comunas = comunas;
    }
    
    // Getters y Setters
    public List<String> getNombres() {
        return nombres;
    }

    public void setNombres(List<String> nombres) {
        this.nombres = nombres;
    }

    public List<String> getEmails() {
        return emails;
    }

    public void setEmails(List<String> emails) {
        this.emails = emails;
    }

    public List<String> getCelulares() {
        return celulares;
    }

    public void setCelulares(List<String> celulares) {
        this.celulares = celulares;
    }

    public List<String> getDescripciones() {
        return descripciones;
    }

    public void setDescripciones(List<String> descripciones) {
        this.descripciones = descripciones;
    }

    public List<Integer> getComunas() {
        return comunas;
    }

    public void setComunas(List<Integer> comunas) {
        this.comunas = comunas;
    }
}