package com.canteen.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name= "transaction_history")
public class TransactionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
}
