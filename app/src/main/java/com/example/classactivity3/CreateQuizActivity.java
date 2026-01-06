package com.example.classactivity3;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.classactivity3.model.Question;
import com.example.classactivity3.model.Quiz;
import com.example.classactivity3.viewmodel.QuizViewModel;

import java.util.ArrayList;
import java.util.List;

public class CreateQuizActivity extends AppCompatActivity {

    private LinearLayout questionsContainer;
    private EditText editTextQuizTitle;
    private QuizViewModel quizViewModel;

    // VVV --- STEP 1: ADD A LIST TO HOLD THE QUESTION VIEWS --- VVV
    private final List<View> questionViews = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_quiz);

        setTitle("Create a New Quiz");

        quizViewModel = new ViewModelProvider(this).get(QuizViewModel.class);

        questionsContainer = findViewById(R.id.container_questions);
        editTextQuizTitle = findViewById(R.id.edit_text_quiz_title);
        Button buttonAddQuestion = findViewById(R.id.button_add_question);
        Button buttonSaveQuiz = findViewById(R.id.button_save_quiz);

        buttonAddQuestion.setOnClickListener(v -> addQuestionView());
        buttonSaveQuiz.setOnClickListener(v -> saveQuiz());

        // Add one question view by default
        addQuestionView();
    }

    // VVV --- STEP 2: MODIFY THIS METHOD --- VVV
    private void addQuestionView() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View questionView = inflater.inflate(R.layout.item_question_edit, questionsContainer, false);

        // Add the view to our list and to the layout
        questionViews.add(questionView);
        questionsContainer.addView(questionView);
    }

    // VVV --- STEP 3: MODIFY THE SAVE METHOD --- VVV
    private void saveQuiz() {
        String quizTitle = editTextQuizTitle.getText().toString().trim();
        if (quizTitle.isEmpty()) {
            Toast.makeText(this, "Please enter a quiz title", Toast.LENGTH_SHORT).show();
            return;
        }

        // Now we check our list, which is safer
        if (questionViews.isEmpty()) {
            Toast.makeText(this, "Please add at least one question", Toast.LENGTH_SHORT).show();
            return;
        }

        List<Question> questions = new ArrayList<>();

        // Loop through our dedicated list of question views
        for (int i = 0; i < questionViews.size(); i++) {
            View questionView = questionViews.get(i); // Get view from our list

            // These findViewById calls are now much more reliable
            EditText etQuestion = questionView.findViewById(R.id.edit_text_question);
            EditText etAnswer1 = questionView.findViewById(R.id.edit_text_answer1);
            EditText etAnswer2 = questionView.findViewById(R.id.edit_text_answer2);
            EditText etAnswer3 = questionView.findViewById(R.id.edit_text_answer3);
            EditText etAnswer4 = questionView.findViewById(R.id.edit_text_answer4);

            // It's good practice to check for nulls before using the views
            if (etQuestion == null || etAnswer1 == null || etAnswer2 == null || etAnswer3 == null || etAnswer4 == null) {
                // This indicates a problem with item_question_edit.xml
                Toast.makeText(this, "Error finding views in question " + (i + 1), Toast.LENGTH_LONG).show();
                return;
            }

            String questionText = etQuestion.getText().toString().trim();
            String answer1 = etAnswer1.getText().toString().trim();
            String answer2 = etAnswer2.getText().toString().trim();
            String answer3 = etAnswer3.getText().toString().trim();
            String answer4 = etAnswer4.getText().toString().trim();

            if (questionText.isEmpty() || answer1.isEmpty() || answer2.isEmpty() || answer3.isEmpty() || answer4.isEmpty()) {
                Toast.makeText(this, "Please fill out all fields for question " + (i + 1), Toast.LENGTH_SHORT).show();
                return;
            }

            questions.add(new Question(questionText, answer1, answer2, answer3, answer4, 0));
        }

        Quiz quiz = new Quiz(quizTitle);
        quizViewModel.insertQuizWithQuestions(quiz, questions);

        Toast.makeText(this, "Quiz saved successfully!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
