package com.project.stocktracker.repository;

import com.project.stocktracker.model.Stock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock, Long> {
    Page<Stock> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
