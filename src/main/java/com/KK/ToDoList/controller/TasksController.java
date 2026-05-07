package com.KK.ToDoList.controller;

import com.KK.ToDoList.Entity.Tasks;
import com.KK.ToDoList.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TasksController {

    @GetMapping
    public String check(){
        return "Everything is good";
    }

    @Autowired
    private TaskService taskService;

    @GetMapping("/get-all-tasks")
    public ResponseEntity<List<Tasks>> getAllTask(){
        List<Tasks> all = taskService.findAllTasks();
        return new ResponseEntity<>(all, HttpStatus.FOUND);
    }

    @PostMapping("/create-task")
    public ResponseEntity<Boolean> createtask(@RequestBody Tasks task){
        taskService.createTask(task);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

}
