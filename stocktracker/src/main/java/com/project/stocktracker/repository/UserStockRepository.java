package com.project.stocktracker.repository;

import com.project.stocktracker.model.Stock;
import com.project.stocktracker.model.User;
import com.project.stocktracker.model.UserStock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserStockRepository extends JpaRepository<UserStock, Long> {
    UserStock findByUserAndStock(User user, Stock stock);
    Page<UserStock> findByUser(User user, Pageable pageable);
    List<UserStock> findByUser(User user);
}
