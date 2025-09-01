package com.farmacia.farmacia.controller;

import com.farmacia.farmacia.model.Stock;
import com.farmacia.farmacia.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/stock")
public class StockController {
    @Autowired
    private StockService stockService;


    /**
     * Obtiene todos los registros de stock.
     * GET /api/stock
     */
    @GetMapping
    public List<Stock> getAll() {
    List<Stock> stocks = stockService.findAll();
    System.out.println("[StockController] GET /api/stock - Registros encontrados: " + stocks.size());
    return stocks;
    }


    /**
     * Obtiene un registro de stock por su ID.
     * GET /api/stock/{id}
     */
    @GetMapping("/{id}")
    public Optional<Stock> getById(@PathVariable Long id) {
    Optional<Stock> stock = stockService.findById(id);
    System.out.println("[StockController] GET /api/stock/" + id + " - Encontrado: " + stock.isPresent());
    return stock;
    }


    /**
     * Crea un nuevo registro de stock.
     * POST /api/stock
     */
    @PostMapping
    public Stock create(@RequestBody Stock stock) {
    Stock saved = stockService.save(stock);
    System.out.println("[StockController] POST /api/stock - Creado: " + saved.getId());
    return saved;
    }


    /**
     * Actualiza un registro de stock existente por su ID.
     * PUT /api/stock/{id}
     */
    @PutMapping("/{id}")
    public Stock update(@PathVariable Long id, @RequestBody Stock stock) {
    stock.setId(id);
    Stock updated = stockService.save(stock);
    System.out.println("[StockController] PUT /api/stock/" + id + " - Actualizado");
    return updated;
    }


    /**
     * Elimina un registro de stock por su ID.
     * DELETE /api/stock/{id}
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
    stockService.deleteById(id);
    System.out.println("[StockController] DELETE /api/stock/" + id + " - Eliminado");
    }
}
