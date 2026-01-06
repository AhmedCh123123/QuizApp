package com.example.classactivity3.model.quiz;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "quiz_table")
public class Quiz {

    @PrimaryKey(autoGenerate = true)
    public int quizId;

    public String title;

    public Quiz(String title) {
        this.title = title;
    }
}
