package com.example.contactos.service;

import com.example.contactos.model.Contacto;
import com.example.contactos.repository.ContactoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository repo;

    public List<Contacto> listar() {
        return repo.findAll();
    }

    public Contacto guardar(Contacto contacto) {
        return repo.save(contacto);
    }

    public Contacto actualizar(Long id, Contacto contacto) {
        Contacto existente = repo.findById(id).orElse(null);
        if (existente != null) {
            existente.setNombreCompleto(contacto.getNombreCompleto());
            existente.setTelefono(contacto.getTelefono());
            existente.setEmail(contacto.getEmail());
            existente.setTipo(contacto.getTipo());
            existente.setFavorito(contacto.isFavorito());
            return repo.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
