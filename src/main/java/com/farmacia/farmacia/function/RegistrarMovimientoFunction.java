package com.farmacia.farmacia.function;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.function.Function;
import java.util.Map;
import java.time.LocalDate;


public class RegistrarMovimientoFunction implements Function<Map<String, Object>, String> {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    @Override
    public String apply(Map<String, Object> input) {
        Long productoId = Long.valueOf(input.get("productoId").toString());
        Long bodegaId = Long.valueOf(input.get("bodegaId").toString());
        String tipo = input.get("tipo").toString();
        Integer cantidad = Integer.valueOf(input.get("cantidad").toString());
        LocalDate fecha = LocalDate.now();

        // Insertar movimiento
        entityManager.createNativeQuery("INSERT INTO MOVIMIENTOS (PRODUCTO_ID, BODEGA_ID, TIPO, CANTIDAD, FECHA_CRE) VALUES (?, ?, ?, ?, ?)")
            .setParameter(1, productoId)
            .setParameter(2, bodegaId)
            .setParameter(3, tipo)
            .setParameter(4, cantidad)
            .setParameter(5, fecha)
            .executeUpdate();

        // Actualizar stock
        entityManager.createNativeQuery("UPDATE STOCK SET CANTIDAD = CANTIDAD + ? WHERE PRODUCTO_ID = ? AND BODEGA_ID = ?")
            .setParameter(1, tipo.equals("PURCHASE") ? cantidad : -cantidad)
            .setParameter(2, productoId)
            .setParameter(3, bodegaId)
            .executeUpdate();

        return "Movimiento registrado y stock actualizado";
    }
}
