package com.example.classactivity3.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.classactivity3.model.Note;
import java.util.List;

@Dao
public interface NoteDao {
    @Insert
    void insert(Note note);

    @Update
    void update(Note note);

    @Delete
    void delete(Note note);

    @Query("SELECT * FROM note_table ORDER BY id DESC")
    LiveData<List<Note>> getAllNotes();

    // THIS IS THE NEW QUERY FOR THE SEARCH FEATURE
    @Query("SELECT * FROM note_table WHERE title LIKE :query OR content LIKE :query")
    LiveData<List<Note>> searchNotes(String query);
}
