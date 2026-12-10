package com.yvanlos.trade_task_manager.repository;

import com.yvanlos.trade_task_manager.model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset,Long> {
     boolean existsByTickerSymbol(String ticketSymbol);
}
