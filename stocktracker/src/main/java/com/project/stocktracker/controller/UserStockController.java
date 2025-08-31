package com.project.stocktracker.controller;

import com.project.stocktracker.dto.UserStockDto;
import com.project.stocktracker.service.UserStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
@RequiredArgsConstructor
public class UserStockController {

    private final UserStockService userStockService;

    // Add stock to portfolio
    @PostMapping("/{stockId}")
    public UserStockDto addStockToPortfolio(@PathVariable Long stockId,
                                            @RequestParam(defaultValue = "1") int quantity) {
        return userStockService.addStockToPortfolio(stockId, quantity);
    }

    // View portfolio (paginated)
    @GetMapping
    public Page<UserStockDto> getUserPortfolio(@RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "10") int size,
                                               @RequestParam(defaultValue = "id") String sortBy,
                                               @RequestParam(defaultValue = "asc") String sortDir) {
        return userStockService.getUserPortfolio(page, size, sortBy, sortDir);
    }

    // Remove stock from portfolio
    @DeleteMapping("/{userStockId}")
    public void removeStockFromPortfolio(@PathVariable Long userStockId) {
        userStockService.removeStockFromPortfolio(userStockId);
    }
    // Update stock quantity
    @PutMapping("/{userStockId}")
    public UserStockDto updateStockQuantity(@PathVariable Long userStockId,
                                            @RequestParam int quantity) {
        return userStockService.updateStockQuantity(userStockId, quantity);
    }

    // Get total portfolio value
    @GetMapping("/value")
    public double getPortfolioValue() {
        return userStockService.getPortfolioValue();
    }

}
