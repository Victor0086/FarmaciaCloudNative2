package com.farmacia.farmacia.bff;

import com.farmacia.farmacia.model.Bodega;
import com.farmacia.farmacia.service.BodegaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bodegas")
public class BodegaController {
    @Autowired
    private BodegaService bodegaService;

    @GetMapping
    public List<Bodega> getAll() {
        return bodegaService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Bodega> getById(@PathVariable Long id) {
        return bodegaService.findById(id);
    }

    @PostMapping
    public Bodega create(@RequestBody Bodega bodega) {
        return bodegaService.save(bodega);
    }

    @PutMapping("/{id}")
    public Bodega update(@PathVariable Long id, @RequestBody Bodega bodega) {
        bodega.setId(id);
        return bodegaService.save(bodega);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bodegaService.deleteById(id);
    }
}
