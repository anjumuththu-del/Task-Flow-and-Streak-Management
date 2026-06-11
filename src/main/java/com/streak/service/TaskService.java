package com.streak.service;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.streak.repository.TaskRepository;
import com.streak.entity.Task;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
private final TaskRepository repo;

public Task save(Task t){
return repo.save(t);
}

public List<Task> getAll(Long userId){
return repo.findByUserId(userId);
}
}