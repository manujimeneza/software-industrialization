package com.demo.taskmanager.controller;

import com.demo.taskmanager.model.Diagnostico;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/diagnosticos")
@CrossOrigin(origins = "*")
public class DiagnosticoController {

    private List<Diagnostico> diagnosticos = new ArrayList<>();

    @GetMapping
    public List<Diagnostico> listar() { return diagnosticos; }

    @PostMapping
    public Diagnostico crear(@RequestBody Diagnostico diagnostico) {
        diagnostico.setId((long) (diagnosticos.size() + 1));
        diagnosticos.add(diagnostico);
        return diagnostico;
    }

    @GetMapping("/{id}")
    public Diagnostico buscar(@PathVariable Long id) {
        return diagnosticos.stream()
            .filter(d -> d.getId().equals(id))
            .findFirst().orElse(null);
    }
}