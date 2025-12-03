package com.example.demoproject1.Service;

import com.example.demoproject1.model.Question;
import com.example.demoproject1.repository.Questionrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
     Questionrepository questionrepository;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionrepository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        } return new ResponseEntity<>(questionrepository.findAll(), HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<List<Question>> getbycategory(String category) {
        try {
            return new ResponseEntity<>(questionrepository.findByCategoryIgnoreCase(category), HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();

        }     return new ResponseEntity<>(questionrepository.findByCategoryIgnoreCase(category), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Question> addquestions(Question question) {
        try{
        return new ResponseEntity<>(questionrepository.save(question),HttpStatus.CREATED);} catch (Exception e) {
            e.printStackTrace();
        } return new ResponseEntity<>(questionrepository.save(question),HttpStatus.NOT_FOUND);}

    public ResponseEntity<Question> updatequestion(Question question) {
        return new ResponseEntity<>(questionrepository.save(question),HttpStatus.OK);
    }
}

