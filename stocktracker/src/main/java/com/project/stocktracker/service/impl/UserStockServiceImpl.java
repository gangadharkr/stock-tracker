package com.project.stocktracker.service.impl;

import com.project.stocktracker.dto.UserStockDto;
import com.project.stocktracker.model.Stock;
import com.project.stocktracker.model.User;
import com.project.stocktracker.model.UserStock;
import com.project.stocktracker.repository.StockRepository;
import com.project.stocktracker.repository.UserRepository;
import com.project.stocktracker.repository.UserStockRepository;
import com.project.stocktracker.service.UserStockService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserStockServiceImpl implements UserStockService {

    private final UserStockRepository userStockRepository;
    private final StockRepository stockRepository;
    private final UserRepository userRepository;

    @Override
    public UserStockDto addStockToPortfolio(Long stockId, int quantity) {
        User user = getCurrentUser();
        Stock stock = stockRepository.findById(stockId)
                .orElseThrow(() -> new RuntimeException("Stock not found"));

        // check if stock already exists in portfolio
        UserStock existing = userStockRepository.findByUserAndStock(user, stock);
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
            UserStock saved = userStockRepository.save(existing);
            return mapToDto(saved);
        }

        UserStock newEntry = new UserStock();
        newEntry.setUser(user);
        newEntry.setStock(stock);
        newEntry.setQuantity(quantity);

        UserStock saved = userStockRepository.save(newEntry);
        return mapToDto(saved);
    }

    @Override
    public Page<UserStockDto> getUserPortfolio(int page, int size, String sortBy, String sortDir) {
        User user = getCurrentUser();
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<UserStock> portfolioPage = userStockRepository.findByUser(user, pageable);
        return portfolioPage.map(this::mapToDto);
    }

    @Override
    public void removeStockFromPortfolio(Long userStockId) {
        User user = getCurrentUser();
        UserStock userStock = userStockRepository.findById(userStockId)
                .orElseThrow(() -> new RuntimeException("UserStock not found"));

        if (!userStock.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not authorized to delete this entry");
        }
        userStockRepository.delete(userStock);
    }
    @Override
    public UserStockDto updateStockQuantity(Long userStockId, int quantity) {
        User user = getCurrentUser();
        UserStock userStock = userStockRepository.findById(userStockId)
                .orElseThrow(() -> new RuntimeException("UserStock not found"));

        if (!userStock.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You are not authorized to update this entry");
        }

        userStock.setQuantity(quantity);
        UserStock updated = userStockRepository.save(userStock);
        return mapToDto(updated);
    }

    @Override
    public double getPortfolioValue() {
        User user = getCurrentUser();
        // assuming Stock has a field `price`
        return userStockRepository.findByUser(user).stream()
                .mapToDouble(us -> us.getQuantity() * us.getStock().getPrice())
                .sum();
    }

    // ---- helpers ----

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    private UserStockDto mapToDto(UserStock userStock) {
        return new UserStockDto(userStock);
    }
}
