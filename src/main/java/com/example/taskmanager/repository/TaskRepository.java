package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;



@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // Custom queries can be added later
    @Query("SELECT t FROM Task t")
    Page<Task> findAllTasks(Pageable pageable);
}
