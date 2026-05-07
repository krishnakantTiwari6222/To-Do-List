package com.KK.ToDoList.service;

import com.KK.ToDoList.Entity.Tasks;
import com.KK.ToDoList.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Component
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Tasks> findAllTasks(){
        return taskRepository.findAll();
    }

    public void createTask(Tasks task){
        taskRepository.save(task);
    }
}
