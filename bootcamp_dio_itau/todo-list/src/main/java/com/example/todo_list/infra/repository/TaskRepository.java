package com.example.todo_list.infra.repository;

import com.example.todo_list.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
