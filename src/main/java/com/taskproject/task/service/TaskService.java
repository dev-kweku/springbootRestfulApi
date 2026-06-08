package com.taskproject.task.service;


import com.taskproject.task.entity.Task;
import com.taskproject.task.repository.TaskRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository){
        this.repository=repository;
    }

    public Task create(Task task){
        return repository.save(task);
    }

    public List<Task> getAll(){
        return repository.findAll();
    }

    public Task getById(Long id){
        return repository.findById(id).orElseThrow();
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
