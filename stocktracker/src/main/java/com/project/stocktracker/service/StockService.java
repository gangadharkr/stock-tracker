package com.project.stocktracker.service;

import com.project.stocktracker.dto.StockDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StockService {
    List<StockDto> getAllStocks();
    StockDto addStock(StockDto stockDto);
    Page<StockDto> searchStocks(String name, int page, int size, String sortBy, String sortDir);
    StockDto getStockById(Long id);
}
