package com.igr.question.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.igr.question.entity.Question;

public interface QuestionRepo extends CrudRepository<Question, Integer> {
//we are create explite method to finding by catagory in our repo/dao
	List<Question> findByCategory(String category);

//	Question deleteByCategory(String category);
	@Query(value = "SELECT q.id FROM questions q WHERE q.category = :category ORDER BY random() LIMIT :numQ", nativeQuery = true)
	List<Integer> findRandomQuestionsByCategory(@Param("category") String category, @Param("numQ") int numQ);

}
