package com.taskproject.task.controller;


import com.taskproject.task.entity.Task;
import com.taskproject.task.service.TaskService;
import org.springframework.http.converter.json.GsonBuilderUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service){
        this.service=service;
    }
    @PostMapping

    public Task create(@RequestBody Task task){
        return service.create(task);
    }

    @GetMapping("/hello")
    public void getTestMsg(){
        System.out.println("api is live");
    }

    @GetMapping
    public List<Task> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Task getById(@PathVariable Long id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }


}
