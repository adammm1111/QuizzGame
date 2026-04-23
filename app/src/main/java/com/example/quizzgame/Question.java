package com.example.quizzgame;

public class Question {
    String question;
    String optionA, optionB, optionC, optionD;
    String correctAnswer;

    public Question(String question, String a, String b, String c, String d, String correct) {
        this.question = question;
        this.optionA = a;
        this.optionB = b;
        this.optionC = c;
        this.optionD = d;
        this.correctAnswer = correct;
    }
}