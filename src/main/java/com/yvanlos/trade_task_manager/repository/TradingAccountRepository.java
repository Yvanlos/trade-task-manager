package com.yvanlos.trade_task_manager.repository;

import com.yvanlos.trade_task_manager.model.TradingAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradingAccountRepository extends JpaRepository<TradingAccount, Long> {
    //prüft vor dem Anlegen eines Accounts, ob die Kontonummer schon existiert (Für Negative Test: 400/40ß)
    boolean existsByAccountNumber(String accountNumber);
}
