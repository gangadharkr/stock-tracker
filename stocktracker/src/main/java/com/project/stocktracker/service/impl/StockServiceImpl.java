package com.project.stocktracker.service.impl;

import com.project.stocktracker.dto.StockDto;
import com.project.stocktracker.model.Stock;
import com.project.stocktracker.repository.StockRepository;
import com.project.stocktracker.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;

    @Override
    public List<StockDto> getAllStocks() {
        return stockRepository.findAll().stream()
                .map(stock -> new StockDto(stock.getId(), stock.getSymbol(), stock.getName(), stock.getPrice()))
                .collect(Collectors.toList());
    }

    @Override
    public StockDto addStock(StockDto stockDto) {
        Stock stock = Stock.builder()
                .symbol(stockDto.getSymbol())
                .name(stockDto.getName())
                .price(stockDto.getPrice())
                .build();
        Stock saved = stockRepository.save(stock);
        return new StockDto(saved.getId(), saved.getSymbol(), saved.getName(), saved.getPrice());
    }
    @Override
    public Page<StockDto> searchStocks(String name, int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Stock> stocks = stockRepository.findByNameContainingIgnoreCase(name, pageable);

        return stocks.map(stock -> new StockDto(stock.getId(), stock.getName(), stock.getSymbol(), stock.getPrice()));
    }

    @Override
    public StockDto getStockById(Long id) {
        Stock stock = stockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        return new StockDto(stock.getId(), stock.getName(), stock.getSymbol(), stock.getPrice());
    }

}
