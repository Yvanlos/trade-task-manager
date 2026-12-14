// Der Controller kümmert sich nur um HTTP-Anfragen

package com.yvanlos.trade_task_manager.controller;

import com.yvanlos.trade_task_manager.model.TradeTask;
import com.yvanlos.trade_task_manager.service.TradeTaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TradeTaskController {
    private final TradeTaskService taskService;

    public TradeTaskController(TradeTaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<TradeTask> getAllTasks(){
        return taskService.getAllTasks();
    }

    @PostMapping
    public TradeTask createTask(@RequestBody TradeTask task){
        return taskService.createTask(task);
    }

    //code ergänzen!
}
