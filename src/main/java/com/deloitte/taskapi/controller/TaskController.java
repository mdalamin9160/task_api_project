package com.deloitte.taskapi.controller;

import com.deloitte.taskapi.dto.ApiResponse;
import com.deloitte.taskapi.dto.TaskRequest;
import com.deloitte.taskapi.model.Task;
import com.deloitte.taskapi.service.TaskService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service){
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<Task>> getAllTasks(){

        List<Task> tasks = service.getTasks();

        return new ApiResponse<>(true,"Tasks fetched successfully",tasks);
    }

    @PostMapping
    public ApiResponse<Task> createTask(@Valid @RequestBody TaskRequest request){

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        Task created = service.createTask(task);

        return new ApiResponse<>(true,"Task created successfully",created);
    }

    @GetMapping("/{id}")
    public ApiResponse<Task> getTask(@PathVariable Long id){

        Task task = service.getTask(id);

        return new ApiResponse<>(true,"Task fetched successfully",task);
    }

    @PutMapping("/{id}")
    public ApiResponse<Task> updateTask(@PathVariable Long id,
                                        @Valid @RequestBody TaskRequest request){

        Task task = service.getTask(id);

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        Task updated = service.createTask(task);

        return new ApiResponse<>(true,"Task updated successfully",updated);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteTask(@PathVariable Long id){

        service.deleteTask(id);

        return new ApiResponse<>(true,"Task deleted successfully",null);
    }
}