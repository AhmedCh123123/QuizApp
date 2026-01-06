package com.example.classactivity3;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider; // <-- ADD THIS

import com.example.classactivity3.adapter.QuizAdapter;
import com.example.classactivity3.model.Question;
import com.example.classactivity3.model.QuizWithQuestions;
import com.example.classactivity3.viewmodel.TakeQuizViewModel; // <-- ADD THIS

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TakeQuizActivity extends AppCompatActivity {

    private TextView textViewQuestion;
    private RadioGroup radioGroupAnswers;
    private RadioButton radioButton1, radioButton2, radioButton3, radioButton4;
    private Button buttonConfirmNext;

    // --- VVV All state is now handled by the ViewModel VVV ---
    private TakeQuizViewModel viewModel;
    private int questionCountTotal;
    // --- ^^^ --------------------------------------------- ^^^

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_take_quiz);

        // --- VVV Initialize the ViewModel --- VVV
        viewModel = new ViewModelProvider(this).get(TakeQuizViewModel.class);
        // --- ^^^ -------------------------- ^^^

        textViewQuestion = findViewById(R.id.text_view_question);
        radioGroupAnswers = findViewById(R.id.radio_group_answers);
        radioButton1 = findViewById(R.id.radio_button1);
        radioButton2 = findViewById(R.id.radio_button2);
        radioButton3 = findViewById(R.id.radio_button3);
        radioButton4 = findViewById(R.id.radio_button4);
        buttonConfirmNext = findViewById(R.id.button_confirm_next);

        // Only load data from Intent if ViewModel is new (not a screen rotation)
        if (viewModel.questionList == null) {
            QuizWithQuestions quizWithQuestions = (QuizWithQuestions) getIntent().getSerializableExtra(QuizAdapter.EXTRA_QUIZ);
            if (quizWithQuestions != null && quizWithQuestions.questions != null && !quizWithQuestions.questions.isEmpty()) {
                viewModel.questionList = quizWithQuestions.questions;
                questionCountTotal = viewModel.questionList.size();
                showNextQuestion();
            } else {
                Toast.makeText(this, "No questions found.", Toast.LENGTH_SHORT).show();
                finish();
            }
        } else {
            // It's a screen rotation: restore the state without reloading data
            questionCountTotal = viewModel.questionList.size();
            restoreQuestionState();
        }

        buttonConfirmNext.setOnClickListener(v -> {
            if (!viewModel.answered) {
                if (radioGroupAnswers.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(TakeQuizActivity.this, "Please select an answer", Toast.LENGTH_SHORT).show();
                } else {
                    checkAnswer();
                }
            } else {
                showNextQuestion();
            }
        });
    }

    private void showNextQuestion() {
        resetButtonColors();
        radioGroupAnswers.clearCheck();

        if (viewModel.questionCounter < questionCountTotal) {
            viewModel.currentQuestion = viewModel.questionList.get(viewModel.questionCounter);
            textViewQuestion.setText(viewModel.currentQuestion.getQuestionText());

            List<String> answers = new ArrayList<>(Arrays.asList(
                    viewModel.currentQuestion.getAnswer1(), viewModel.currentQuestion.getAnswer2(),
                    viewModel.currentQuestion.getAnswer3(), viewModel.currentQuestion.getAnswer4()
            ));
            Collections.shuffle(answers);

            radioButton1.setText(answers.get(0));
            radioButton2.setText(answers.get(1));
            radioButton3.setText(answers.get(2));
            radioButton4.setText(answers.get(3));

            viewModel.answered = false;
            buttonConfirmNext.setText("Confirm");
        } else {
            finishQuiz();
        }
    }

    private void checkAnswer() {
        viewModel.answered = true;
        RadioButton rbSelected = findViewById(radioGroupAnswers.getCheckedRadioButtonId());
        String answerText = rbSelected.getText().toString();

        if (answerText.equals(viewModel.currentQuestion.getAnswer1())) {
            viewModel.score++;
            rbSelected.setTextColor(Color.GREEN);
        } else {
            rbSelected.setTextColor(Color.RED);
            showCorrectAnswer();
        }

        viewModel.questionCounter++;

        if (viewModel.questionCounter < questionCountTotal) {
            buttonConfirmNext.setText("Next");
        } else {
            buttonConfirmNext.setText("Finish");
        }
    }

    // --- New method to restore the UI after rotation ---
    private void restoreQuestionState() {
        textViewQuestion.setText(viewModel.currentQuestion.getQuestionText());

        List<String> answers = new ArrayList<>(Arrays.asList(
                viewModel.currentQuestion.getAnswer1(), viewModel.currentQuestion.getAnswer2(),
                viewModel.currentQuestion.getAnswer3(), viewModel.currentQuestion.getAnswer4()
        ));
        Collections.shuffle(answers); // Order will be different, but answers are the same
        radioButton1.setText(answers.get(0));
        radioButton2.setText(answers.get(1));
        radioButton3.setText(answers.get(2));
        radioButton4.setText(answers.get(3));

        // If question was already answered, restore the feedback
        if (viewModel.answered) {
            // We can't know which radio button was selected, so we just show the correct answer
            showCorrectAnswer();
            if (viewModel.questionCounter < questionCountTotal) {
                buttonConfirmNext.setText("Next");
            } else {
                buttonConfirmNext.setText("Finish");
            }
        }
    }

    // --- Helper methods for cleaner code ---
    private void showCorrectAnswer() {
        // Highlight the correct answer in green
        String correctAnswer = viewModel.currentQuestion.getAnswer1();
        if (radioButton1.getText().toString().equals(correctAnswer)) {
            radioButton1.setTextColor(Color.GREEN);
        } else if (radioButton2.getText().toString().equals(correctAnswer)) {
            radioButton2.setTextColor(Color.GREEN);
        } else if (radioButton3.getText().toString().equals(correctAnswer)) {
            radioButton3.setTextColor(Color.GREEN);
        } else if (radioButton4.getText().toString().equals(correctAnswer)) {
            radioButton4.setTextColor(Color.GREEN);
        }
    }

    private void resetButtonColors() {
        radioButton1.setTextColor(Color.BLACK);
        radioButton2.setTextColor(Color.BLACK);
        radioButton3.setTextColor(Color.BLACK);
        radioButton4.setTextColor(Color.BLACK);
    }

    private void finishQuiz() {
        Intent resultIntent = new Intent(this, ResultsActivity.class);
        resultIntent.putExtra(ResultsActivity.EXTRA_SCORE, viewModel.score);
        resultIntent.putExtra(ResultsActivity.EXTRA_TOTAL_QUESTIONS, questionCountTotal);
        startActivity(resultIntent);
        finish();
    }
}
