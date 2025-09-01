package com.farmacia.farmacia.bff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.cloud.function.context.FunctionCatalog;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@RestController
@RequestMapping("/api/stock")
public class StockBffController {
    @Autowired
    private FunctionCatalog functionCatalog;

    @GetMapping("/total/{productoId}")
    public ResponseEntity<Integer> getStockTotal(@PathVariable Long productoId) {
        Function<Map<String, Object>, Integer> stockTotalFunction = functionCatalog.lookup("stockTotalFunction");
        Map<String, Object> input = new HashMap<>();
        input.put("productoId", productoId);
        Integer total = stockTotalFunction.apply(input);
        return ResponseEntity.ok(total);
    }

    @PostMapping("/movimiento")
    public ResponseEntity<String> registrarMovimiento(@RequestBody Map<String, Object> movimiento) {
        Function<Map<String, Object>, String> registrarMovimientoFunction = functionCatalog.lookup("registrarMovimientoFunction");
        String result = registrarMovimientoFunction.apply(movimiento);
        return ResponseEntity.ok(result);
    }
}
