package com.example.classactivity3.model.quiz;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "question_table",
        foreignKeys = @ForeignKey(entity = Quiz.class,
                parentColumns = "quizId",
                childColumns = "quizCreatorId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("quizCreatorId")})
public class Question {

    @PrimaryKey(autoGenerate = true)
    public int questionId;

    public String text;

    // This is the foreign key that links a question to a quiz
    public int quizCreatorId;

    public Question(String text, int quizCreatorId) {
        this.text = text;
        this.quizCreatorId = quizCreatorId;
    }
}
