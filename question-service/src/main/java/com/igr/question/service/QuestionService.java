package com.igr.question.service;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.igr.question.entity.QuestionWrapper;
import com.igr.question.entity.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.igr.question.entity.Question;
import com.igr.question.repo.QuestionRepo;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepo questionRepo;

    public List<Question> getAllQuestions() {
        List<Question> questions = new LinkedList<Question>();
        questionRepo.findAll().forEach(questions::add);
        return questions;

//		return questionRepo.findAll();
    }

    public void AddQuestion(Question question) {
        questionRepo.save(question);
    }

    public List<Question> getQuestionsByCatagory(String category) {
        // in this we dont method is finding by catagory
        // we have method that find by id
        // so we will create metho++d in the our repo class
//		return questionRepo.findByCatagory(category);
        List<Question> questions = questionRepo.findByCategory(category);
        return questions;
    }

    public void deleteQuestion(int id) {
        questionRepo.deleteById(id);

    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName, Integer numQ) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(categoryName, numQ);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();

//		for (Integer id: questionIds){
//			questions.add(questionRepo.findById(id).get());
//		}
//		using lambda
        questionIds.forEach(id ->
                questionRepo.findById(id).ifPresent(questions::add)
        );
//		using stream
//		questions.addAll(
//				questionIds.stream()
//						.flatMap(id -> questionRepo.findById(id).map(Stream::of).orElseGet(Stream::empty))
//						.collect(Collectors.toList())
//		);


//		for (Question question: questions){
//			QuestionWrapper wrapper=new QuestionWrapper();
//			wrapper.setId(question.getId());
//			wrapper.setQuestionTittle(question.getQuestionTittle());
//			wrapper.setOption1(question.getOption1());
//			wrapper.setOption2(question.getOption2());
//			wrapper.setOption3(question.getOption3());
//			wrapper.setOption4(question.getOption4());
//			wrappers.add(wrapper);
//		}
//		java 8
        wrappers.addAll(
                questions.stream()
                        .map(question -> {
                            QuestionWrapper wrapper = new QuestionWrapper();
                            wrapper.setId(question.getId());
                            wrapper.setQuestionTittle(question.getQuestionTittle());
                            wrapper.setOption1(question.getOption1());
                            wrapper.setOption2(question.getOption2());
                            wrapper.setOption3(question.getOption3());
                            wrapper.setOption4(question.getOption4());
                            return wrapper;
                        })
                        .collect(Collectors.toList())
        );
        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
    int right=0;
        for (Response response : responses) {
          Question question=questionRepo.findById(response.getId()).get();
          if (response.getResponse().equals(question.getOptionAnswer())) right ++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
