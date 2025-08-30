package com.ajith.e_commerce.model;

import jakarta.persistence.Entity;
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
public class Payments {
    private UUID id;
    private Double amount;
    private LocalDateTime paymentDate;
    private String transactionId;
}
