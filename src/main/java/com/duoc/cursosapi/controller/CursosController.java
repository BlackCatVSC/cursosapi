package com.duoc.cursosapi.controller;

import com.duoc.cursosapi.model.Cursos;
import com.duoc.cursosapi.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")

public class CursosController {
    private final CursoService cursoService;

    public CursosController(CursoService cursoService){
        this.cursoService=cursoService;
    }

    @GetMapping
    public List<Cursos> listarCursos(){
        return cursoService.obtenerCursos();
    }

    @GetMapping("/modalidades")
    public String[] listarModalidades(){
        return cursoService.obtenerModalidades();
    }

    @PostMapping
    public Cursos agregarCursos (@Valid @RequestBody Cursos cursos){
        return cursoService.guardarCursos(cursos);
    }
}
