package com.interview.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.interview.model.Question;
import com.interview.model.Result;

class InterviewServiceTest {

    @Test
    void evaluateAnswer_shouldReturnExpectedScoreAndFeedback() {
        InterviewService service = new InterviewService();
        Question q = new Question();
        q.setKeywords("java,spring,dependency injection");
        Result res = service.evaluateAnswer(q, "I used Java and Spring and dependency injection patterns.");
        assertNotNull(res);
        assertTrue(res.getScore() > 70);
        assertEquals("Excellent Answer", res.getFeedback());
    }

    @Test
    void evaluateAnswer_partialMatch_shouldReturnAverage() {
        InterviewService service = new InterviewService();
        Question q = new Question();
        q.setKeywords("java,spring,hibernate");
        Result res = service.evaluateAnswer(q, "I used Java and some hibernate features.");
        assertEquals("Average Answer", res.getFeedback());
    }

    @Test
    void evaluateAnswer_noMatch_shouldReturnNeedsImprovement() {
        InterviewService service = new InterviewService();
        Question q = new Question();
        q.setKeywords("java,spring,hibernate");
        Result res = service.evaluateAnswer(q, "I used python for scripting.");
        assertEquals("Needs Improvement", res.getFeedback());
    }
}