package com.duoc.cursosapi.service;
import com.duoc.cursosapi.model.Cursos;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class CursoService {
    private List<Cursos> listarCursos = new ArrayList<>();

    private String[] modalidades = {"Presencial", "Online", "Hibrido"};

    public CursoService(){
        listarCursos.add(new Cursos(1, "FullStack I", "Marcelo Crisostomo", 100));
        listarCursos.add(new Cursos(2, "Base de Datos II", "German Barrientos", 120));
        listarCursos.add(new Cursos(3, "IA", "Gio", 150));
    }

    public  List<Cursos> obtenerCursos(){
        return listarCursos;
    }

    public String[]obtenerModalidades(){
        return modalidades;
    }

    public Cursos guardarCursos(Cursos cursos){
        listarCursos.add(cursos);
        return cursos;
    }
}
