package com.example.classactivity3.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData; // <-- IMPORT
import com.example.classactivity3.database.QuizRepository;
import com.example.classactivity3.model.Question;
import com.example.classactivity3.model.Quiz;
import com.example.classactivity3.model.QuizWithQuestions; // <-- IMPORT
import java.util.List;

public class QuizViewModel extends AndroidViewModel {

    private final QuizRepository repository;
    private final LiveData<List<QuizWithQuestions>> allQuizzes; // <-- ADD THIS

    public QuizViewModel(@NonNull Application application) {
        super(application);
        repository = new QuizRepository(application);
        allQuizzes = repository.getAllQuizzes(); // <-- INITIALIZE THIS
    }

    public void insertQuizWithQuestions(Quiz quiz, List<Question> questions) {
        repository.insertQuizWithQuestions(quiz, questions);
    }

    // VVV --- ADD THIS NEW METHOD --- VVV
    public LiveData<List<QuizWithQuestions>> getAllQuizzes() {
        return allQuizzes;
    }
}
