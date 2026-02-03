package com.interview.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.interview.model.Question;
import com.interview.model.Result;
import com.interview.model.User;
import com.interview.model.UserResult;
import com.interview.repository.QuestionRepository;
import com.interview.repository.UserRepository;
import com.interview.repository.UserResultRepository;
import com.interview.service.InterviewService;

import java.util.List;
import java.util.Random;

@Controller
public class InterviewController {

    @Autowired
    QuestionRepository questionRepo;

    @Autowired
    UserRepository userRepo;

    @Autowired
    UserResultRepository resultRepo;

    @Autowired
    InterviewService service;

    @GetMapping("/")
    public String redirectToDashboard() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth, Model model) {
        User user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get statistics
        long totalAttempts = resultRepo.countByUser(user);
        Double avgScore = resultRepo.findAverageScoreByUser(user);
        Integer maxScore = resultRepo.findMaxScoreByUser(user);

        // Get recent results
        List<UserResult> recentResults = resultRepo.findByUserOrderByAttemptedAtDesc(user);

        // Get category-wise averages for trend
        List<Object[]> categoryAverages = resultRepo.findAverageScoreByUserPerCategory(user);

        // Gamification: Calculate XP and Level
        long totalXp = recentResults.stream().mapToLong(UserResult::getScore).sum() * 10;
        long userLevel = (totalXp / 500) + 1;
        long xpToNextLevel = 500 - (totalXp % 500);
        double levelProgress = ((totalXp % 500) / 500.0) * 100;

        model.addAttribute("username", user.getUsername());
        model.addAttribute("totalAttempts", totalAttempts);
        model.addAttribute("averageScore", avgScore != null ? Math.round(avgScore) : 0);
        model.addAttribute("bestScore", maxScore != null ? maxScore : 0);
        model.addAttribute("recentResults", recentResults);
        model.addAttribute("categoryAverages", categoryAverages);
        model.addAttribute("totalXp", totalXp);
        model.addAttribute("userLevel", userLevel);
        model.addAttribute("xpToNextLevel", xpToNextLevel);
        model.addAttribute("levelProgress", levelProgress);

        return "dashboard";
    }

    @GetMapping("/leaderboard")
    public String leaderboard(@RequestParam(defaultValue = "All") String category, Model model, Authentication auth) {
        if (auth != null && auth.isAuthenticated()) {
            model.addAttribute("username", auth.getName());
        }

        List<UserResult> topScores;
        List<Object[]> topAverageScores;

        if ("All".equals(category)) {
            topScores = resultRepo.findTop10ByOrderByScoreDesc();
            topAverageScores = resultRepo.findTopAverageScores();
        } else {
            topScores = resultRepo.findTop10ByQuestionCategoryOrderByScoreDesc(category);
            topAverageScores = resultRepo.findTopAverageScoresByCategory(category);
        }

        model.addAttribute("topScores", topScores);
        model.addAttribute("topAverageScores", topAverageScores);
        model.addAttribute("categories", questionRepo.findAllCategories());
        model.addAttribute("selectedCategory", category);

        return "leaderboard";
    }

    @GetMapping("/interview")
    public String interview(@RequestParam(required = false) String category, Authentication auth, Model model) {
        User user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Question> questions;
        if (category != null && !category.isEmpty() && !category.equals("All")) {
            questions = questionRepo.findByCategory(category);
        } else {
            questions = questionRepo.findAll();
        }

        if (questions.isEmpty()) {
            model.addAttribute("error", "No questions available for this category");
            model.addAttribute("categories", questionRepo.findAllCategories());
            return "interview";
        }

        Question q = questions.get(new Random().nextInt(questions.size()));

        model.addAttribute("username", user.getUsername());
        model.addAttribute("question", q);
        model.addAttribute("selectedCategory", category != null ? category : "All");
        model.addAttribute("categories", questionRepo.findAllCategories());
        return "interview";
    }

    @PostMapping("/submit")
    public String submit(@RequestParam Long questionId,
            @RequestParam String answer,
            Authentication auth,
            Model model) {
        User user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Question q = questionRepo.findById(questionId.intValue())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        Result r = service.evaluateAnswer(q, answer);

        // Save result to database
        UserResult userResult = new UserResult(user, q, answer, r.getScore(), r.getFeedback());
        resultRepo.save(userResult);

        model.addAttribute("username", user.getUsername());
        model.addAttribute("question", q);
        model.addAttribute("answer", answer);
        model.addAttribute("score", r.getScore());
        model.addAttribute("feedback", r.getFeedback());
        model.addAttribute("categories", questionRepo.findAllCategories());
        model.addAttribute("selectedCategory", q.getCategory());

        return "interview";
    }
}