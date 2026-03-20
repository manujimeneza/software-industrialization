package com.demo.taskmanager.controller;

import com.demo.taskmanager.model.Agricultorr;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/agricultores")
@CrossOrigin(origins = "*")
public class AgricultorController {

    private List<Agricultor> agricultores = new ArrayList<>();

    @GetMapping
    public List<Agricultor> listar() {
        return agricultores;
    }

    @PostMapping
    public Agricultor crear(@RequestBody Agricultor agricultor) {
        agricultor.setId((long) (agricultores.size() + 1));
        agricultores.add(agricultor);
        return agricultor;
    }
}