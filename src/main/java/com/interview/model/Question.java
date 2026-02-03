package com.interview.model;

import jakarta.persistence.*;

@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String question;
    private String keywords;
    private String category;

    public int getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public String getKeywords() {
        return keywords;
    }

    public String getCategory() {
        return category;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}