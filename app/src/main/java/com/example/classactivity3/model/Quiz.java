package com.example.classactivity3.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

// A single, correct definition for the Quiz class.
// It uses the correct table name "quizzes" and implements Serializable for passing between activities.
@Entity(tableName = "quizzes")
public class Quiz implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String title;

    public Quiz(String title) {
        this.title = title;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
