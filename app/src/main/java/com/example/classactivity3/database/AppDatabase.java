package com.example.classactivity3.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.classactivity3.model.Note;
import com.example.classactivity3.model.Question;
import com.example.classactivity3.model.Quiz;

@Database(entities = {Note.class, Quiz.class, Question.class}, version = 3)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract NoteDao noteDao();

    public abstract QuizDao quizDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "app_database")
                    .fallbackToDestructiveMigration()
                    // VVV --- ADD THIS LINE FOR DIAGNOSIS --- VVV
                    .allowMainThreadQueries() // This will prevent the crash if it's a threading issue
                    .build();
        }
        return instance;
    }
}
