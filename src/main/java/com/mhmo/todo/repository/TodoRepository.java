package com.mhmo.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mhmo.todo.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long>{
    
}
