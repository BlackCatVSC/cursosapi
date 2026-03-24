package com.duoc.cursosapi.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Cursos {
    @NotNull(message = "El id no puede venir nulo")
    private Integer id;

    @NotBlank(message = "El nombre del curso no puede estar vacio")
    private String nombre;

    @NotBlank(message = "El docente no puede estar vacio")
    private String docente;

    @NotNull
    private Integer horas;

    public Cursos(){

    }

    public Cursos(Integer id, String nombre, String docente, Integer horas){
        this.id=id;
        this.nombre=nombre;
        this.docente=docente;
        this.horas=horas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    public Integer getHoras() {
        return horas;
    }

    public void setHoras(Integer horas) {
        this.horas = horas;
    }

}
