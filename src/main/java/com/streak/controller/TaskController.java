package com.streak.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.streak.service.TaskService;
import com.streak.entity.Task;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {
private final TaskService service;

@PostMapping
public Task create(@RequestBody Task t){
return service.save(t);
}

@GetMapping("/{userId}")
public List<Task> get(@PathVariable Long userId){
return service.getAll(userId);
}
}