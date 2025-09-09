package com.igr.question.controller;

import java.util.List;

import com.igr.question.entity.QuestionWrapper;
import com.igr.question.entity.Response;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.igr.question.entity.Question;
import com.igr.question.service.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @Autowired
    Environment environment;

    @GetMapping("allQuestions")
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }


    @GetMapping("category/{category}")
    public List<Question> getQuestionsByCatagory(@PathVariable String category) {
        return questionService.getQuestionsByCatagory(category);

    }

    @PostMapping("add")
    public void AddQuestion(@RequestBody Question question) {
        questionService.AddQuestion(question);

    }

    @DeleteMapping("id")
    public void deleteQuestion(@PathVariable int id) {
        questionService.deleteQuestion(id);

    }

    //get mapping for the getting the Question for Quiz
    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String categoryName, @RequestParam Integer numQ) {
        return questionService.getQuestionForQuiz(categoryName, numQ);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) {
        System.out.println(environment.getProperty("local.server.port"));
        return questionService.getQuestionsFromId(questionIds);
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses) {
        return questionService.getScore(responses);
    }
}
