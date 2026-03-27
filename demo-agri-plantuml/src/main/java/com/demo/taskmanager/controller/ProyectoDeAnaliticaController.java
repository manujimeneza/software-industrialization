package com.demo.taskmanager.controller;

import com.demo.taskmanager.model.ProyectoDeAnalitica;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*")
public class ProyectoDeAnaliticaController {

    private List<ProyectoDeAnalitica> proyectos = new ArrayList<>();

    @GetMapping
    public List<ProyectoDeAnalitica> listar() { return proyectos; }

    @PostMapping
    public ProyectoDeAnalitica crear(@RequestBody ProyectoDeAnalitica proyecto) {
        proyecto.setId((long) (proyectos.size() + 1));
        proyectos.add(proyecto);
        return proyecto;
    }

    @GetMapping("/{id}")
    public ProyectoDeAnalitica buscar(@PathVariable Long id) {
        return proyectos.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst().orElse(null);
    }
}