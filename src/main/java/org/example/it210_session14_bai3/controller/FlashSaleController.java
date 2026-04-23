package org.example.it210_session14_bai3.controller;

import org.example.it210_session14_bai3.service.FlashSaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/flashsale")
public class FlashSaleController {

    @Autowired
    private FlashSaleService flashSaleService;

    @PostMapping("/buy")
    public ResponseEntity<String> buyItem(
            @RequestParam Long productId,
            @RequestParam Long userId,
            @RequestParam int quantity) {
        try {
            flashSaleService.processFlashSale(productId, userId, quantity);
            return ResponseEntity.ok("Mua thành công!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}