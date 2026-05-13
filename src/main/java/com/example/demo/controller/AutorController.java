package com.example.demo.controller;

import com.example.demo.entities.Autor;
import com.example.demo.services.AutorService;
import com.example.demo.services.AutorServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/autores")
public class AutorController {

    private final AutorService service;

    public AutorController(AutorService service){
        this.service = service;
    }

    @GetMapping
    public List<Autor> getAll() throws Exception {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Autor getById(@PathVariable Long id) throws Exception {
        return service.findById(id);
    }

    @PostMapping
    public Autor save(@RequestBody Autor autor) throws Exception {
        return service.save(autor);
    }

    @PutMapping("/{id}")
    public Autor update(@PathVariable Long id, @RequestBody Autor autor) throws Exception {
        return service.update(id, autor);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable Long id) throws Exception {
        return service.delete(id);
    }
}
