package com.example.classactivity3;

import android.content.Context;
import android.content.SharedPreferences;

public class ThemeManager {
    // The name of our theme preferences file
    private static final String PREF_NAME = "ThemePreferences";

    // The key for the integer that stores the chosen theme
    private static final String KEY_THEME = "selectedTheme";

    // Define constants to represent the themes, making the code more readable
    public static final int THEME_LIGHT = 0;
    public static final int THEME_DARK = 1;

    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor editor;

    // Constructor
    public ThemeManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    /**
     * Saves the selected theme choice.
     * @param theme The theme to save (e.g., ThemeManager.THEME_LIGHT or ThemeManager.THEME_DARK)
     */
    public void saveTheme(int theme) {
        editor.putInt(KEY_THEME, theme);
        editor.apply();
    }

    /**
     * Retrieves the saved theme.
     * @return The saved theme, defaulting to Light if none is saved.
     */
    public int getSavedTheme() {
        // Read the integer value. If it doesn't exist, default to THEME_LIGHT.
        return sharedPreferences.getInt(KEY_THEME, THEME_LIGHT);
    }
}
