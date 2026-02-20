package com.jeel.quizapp.Dao;

import com.jeel.quizapp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

    // added new method to filter question by categories. no need to write SQL. just make sure afterfindBY-(write column name). --> JPA automatically create query for us
    List<Question> findBycategory(String cat);


    @Query(value = "SELECT * from question q where q.category=:category order by Rand() LIMIT :numQ", nativeQuery = true)
    List<Question> findRandomQuestionByCategory(String category, int numQ);
}
