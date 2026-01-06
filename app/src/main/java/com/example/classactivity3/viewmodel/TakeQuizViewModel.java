package com.example.classactivity3.viewmodel;

import androidx.lifecycle.ViewModel;

import com.example.classactivity3.model.Question;

import java.util.List;

// This ViewModel will hold the state of a quiz while it's being taken.
public class TakeQuizViewModel extends ViewModel {

    public List<Question> questionList;
    public int questionCounter = 0;
    public int score = 0;
    public boolean answered = false;
    public Question currentQuestion;

}
