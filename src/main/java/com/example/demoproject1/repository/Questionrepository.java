package com.example.demoproject1.repository;

import com.example.demoproject1.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface Questionrepository extends JpaRepository<Question, Integer> {

    List<Question> findByCategoryIgnoreCase(String category);

    @Query(value = "SELECT * FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT :numq",
            nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int numq);
}

