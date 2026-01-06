package com.example.classactivity3.model;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import java.io.Serializable; // Required for passing the object between Activities

// The table name is corrected to "questions" to match our DAO.
// The class now implements Serializable.
@Entity(tableName = "questions",
        foreignKeys = @ForeignKey(entity = Quiz.class,
                parentColumns = "id",
                childColumns = "quizId",
                onDelete = ForeignKey.CASCADE))
public class Question implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String questionText;

    private String answer1; // Correct Answer
    private String answer2; // Wrong Answer
    private String answer3; // Wrong Answer
    private String answer4; // Wrong Answer

    @ColumnInfo(index = true)
    private int quizId; // This links the question to a quiz

    public Question(String questionText, String answer1, String answer2, String answer3, String answer4, int quizId) {
        this.questionText = questionText;
        this.answer1 = answer1;
        this.answer2 = answer2;
        this.answer3 = answer3;
        this.answer4 = answer4;
        this.quizId = quizId;
    }

    // --- GETTERS ---
    public int getId() {
        return id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getAnswer1() {
        return answer1;
    }

    public String getAnswer2() {
        return answer2;
    }

    public String getAnswer3() {
        return answer3;
    }

    public String getAnswer4() {
        return answer4;
    }

    public int getQuizId() {
        return quizId;
    }

    // --- SETTERS ---
    public void setId(int id) {
        this.id = id;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }
}
