package com.project.stocktracker.dto;

import com.project.stocktracker.model.UserStock;
import lombok.Data;

@Data
public class UserStockDto {
    private Long id;
    private String stockName;
    private String stockSymbol;
    private double stockPrice;
    private int quantity;

    public UserStockDto(UserStock userStock) {
        this.id = userStock.getId();
        this.stockName = userStock.getStock().getName();
        this.stockSymbol = userStock.getStock().getSymbol();
        this.stockPrice = userStock.getStock().getPrice();
        this.quantity = userStock.getQuantity();
    }
}
