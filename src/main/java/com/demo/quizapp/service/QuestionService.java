package com.demo.quizapp.service;

import com.demo.quizapp.dao.QuestionDAO;
import com.demo.quizapp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;


    public List<Question> getAllQuestions() {
        return  questionDAO.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionDAO.findByCategory(category);
    }

    public String addQuestion(List<Question> question){
        questionDAO.saveAll(question);
        return "Success";
    }
}
