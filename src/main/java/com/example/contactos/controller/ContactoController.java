package com.example.contactos.controller;

import com.example.contactos.model.Contacto;
import com.example.contactos.service.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/contactos")
public class ContactoController {

    @Autowired
    private ContactoService service;

    @GetMapping
    public List<Contacto> listar() {
        return service.listar();
    }

    @PostMapping
    public Contacto crear(@RequestBody Contacto contacto) {
        return service.guardar(contacto);
    }

    @PutMapping("/{id}")
    public Contacto actualizar(@PathVariable Long id, @RequestBody Contacto contacto) {
        return service.actualizar(id, contacto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}