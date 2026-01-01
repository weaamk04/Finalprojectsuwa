package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class QuizActivity extends AppCompatActivity {

    private TextView txtQuestion, txtCounter;
    private MaterialButton btnA, btnB, btnC, btnD;

    private int currentIndex = 0;
    private int score = 0;

    private final String[] questions = {
            "What is the output of: int x = 5; print(x * 2);",
            "Which keyword is used to declare a function in Dart?",
            "Which of these handles async code in Dart?",
            "What is the output of: int a=3; int b=2; print(a ~/ b);"
    };

    private final String[][] answers = {
            {"10", "5", "15", "Error"},
            {"func", "function", "void", "define"},
            {"async/await", "threads", "promises", "wait"},
            {"1", "1.5", "0", "Error"}
    };

    private final int[] correctIndex = {0, 2, 0, 0};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtQuestion = findViewById(R.id.txtQuestion);
        txtCounter = findViewById(R.id.txtCounter);

        btnA = findViewById(R.id.btnAnsA);
        btnB = findViewById(R.id.btnAnsB);
        btnC = findViewById(R.id.btnAnsC);
        btnD = findViewById(R.id.btnAnsD);

        showQuestion();

        btnA.setOnClickListener(v -> answer(0));
        btnB.setOnClickListener(v -> answer(1));
        btnC.setOnClickListener(v -> answer(2));
        btnD.setOnClickListener(v -> answer(3));
    }

    private void showQuestion() {
        if (currentIndex >= questions.length) {
            showResultDialog();
            return;
        }

        txtCounter.setText((currentIndex + 1) + " / " + questions.length);
        txtQuestion.setText(questions[currentIndex]);

        btnA.setText(answers[currentIndex][0]);
        btnB.setText(answers[currentIndex][1]);
        btnC.setText(answers[currentIndex][2]);
        btnD.setText(answers[currentIndex][3]);
    }

    private void answer(int selected) {
        if (selected == correctIndex[currentIndex]) {
            score++;
        }
        currentIndex++;
        showQuestion();
    }

    private void showResultDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Quiz Complete!")
                .setMessage("Your score is: " + score + " / " + questions.length)
                .setCancelable(false)
                .setPositiveButton("Restart Quiz", (dialog, which) -> {
                    dialog.dismiss();
                    currentIndex = 0;
                    score = 0;
                    showQuestion();
                })
                .setNegativeButton("Finish", (dialog, which) -> {
                    int quizId = getIntent().getIntExtra("quizId", -1);
                    Intent data = new Intent();
                    data.putExtra("quizId", quizId);
                    data.putExtra("isCompleted", true);
                    setResult(RESULT_OK, data);
                    dialog.dismiss();
                    finish();
                })
                .show();
    }
}