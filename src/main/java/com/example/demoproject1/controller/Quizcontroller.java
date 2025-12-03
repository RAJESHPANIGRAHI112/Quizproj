package com.example.demoproject1.controller;

import com.example.demoproject1.Service.Quizservice;
import com.example.demoproject1.model.Question;
import com.example.demoproject1.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class Quizcontroller {
    @Autowired
Quizservice quiz;
    @PostMapping("/create")
    public ResponseEntity<String> createquestion(@RequestParam String category,@RequestParam int numq,@RequestParam String title){
        return quiz.createQuiz(category,numq,title);
    }@GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuestions(@PathVariable Integer id){
        return quiz.getQuestions(id);
    }@PostMapping("submit/{id}")
    public ResponseEntity<Integer> submit(@PathVariable int id,@RequestBody List<Response>responses){
        return quiz.submit(id,responses);

    }
}
