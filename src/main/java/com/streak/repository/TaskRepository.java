package com.streak.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.streak.entity.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
List<Task> findByUserId(Long userId);
}