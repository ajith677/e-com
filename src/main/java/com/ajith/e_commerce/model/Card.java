package com.ajith.e_commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
public class Card {
    private UUID id;
    private String cardNumber;
    private String cardHolderName;
    private LocalDateTime expiryDate;
    private LocalDateTime createdDate;
    @ManyToMany
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;
}
