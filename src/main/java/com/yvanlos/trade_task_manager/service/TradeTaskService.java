package com.yvanlos.trade_task_manager.service;

import com.yvanlos.trade_task_manager.model.TradeTask;
import com.yvanlos.trade_task_manager.model.TradingAccount;
import com.yvanlos.trade_task_manager.repository.AssetRepository;
import com.yvanlos.trade_task_manager.repository.TradeTaskRepository;
import com.yvanlos.trade_task_manager.repository.TradingAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TradeTaskService {

    private final TradeTaskRepository taskRepository;
    private final AssetRepository assetRepository;
    private final TradingAccountRepository accountRepository;

    public TradeTaskService(TradeTaskRepository taskRepository,
                            AssetRepository assetRepository,
                            TradingAccountRepository accountRepository){
        this.accountRepository = accountRepository;
        this.assetRepository = assetRepository;
        this.taskRepository = taskRepository;
    }

    public List<TradeTask> getAllTasks(){
        return taskRepository.findAll();
    }

    @Transactional
    public TradeTask createTask(TradeTask task){
       // Code ergänzen!
        return taskRepository.save(task);
    }

    //....
}
