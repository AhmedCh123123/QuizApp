package com.example.classactivity3.model.quiz;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "answer_table",
        foreignKeys = @ForeignKey(entity = Question.class,
                parentColumns = "questionId",
                childColumns = "questionCreatorId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("questionCreatorId")})
public class Answer {

    @PrimaryKey(autoGenerate = true)
    public int answerId;

    public String text;

    public boolean isCorrect;

    // This is the foreign key that links an answer to a question
    public int questionCreatorId;

    public Answer(String text, boolean isCorrect, int questionCreatorId) {
        this.text = text;
        this.isCorrect = isCorrect;
        this.questionCreatorId = questionCreatorId;
    }
}
