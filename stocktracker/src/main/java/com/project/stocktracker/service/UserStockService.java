package com.project.stocktracker.service;

import com.project.stocktracker.dto.UserStockDto;
import org.springframework.data.domain.Page;

public interface UserStockService {

    UserStockDto addStockToPortfolio(Long stockId, int quantity);

    Page<UserStockDto> getUserPortfolio(int page, int size, String sortBy, String sortDir);

    void removeStockFromPortfolio(Long userStockId);

    UserStockDto updateStockQuantity(Long userStockId, int quantity);

    double getPortfolioValue();
}
