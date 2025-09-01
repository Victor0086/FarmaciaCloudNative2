package com.farmacia.farmacia.repository;

import com.farmacia.farmacia.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {
    // Métodos personalizados si los necesitas
}
