package com.example.classactivity3.model;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.io.Serializable; // Required for passing between Activities
import java.util.List;

// This class is a POJO (Plain Old Java Object) used to receive query results.
// It is NOT an entity in the database.
// It now implements Serializable so it can be passed in an Intent.
public class QuizWithQuestions implements Serializable {

    @Embedded
    public Quiz quiz;

    @Relation(
            parentColumn = "id", // The parent's ID column (from Quiz)
            entityColumn = "quizId" // The child's ID column (from Question)
    )
    public List<Question> questions;
}
