package com.example.classactivity3;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

// Import all the fragments we need
import com.example.classactivity3.fragment.HomeFragment;
import com.example.classactivity3.fragment.NoteListFragment;
import com.example.classactivity3.fragment.QuizListFragment;
import com.example.classactivity3.fragment.SettingsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private SessionManager sessionManager;
    private ThemeManager themeManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- STEP 1: APPLY THEME (Must be before super.onCreate) ---
        applyTheme();

        // --- STEP 2: CALL SUPERCLASS METHOD ---
        super.onCreate(savedInstanceState);

        // --- STEP 3: CHECK LOGIN STATUS ---
        sessionManager = new SessionManager(this);
        if (!sessionManager.isLoggedIn()) {
            // If not logged in, redirect and stop this activity's creation.
            navigateToLogin();
            return; // IMPORTANT: Stop the rest of onCreate from running
        }

        // --- STEP 4: LOAD THE LAYOUT (Only if logged in) ---
        setContentView(R.layout.activity_main);

        // --- STEP 5: SETUP UI ELEMENTS ---
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(navListener);

        // --- STEP 6: LOAD DEFAULT FRAGMENT ---
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment()).commit();
        }
    }

    private void applyTheme() {
        themeManager = new ThemeManager(this);
        if (themeManager.getSavedTheme() == ThemeManager.THEME_DARK) {
            setTheme(R.style.AppTheme_Dark);
        } else {
            setTheme(R.style.AppTheme_Light);
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish(); // Close MainActivity so the user can't press 'back' to get to it
    }

    // --- BOTTOM NAVIGATION LISTENER ---
    private final BottomNavigationView.OnItemSelectedListener navListener =
            item -> {
                Fragment selectedFragment = null;
                int itemId = item.getItemId();

                if (itemId == R.id.nav_home) {
                    selectedFragment = new HomeFragment();
                } else if (itemId == R.id.nav_quizzes) {
                    selectedFragment = new QuizListFragment();
                } else if (itemId == R.id.nav_notes) {
                    selectedFragment = new NoteListFragment();
                } else if (itemId == R.id.nav_settings) {
                    selectedFragment = new SettingsFragment();
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, selectedFragment)
                            .commit();
                }
                return true;
            };

    // --- OPTIONS MENU CREATION ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }


    // --- OPTIONS MENU CLICK HANDLING ---
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        // --- VVV THIS IS THE NEWLY ADDED BLOCK FOR HELP VVV ---
        if (itemId == R.id.menu_help) {
            Intent intent = new Intent(this, WebViewActivity.class);
            startActivity(intent);
            return true;
        }
        // --- ^^^ END OF NEW BLOCK ^^^ ---

        // --- Existing Theme and Logout Logic ---
        else if (itemId == R.id.theme_light) {
            themeManager.saveTheme(ThemeManager.THEME_LIGHT);
            recreate();
            return true;
        } else if (itemId == R.id.theme_dark) {
            themeManager.saveTheme(ThemeManager.THEME_DARK);
            recreate();
            return true;
        } else if (itemId == R.id.menu_logout) {
            sessionManager.setLoggedIn(false);
            navigateToLogin();
            return true;
        }
        // --- Your Other Existing Logic ---
        else if (itemId == R.id.add_note_option) {
            startActivity(new Intent(this, AddEditNoteActivity.class));
            return true;
        } else if (itemId == R.id.create_quiz_option) {
            startActivity(new Intent(this, CreateQuizActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
