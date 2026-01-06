package com.example.classactivity3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class ResultsActivity extends AppCompatActivity {

    // VVV --- THESE LINES WERE MISSING --- VVV
    public static final String EXTRA_SCORE = "extraScore";
    public static final String EXTRA_TOTAL_QUESTIONS = "extraTotalQuestions";
    // ^^^ --------------------------------- ^^^

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        TextView textViewScore = findViewById(R.id.text_view_score);
        Button buttonFinish = findViewById(R.id.button_finish_quiz);

        Intent intent = getIntent();
        int score = intent.getIntExtra(EXTRA_SCORE, 0);
        int totalQuestions = intent.getIntExtra(EXTRA_TOTAL_QUESTIONS, 0);

        textViewScore.setText(String.format(Locale.getDefault(), "Your Score: %d / %d", score, totalQuestions));

        buttonFinish.setOnClickListener(v -> {
            // Finish this activity and return to the main quiz list
            finish();
        });
    }
}
