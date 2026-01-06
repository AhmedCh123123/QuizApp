package com.example.classactivity3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    // Hard-coded credentials for demonstration
    private static final String CORRECT_EMAIL = "user@example.com";
    private static final String CORRECT_PASSWORD = "password123";

    // UI Elements
    private TextInputEditText emailEditText;
    private TextInputEditText passwordEditText;
    private TextInputLayout emailLayout;
    private TextInputLayout passwordLayout;
    private Button loginButton;
    private ProgressBar progressBar;

    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize SessionManager
        sessionManager = new SessionManager(this);

        // Initialize UI Elements
        emailEditText = findViewById(R.id.tie_email);
        passwordEditText = findViewById(R.id.tie_password);
        emailLayout = findViewById(R.id.til_email);
        passwordLayout = findViewById(R.id.til_password);
// ^^^ NEW AND CORRECTED CODE ^^^

        loginButton = findViewById(R.id.btn_login);
        progressBar = findViewById(R.id.progress_bar);

        // Set login button click listener
        loginButton.setOnClickListener(v -> attemptLogin());
    }

    private void attemptLogin() {
        // Clear previous errors
        emailLayout.setError(null);
        passwordLayout.setError(null);

        // Get user input
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // --- Input Validation ---
        boolean isValid = true;
        if (TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError("Enter a valid email");
            isValid = false;
        }

        if (TextUtils.isEmpty(password)) {
            passwordLayout.setError("Password cannot be empty");
            isValid = false;
        }

        if (!isValid) {
            return; // Stop the login process if validation fails
        }

        // --- Simulate Network Delay and Login Check ---
        showLoading(true);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Check credentials
            if (email.equals(CORRECT_EMAIL) && password.equals(CORRECT_PASSWORD)) {
                // Login Success
                onLoginSuccess();
            } else {
                // Login Failed
                showLoading(false);
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            }
        }, 1500); // Simulate a 1.5-second network call
    }

    private void onLoginSuccess() {
        // 1. Save the login state
        sessionManager.setLoggedIn(true);

        // 2. Navigate to the MainActivity
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        // Clear the activity stack so the user can't press "back" to the login screen
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);

        // 3. Close the LoginActivity
        finish();
    }

    private void showLoading(boolean isLoading) {
        if (isLoading) {
            progressBar.setVisibility(View.VISIBLE);
            loginButton.setVisibility(View.GONE);
        } else {
            progressBar.setVisibility(View.GONE);
            loginButton.setVisibility(View.VISIBLE);
        }
    }
}
