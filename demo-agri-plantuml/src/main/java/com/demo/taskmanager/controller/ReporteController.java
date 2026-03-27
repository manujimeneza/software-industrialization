package com.demo.taskmanager.controller;

import com.demo.taskmanager.model.Reporte;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "*")
public class ReporteController {

    private List<Reporte> reportes = new ArrayList<>();

    @GetMapping
    public List<Reporte> listar() {
        return reportes;
    }

    @PostMapping
    public Reporte crear(@RequestBody Reporte reporte) {
        reporte.setId((long) (reportes.size() + 1));
        reportes.add(reporte);
        return reporte;
    }

    @GetMapping("/{id}")
    public Reporte buscar(@PathVariable Long id) {
        return reportes.stream()
            .filter(r -> r.getId().equals(id))
            .findFirst().orElse(null);
    }
}