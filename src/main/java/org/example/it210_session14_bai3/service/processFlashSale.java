package org.example.it210_session14_bai3.service;

public interface FlashSaleService {
    void processFlashSale(Long productId, Long userId, int quantity);
}