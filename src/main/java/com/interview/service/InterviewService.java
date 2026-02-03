package com.interview.service;

import org.springframework.stereotype.Service;
import com.interview.model.Question;
import com.interview.model.Result;

@Service
public class InterviewService {

    public Result evaluateAnswer(Question q, String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return new Result(0, "Please provide an answer.");
        }

        String[] keywords = q.getKeywords().split(",");
        int matched = 0;
        String content = answer.toLowerCase();

        for (String k : keywords) {
            if (content.contains(k.trim().toLowerCase())) {
                matched++;
            }
        }

        // Base score from keywords
        double keywordScore = (matched * 100.0) / keywords.length;

        // Quality multipliers (simulating AI understanding)
        double lengthFactor = Math.min(answer.length() / 100.0, 1.2); // Bonus for detailed answers
        if (answer.length() < 20)
            lengthFactor = 0.5; // Penalty for too short answers

        int finalScore = (int) Math.min(100, keywordScore * lengthFactor);

        String feedback;
        if (finalScore >= 85) {
            feedback = "Excellent! You demonstrated a strong understanding of " + q.getQuestion()
                    + ". Your answer was detailed and covered key concepts.";
        } else if (finalScore >= 70) {
            feedback = "Good job. You covered the main points, but could add more specific examples or technical details.";
        } else if (finalScore >= 40) {
            feedback = "A decent start, but you missed some critical keywords and your explanation could be more thorough.";
        } else {
            feedback = "This answer needs significant improvement. Try to focus on the key terms: " + q.getKeywords()
                    + ".";
        }

        return new Result(finalScore, feedback);
    }
}