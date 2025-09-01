package com.farmacia.farmacia.function;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.function.Function;
import java.util.Map;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class StockTotalFunction implements Function<Map<String, Object>, Map<String, Object>> {
    private static final Logger logger = LoggerFactory.getLogger(StockTotalFunction.class);
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Map<String, Object> apply(Map<String, Object> input) {
        logger.info("[StockTotalFunction] Entrada recibida: {}", input);
        Long productoId = Long.valueOf(input.get("productoId").toString());
        Number result = (Number) entityManager.createQuery(
            "SELECT SUM(s.cantidad) FROM Stock s WHERE s.productoId = :productoId")
            .setParameter("productoId", productoId)
            .getSingleResult();
        int total = (result != null) ? result.intValue() : 0;
        String mensaje = "El producto con ID " + productoId + " tiene en stock: " + total;
        logger.info("[StockTotalFunction] {}", mensaje);
        Map<String, Object> response = new HashMap<>();
        response.put("mensaje", mensaje);
        response.put("productoId", productoId);
        response.put("stock", total);
        return response;
    }
}
