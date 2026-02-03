package com.interview.service;

import org.springframework.stereotype.Service;
import com.interview.model.Question;
import com.interview.model.Result;

@Service
public class InterviewService {

    public Result evaluateAnswer(Question q, String answer) {
        if (answer == null || answer.trim().isEmpty()) {
            return new Result(0, "System Error: Null signal received. Please provide cognitive input.");
        }

        String[] keywords = q.getKeywords().split(",");
        java.util.List<String> matchedKeywords = new java.util.ArrayList<>();
        java.util.List<String> missingKeywords = new java.util.ArrayList<>();
        String content = answer.toLowerCase();

        for (String k : keywords) {
            String trimmedKey = k.trim().toLowerCase();
            if (content.contains(trimmedKey)) {
                matchedKeywords.add(trimmedKey);
            } else {
                missingKeywords.add(trimmedKey);
            }
        }

        // Base score from keywords
        double keywordScore = (matchedKeywords.size() * 100.0) / keywords.length;

        // Quality multipliers (simulating AI understanding)
        double lengthFactor = Math.min(answer.length() / 150.0, 1.15); // Bonus for detailed answers
        if (answer.length() < 30)
            lengthFactor = 0.4; // Heavy penalty for too short answers

        // Complexity bonus (looking for transition words/structure)
        double complexityBonus = 0;
        String[] advancedTokens = { "therefore", "furthermore", "however", "consequently", "specifically",
                "implementation" };
        for (String token : advancedTokens) {
            if (content.contains(token))
                complexityBonus += 2;
        }

        int finalScore = (int) Math.min(100, (keywordScore * lengthFactor) + complexityBonus);

        StringBuilder feedback = new StringBuilder();
        if (finalScore >= 85) {
            feedback.append("Excellent synchronization! You demonstrated mastery of \"").append(q.getQuestion())
                    .append("\". ");
            feedback.append("Key concepts identified: ").append(String.join(", ", matchedKeywords)).append(".");
        } else if (finalScore >= 60) {
            feedback.append("Signal stable. You covered ").append(matchedKeywords.size()).append(" out of ")
                    .append(keywords.length()).append(" core concepts. ");
            feedback.append("Consider detailing: ").append(String.join(", ", missingKeywords)).append(".");
        } else {
            feedback.append("Weak cognitive link. Your response missed critical architectural pillars. ");
            feedback.append("Focus on integrating these terms: ").append(String.join(", ", missingKeywords))
                    .append(".");
        }

        return new Result(finalScore, feedback.toString());
    }
}