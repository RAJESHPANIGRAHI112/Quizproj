package com.example.demoproject1.Service;

import com.example.demoproject1.controller.QuestionWrapper;
import com.example.demoproject1.model.Question;
import com.example.demoproject1.model.Quiz;
import com.example.demoproject1.model.Response;
import com.example.demoproject1.repository.Questionrepository;
import com.example.demoproject1.repository.Quizrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class Quizservice {
    @Autowired
    Questionrepository questionrepository;
    @Autowired
    Quizrepo quizrepo;
    public ResponseEntity<String > createQuiz(String category,int numq,String title){
        List<Question> questions=questionrepository.findRandomQuestionsByCategory(category,numq);
        Quiz q=new Quiz();
        q.setTitle(title);
       q.setQuestions(questions);
       quizrepo.save(q);
       return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestions(Integer id) {
        Optional<Quiz>quiz=quizrepo.findById(id);
        List<Question>questions=quiz.get().getQuestions();
        List<QuestionWrapper> list=new ArrayList<>();
        for(Question q:questions){
            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestiontitle(),q.getOption1(),q.getOption2(), q.getOption3(),q.getOption4());
            list.add(qw);
        }return new ResponseEntity<>(list,HttpStatus.OK);
    }

    public ResponseEntity<Integer> submit(Integer id, List<Response> responses) {

        Quiz quiz = quizrepo.findById(id).orElseThrow();
        List<Question> questions = quiz.getQuestions();

        int count = 0;

        for (Response r : responses) {
            for (Question q : questions) {


                if (r.getId() == q.getId()) {


                    if (r.getResponse().trim().equalsIgnoreCase(q.getRightanswer().trim())) {
                        count++;
                    }
                }
            }
        }
        return new ResponseEntity<>(count, HttpStatus.OK);


}}
