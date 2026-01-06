package com.example.classactivity3.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

import com.example.classactivity3.model.Question;
import com.example.classactivity3.model.Quiz;
import com.example.classactivity3.model.QuizWithQuestions;

import java.util.List;

@Dao
public interface QuizDao {

    @Insert
    long insertQuiz(Quiz quiz);

    @Insert
    void insertQuestion(Question question);

    // VVV --- THIS METHOD HAS BEEN CORRECTED --- VVV
    @Transaction
    @Query("SELECT * FROM quizzes") // Corrected from "quiz_table" to "quizzes"
    LiveData<List<QuizWithQuestions>> getAllQuizzesWithQuestions();
}
