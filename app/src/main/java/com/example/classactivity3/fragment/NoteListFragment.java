package com.example.classactivity3.fragment;

import android.content.Intent; // <-- 1. ADD THIS IMPORT
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.classactivity3.AddEditNoteActivity; // <-- 2. ADD THIS IMPORT
import com.example.classactivity3.R;
import com.example.classactivity3.adapter.NoteAdapter;
import com.example.classactivity3.model.Note;
import com.example.classactivity3.viewmodel.NoteViewModel;

public class NoteListFragment extends Fragment {

    private NoteViewModel noteViewModel;
    private NoteAdapter adapter;

    public NoteListFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_note_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_notes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);

        adapter = new NoteAdapter();
        recyclerView.setAdapter(adapter);

        // --- VVV THIS IS THE NEW CODE BLOCK TO HANDLE CLICKS VVV ---
        // 3. Set the listener for normal item taps (for editing)
        adapter.setOnItemClickListener(note -> {
            Intent intent = new Intent(getActivity(), AddEditNoteActivity.class);
            // Pass the data of the clicked note to the AddEditNoteActivity.
            // We use constants from the activity itself for the keys.
            intent.putExtra(AddEditNoteActivity.EXTRA_ID, note.getId());
            intent.putExtra(AddEditNoteActivity.EXTRA_TITLE, note.getTitle());
            intent.putExtra(AddEditNoteActivity.EXTRA_CONTENT, note.getContent());
            startActivity(intent);
        });
        // --- ^^^ END OF NEW CODE BLOCK ^^^ ---

        noteViewModel = new ViewModelProvider(requireActivity()).get(NoteViewModel.class);
        noteViewModel.getAllNotes().observe(getViewLifecycleOwner(), notes -> {
            adapter.setNotes(notes);
        });

        // This registers the context menu for long-presses (for deleting)
        registerForContextMenu(recyclerView);
    }

    // This method handles the context menu selection (Delete action)
    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        if (item.getTitle().equals("Delete")) {
            Note noteToDelete = adapter.getLongPressedNote();
            if (noteToDelete != null) {
                noteViewModel.delete(noteToDelete);
                Toast.makeText(getContext(), "Note deleted", Toast.LENGTH_SHORT).show();
                return true;
            }
        }
        return super.onContextItemSelected(item);
    }
}
