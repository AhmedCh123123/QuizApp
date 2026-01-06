package com.example.classactivity3.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.classactivity3.LoginActivity;
import com.example.classactivity3.R;
import com.example.classactivity3.SessionManager;

public class SettingsFragment extends Fragment {

    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        // Initialize SessionManager
        sessionManager = new SessionManager(requireActivity());

        // Find the logout button
        Button logoutButton = view.findViewById(R.id.btn_logout);

        // Set the click listener for the button
        logoutButton.setOnClickListener(v -> {
            // Set the login flag to false
            sessionManager.setLoggedIn(false);

            // Navigate back to the LoginActivity
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            // Clear the activity stack
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);

            // Finish the current activity (MainActivity)
            requireActivity().finish();
        });

        return view;
    }
}
