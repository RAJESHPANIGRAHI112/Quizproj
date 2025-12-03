package com.example.demoproject1.repository;

import com.example.demoproject1.model.Question;
import com.example.demoproject1.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Quizrepo extends JpaRepository<Quiz,Integer> {
}
