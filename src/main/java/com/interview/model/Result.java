package com.interview.model;

public class Result {
    private final int score;
    private final String feedback;

    public Result(int score, String feedback) {
        this.score = score;
        this.feedback = feedback;
    }

    public int getScore() { return score; }
    public String getFeedback() { return feedback; }
}