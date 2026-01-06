package com.example.classactivity3.database;

import android.app.Application;
import androidx.lifecycle.LiveData; // <-- IMPORT
import com.example.classactivity3.model.Question;
import com.example.classactivity3.model.Quiz;
import com.example.classactivity3.model.QuizWithQuestions; // <-- IMPORT
import java.util.List; // <-- IMPORT
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class QuizRepository {

    private final QuizDao quizDao;
    private final ExecutorService executorService;
    private final LiveData<List<QuizWithQuestions>> allQuizzes; // <-- ADD THIS

    public QuizRepository(Application application) {
        AppDatabase database = AppDatabase.getInstance(application);
        quizDao = database.quizDao();
        executorService = Executors.newSingleThreadExecutor();
        allQuizzes = quizDao.getAllQuizzesWithQuestions(); // <-- INITIALIZE THIS
    }

    public void insertQuizWithQuestions(Quiz quiz, List<Question> questions) {
        executorService.execute(() -> {
            long quizId = quizDao.insertQuiz(quiz);
            for (Question question : questions) {
                question.setQuizId((int) quizId);
                quizDao.insertQuestion(question);
            }
        });
    }

    // VVV --- ADD THIS NEW METHOD --- VVV
    public LiveData<List<QuizWithQuestions>> getAllQuizzes() {
        return allQuizzes;
    }
}
