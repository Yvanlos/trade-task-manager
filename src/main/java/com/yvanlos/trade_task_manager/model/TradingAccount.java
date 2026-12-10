package com.yvanlos.trade_task_manager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trading_accounts")
public class TradingAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // z.B. Swing Trading Konto

    @Column(name = "broker_name", nullable = false)
    private String brokerName; // z.B. Interactive Brokers

    @Column(nullable = false)
    private String currency; // z.B. EUR, USD

    public TradingAccount() {}

    public TradingAccount(String name, String brokerName, String currency) {
        this.name = name;
        this.brokerName = brokerName;
        this.currency = currency;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrokerName() {
        return brokerName;
    }

    public void setBrokerName(String brokerName) {
        this.brokerName = brokerName;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
