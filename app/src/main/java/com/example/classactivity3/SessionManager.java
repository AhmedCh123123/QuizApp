package com.example.classactivity3;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    // The name of our shared preferences file
    private static final String PREF_NAME = "AppSession";

    // The key for the boolean flag that tells us if the user is logged in
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";

    private final SharedPreferences sharedPreferences;
    private final SharedPreferences.Editor editor;

    // Constructor
    public SessionManager(Context context) {
        // Get an instance of SharedPreferences
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        // Get an editor to be able to write data
        editor = sharedPreferences.edit();
    }

    /**
     * Saves the user's login status.
     * @param isLoggedIn true if the user is logged in, false otherwise.
     */
    public void setLoggedIn(boolean isLoggedIn) {
        // Put the boolean value into the editor
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn);
        // Apply the changes to the file
        editor.apply();
    }

    /**
     * Checks if the user is currently logged in.
     * @return true if the user is logged in, false otherwise.
     */
    public boolean isLoggedIn() {
        // Read the boolean value. If it doesn't exist, default to 'false'.
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }
}
