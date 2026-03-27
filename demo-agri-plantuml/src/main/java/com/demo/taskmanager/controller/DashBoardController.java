package com.demo.taskmanager.controller;

import com.demo.taskmanager.model.DashBoard;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/dashboards")
@CrossOrigin(origins = "*")
public class DashBoardController {

    private List<DashBoard> dashboards = new ArrayList<>();

    @GetMapping
    public List<DashBoard> listar() { return dashboards; }

    @PostMapping
    public DashBoard crear(@RequestBody DashBoard dashboard) {
        dashboard.setId((long) (dashboards.size() + 1));
        dashboards.add(dashboard);
        return dashboard;
    }

    @GetMapping("/{id}")
    public DashBoard buscar(@PathVariable Long id) {
        return dashboards.stream()
            .filter(d -> d.getId().equals(id))
            .findFirst().orElse(null);
    }
}