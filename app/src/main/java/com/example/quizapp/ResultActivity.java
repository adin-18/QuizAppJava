package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    TextView tv, tv2, tv3, tv4;
    Button btnRestart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tv = findViewById(R.id.tvres);
        tv2 = findViewById(R.id.tvres2);
        tv3 = findViewById(R.id.tvres3);
        tv4 = findViewById(R.id.tvres4);
        btnRestart = findViewById(R.id.btnRestart);

        int correctAnswers = QuestionsActivity.correct;
        int totalQuestions = QuestionsActivity.correct + QuestionsActivity.wrong;

        StringBuffer sb = new StringBuffer();
        sb.append("Correct answers: " + correctAnswers + "\n");
        StringBuffer sb2 = new StringBuffer();
        sb2.append("Wrong Answers: " + QuestionsActivity.wrong + "\n");
        StringBuffer sb3 = new StringBuffer();
        sb3.append("Questions Attempted: " + totalQuestions + "\n");

        String message;
        if (correctAnswers >= 9) {
            message = "Excellent!";
        } else if (correctAnswers >= 7) {
            message = "Great Work!";
        } else if (correctAnswers >= 4) {
            message = "Good Job!";
        } else {
            message = "Better luck next time.";
        }

        tv.setText(sb);
        tv2.setText(sb2);
        tv3.setText(sb3);
        tv4.setText(message);

        QuestionsActivity.correct = 0;
        QuestionsActivity.wrong = 0;

        btnRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(in);
            }
        });
    }
}