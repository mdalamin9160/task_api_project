package com.deloitte.taskapi.service;

import com.deloitte.taskapi.exception.TaskNotFoundException;
import com.deloitte.taskapi.model.Task;
import com.deloitte.taskapi.repository.TaskRepository;

import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    private static final Logger logger =
            LoggerFactory.getLogger(TaskService.class);

    public TaskService(TaskRepository repository){
        this.repository = repository;
    }

    public List<Task> getTasks(){

        logger.info("Fetching all tasks");

        return repository.findAll();
    }

    public Task getTask(Long id){

        logger.info("Fetching task with id {}", id);

        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id " + id));
    }

    public Task createTask(Task task){

        logger.info("Creating task: {}", task.getTitle());

        return repository.save(task);
    }

    public void deleteTask(Long id){

        logger.info("Deleting task with id {}", id);

        repository.delete(id);
    }
}