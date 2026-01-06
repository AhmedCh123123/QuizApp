package com.example.classactivity3;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.classactivity3.model.Note;
import com.example.classactivity3.viewmodel.NoteViewModel;

public class AddEditNoteActivity extends AppCompatActivity {

    // Constants for the keys we use to pass data in the Intent
    public static final String EXTRA_ID = "com.example.classactivity3.EXTRA_ID";
    public static final String EXTRA_TITLE = "com.example.classactivity3.EXTRA_TITLE";
    public static final String EXTRA_CONTENT = "com.example.classactivity3.EXTRA_CONTENT";

    private EditText editTextTitle;
    private EditText editTextContent;
    private NoteViewModel noteViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_note2);

        editTextTitle = findViewById(R.id.edit_text_title);
        editTextContent = findViewById(R.id.edit_text_content);
        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);

        // This adds the "back" button to the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_close);
        }

        // --- VVV THIS IS THE NEW LOGIC TO CHECK FOR EDIT MODE VVV ---
        Intent intent = getIntent();

        // The 'hasExtra' check determines if we are adding or editing.
        if (intent.hasExtra(EXTRA_ID)) {
            // We are editing an existing note
            setTitle("Edit Note");
            editTextTitle.setText(intent.getStringExtra(EXTRA_TITLE));
            editTextContent.setText(intent.getStringExtra(EXTRA_CONTENT));
        } else {
            // We are adding a new note
            setTitle("Add Note");
        }
        // --- ^^^ END OF NEW LOGIC ^^^ ---
    }

    private void saveNote() {
        String title = editTextTitle.getText().toString().trim();
        String content = editTextContent.getText().toString().trim();

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Please insert a title and content", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- VVV THIS IS THE NEW SAVE/UPDATE LOGIC VVV ---
        Intent intent = getIntent();
        int id = intent.getIntExtra(EXTRA_ID, -1); // Get the ID from the intent

        Note note = new Note(title, content);

        if (id != -1) {
            // If the ID is valid, we are updating an existing note.
            // We must set the ID on the note object so Room knows which one to update.
            note.setId(id);
            noteViewModel.update(note);
            Toast.makeText(this, "Note updated", Toast.LENGTH_SHORT).show();
        } else {
            // If the ID is -1, it means we are adding a new note.
            noteViewModel.insert(note);
            Toast.makeText(this, "Note saved", Toast.LENGTH_SHORT).show();
        }
        // --- ^^^ END OF NEW LOGIC ^^^ ---

        finish(); // Close the activity and go back to the list
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.add_note_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.save_note) {
            saveNote();
            return true;
        } else if (item.getItemId() == android.R.id.home) {
            // This handles the click on the top-left "back" button
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
