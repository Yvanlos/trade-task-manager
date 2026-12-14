package com.yvanlos.trade_task_manager.repository;

import com.yvanlos.trade_task_manager.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset,Long> {
     boolean existsByTickerSymbol(String tickerSymbol);
     //Optional statt null, falls ein Asset direkt über das Ticker-Symbol (z.B.: SAP.DE also SAP-Aktion) gesucht wird.
     Optional<Asset> findByTickerSymbolIgnoreCase(String tickerSymbol);
}
