package com.example.demoproject1.controller;

import com.example.demoproject1.Service.QuestionService;
import com.example.demoproject1.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    QuestionService questionservice;
    @GetMapping("/")
    public ResponseEntity<List<Question>> getAllQuestion(){
        return questionservice.getAllQuestions();

    }@GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getbycategory(@PathVariable String category){
        return questionservice.getbycategory(category);
    }@PostMapping("/add")
    public ResponseEntity<Question> addquestions(@RequestBody Question question){
        return questionservice.addquestions(question);
    }@PutMapping("/update")
    public ResponseEntity<Question> updatequestion(Question question){
        return  questionservice.updatequestion(question);
    }
}
