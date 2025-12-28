package com.quiz.onlinequiz.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.quiz.onlinequiz.entity.Question;
import com.quiz.onlinequiz.entity.Result;
import com.quiz.onlinequiz.repository.ResultRepository;
import com.quiz.onlinequiz.service.QuizService;

@Controller
public class QuizController {

    @Autowired
    private QuizService quizService;

    @Autowired
    private ResultRepository resultRepository;

    @GetMapping("/quiz")
    public String showQuiz(Model model) {
        List<Question> questions = quizService.getAllQuestions();
        model.addAttribute("questions", questions);
        return "quiz";
    }

    @PostMapping("/submit")
    public String submitQuiz(@RequestParam String username,
                             @RequestParam Map<String, String> answers,
                             Model model) {

        int score = 0;
        List<Question> questions = quizService.getAllQuestions();

        for (Question q : questions) {
            String userAnswer = answers.get("q" + q.getId());
            if (q.getCorrectAnswer().equals(userAnswer)) {
                score++;
            }
        }

        Result result = new Result();
        result.setUsername(username);
        result.setScore(score);
        resultRepository.save(result);

        model.addAttribute("score", score);
        return "result";
    }
}
