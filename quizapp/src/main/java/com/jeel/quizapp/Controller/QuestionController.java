package com.jeel.quizapp.Controller;


import com.jeel.quizapp.model.Question;
import com.jeel.quizapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestion(){
        return questionService.getAllQuestions();
    }


    // New service to fetch question by category
    @GetMapping("category/{category_var}")
    public ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category_var){
        return questionService.getQuestionByCategory(category_var);

    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);

    }
}

//questionService is the object of QuestionService class and getAllQuestions() is the method of that class
// we are returning the list of Question object.