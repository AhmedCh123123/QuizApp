package com.example.classactivity3.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.example.classactivity3.R;
import com.example.classactivity3.adapter.QuizAdapter;
import com.example.classactivity3.viewmodel.QuizViewModel;

public class QuizListFragment extends Fragment {

    private QuizViewModel quizViewModel;
    private QuizAdapter adapter;

    public QuizListFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_quiz_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Set up RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view_quizzes);
        adapter = new QuizAdapter();
        recyclerView.setAdapter(adapter);

        // Get the ViewModel
        // Use requireActivity() to scope the ViewModel to the Activity's lifecycle
        quizViewModel = new ViewModelProvider(requireActivity()).get(QuizViewModel.class);

        // Observe the LiveData from the ViewModel
        quizViewModel.getAllQuizzes().observe(getViewLifecycleOwner(), quizzes -> {
            // This will be called automatically when the data changes.
            adapter.setQuizzes(quizzes);
        });
    }
}
