package com.project.stocktracker.controller;

import com.project.stocktracker.dto.ApiResponse;
import com.project.stocktracker.dto.StockDto;
import com.project.stocktracker.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public List<StockDto> getAllStocks() {
        return stockService.getAllStocks();
    }

    // ✅ Only admins can add stocks
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ApiResponse addStock(@RequestBody StockDto stockDto) {
        stockService.addStock(stockDto);
        return new ApiResponse("Stock added successfully", true);
    }

    @GetMapping("/test")
    public String test() {
        return "This is a protected endpoint!";
    }

    @GetMapping("/api/stock")
    public String getStockInfo() {
        return "✅ You are authenticated with JWT!";
    }

    @GetMapping("/search")
    public Page<StockDto> searchStocks(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return stockService.searchStocks(name, page, size, sortBy, sortDir);
    }

    @GetMapping("/{id}")
    public StockDto getStockById(@PathVariable Long id) {
        return stockService.getStockById(id);
    }
}
