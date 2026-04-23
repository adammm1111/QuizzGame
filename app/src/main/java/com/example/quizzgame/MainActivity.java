package com.example.quizzgame;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvQuestion, tvResult, tvScore;
    Button btnA, btnB, btnC, btnD, btnNext;

    int currentQuestion = 0;
    int score = 0;

    Question[] questions = {
            new Question("What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris"),
            new Question("Which planet is closest to the Sun?", "Earth", "Venus", "Mercury", "Mars", "Mercury"),
            new Question("How many sides does a hexagon have?", "5", "6", "7", "8", "6"),
            new Question("What language is used in Android?", "Swift", "Python", "Ruby", "Java", "Java"),
            new Question("Which ocean is the largest?", "Atlantic", "Indian", "Arctic", "Pacific", "Pacific")
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvResult   = findViewById(R.id.tvResult);
        tvScore    = findViewById(R.id.tvScore);
        btnA       = findViewById(R.id.btnA);
        btnB       = findViewById(R.id.btnB);
        btnC       = findViewById(R.id.btnC);
        btnD       = findViewById(R.id.btnD);
        btnNext    = findViewById(R.id.btnNext);

        loadQuestion();

        btnA.setOnClickListener(v -> checkAnswer("A"));
        btnB.setOnClickListener(v -> checkAnswer("B"));
        btnC.setOnClickListener(v -> checkAnswer("C"));
        btnD.setOnClickListener(v -> checkAnswer("D"));

        btnNext.setOnClickListener(v -> {
            currentQuestion++;
            if (currentQuestion < questions.length) {
                loadQuestion();
            } else {
                tvQuestion.setText("Quiz Done! Final Score: " + score + "/" + questions.length);
                btnA.setVisibility(View.GONE);
                btnB.setVisibility(View.GONE);
                btnC.setVisibility(View.GONE);
                btnD.setVisibility(View.GONE);
                btnNext.setVisibility(View.GONE);
                tvResult.setText("");
            }
        });
    }

    void loadQuestion() {
        Question q = questions[currentQuestion];
        tvQuestion.setText((currentQuestion + 1) + ". " + q.question);
        btnA.setText("A: " + q.optionA);
        btnB.setText("B: " + q.optionB);
        btnC.setText("C: " + q.optionC);
        btnD.setText("D: " + q.optionD);
        tvResult.setText("");
        btnNext.setVisibility(View.GONE);
        btnA.setEnabled(true);
        btnB.setEnabled(true);
        btnC.setEnabled(true);
        btnD.setEnabled(true);
    }

    void checkAnswer(String selected) {
        Question q = questions[currentQuestion];
        String correct = q.correctAnswer;
        String selectedAnswer = "";

        if (selected.equals("A")) selectedAnswer = q.optionA;
        if (selected.equals("B")) selectedAnswer = q.optionB;
        if (selected.equals("C")) selectedAnswer = q.optionC;
        if (selected.equals("D")) selectedAnswer = q.optionD;

        if (selectedAnswer.equals(correct)) {
            score++;
            tvResult.setText("Correct!");
            tvResult.setTextColor(Color.GREEN);
        } else {
            tvResult.setText("Wrong! Answer: " + correct);
            tvResult.setTextColor(Color.RED);
        }

        tvScore.setText("Score: " + score);
        btnNext.setVisibility(View.VISIBLE);
        btnA.setEnabled(false);
        btnB.setEnabled(false);
        btnC.setEnabled(false);
        btnD.setEnabled(false);
    }
}