package com.example.demo.controller;

import com.example.demo.entities.Localidad;
import com.example.demo.services.LocalidadService;
import com.example.demo.services.LocalidadServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/localidades")
public class LocalidadController {

    private final LocalidadService service;

    public LocalidadController(LocalidadService service){
        this.service = service;
    }

    @GetMapping
    public List<Localidad> getAll() throws Exception {
        return service.findAll();
    }

    @PostMapping
    public Localidad save(@RequestBody Localidad localidad) throws Exception {
        return service.save(localidad);
    }
    @GetMapping("/{id}")
    public Localidad getById(@PathVariable Long id) throws Exception {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Localidad update(@PathVariable Long id, @RequestBody Localidad localidad) throws Exception {
        return service.update(id, localidad);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) throws Exception {
        return service.delete(id);
    }
}