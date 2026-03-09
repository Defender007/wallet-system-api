package com.taofeek.walletapi.controller;

import com.taofeek.walletapi.dto.AmountRequest;
import com.taofeek.walletapi.model.Wallet;
import com.taofeek.walletapi.service.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping
    public Wallet createWallet(@RequestParam String userId) {
        return walletService.createWallet(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getWallet(@PathVariable UUID id) {

        Optional<Wallet> wallet = walletService.getWallet(id);

        if (wallet.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(wallet.get());
    }

    @PostMapping("/{id}/fund")
    public ResponseEntity<?> fundWallet(
            @PathVariable UUID id,
            @Valid @RequestBody AmountRequest request) {

        Optional<Wallet> wallet = walletService.getWallet(id);

        if (wallet.isEmpty()) {
            return ResponseEntity.status(404).body("Wallet not found");
        }

        Wallet updated = walletService.fundWallet(wallet.get(), request.getAmount());

        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/debit")
    public ResponseEntity<?> debitWallet(
            @PathVariable UUID id,
            @Valid @RequestBody AmountRequest request) {

        Optional<Wallet> wallet = walletService.getWallet(id);

        if (wallet.isEmpty()) {
            return ResponseEntity.status(404).body("Wallet not found");
        }

        if (wallet.get().getBalance().compareTo(request.getAmount()) < 0) {
            return ResponseEntity.badRequest().body("Insufficient balance");
        }

        Wallet updated = walletService.debitWallet(wallet.get(), request.getAmount());

        return ResponseEntity.ok(updated);
    }
}