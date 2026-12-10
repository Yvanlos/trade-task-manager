package com.yvanlos.trade_task_manager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "assets")
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ticker_symbol", nullable = false, unique = true)
    private String tickerSymbol; // z.B. NVDA, BTC, DAX

    @Column(name = "asset_type", nullable = false)
    private String assetType; // z.B. STOCK, CRYPTO, ETF, FOREX

    public Asset() {}

    public Asset(String tickerSymbol, String assetType) {
        this.tickerSymbol = tickerSymbol;
        this.assetType = assetType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public String getAssetType() {
        return assetType;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }
}
