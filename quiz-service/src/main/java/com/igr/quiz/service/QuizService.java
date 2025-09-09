package com.igr.quiz.service;


import com.igr.quiz.entity.QuestionWrapper;

import com.igr.quiz.entity.Quiz;
import com.igr.quiz.entity.Response;
import com.igr.quiz.feign.QuizInterface;
import com.igr.quiz.repo.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class QuizService {
    @Autowired
    private QuizRepo quizRepo;
    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {

        List<Integer> questions = quizInterface.getQuestionForQuiz(category, numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepo.save(quiz);


        return new ResponseEntity<>("success", HttpStatus.OK);

    }


    public ResponseEntity<List<QuestionWrapper>> getQuestions(Integer id) {

        Quiz quiz = quizRepo.findById(id).get();
        List<Integer> questionIds = quiz.getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionIds);
        return questions;
    }


    public ResponseEntity<Integer> calculateResult(int id, List<Response> responses) {
     ResponseEntity<Integer> score =quizInterface.getScore(responses);
        return score;
    }

}
