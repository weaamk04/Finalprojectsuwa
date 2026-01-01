package com.example.afinal;

public class Question {
    String question;
    String[] answers;
    int correctIndex;

    public Question(String question, String[] answers, int correctIndex) {
        this.question = question;
        this.answers = answers;
        this.correctIndex = correctIndex;
    }
}
