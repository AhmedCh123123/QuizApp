package com.example.classactivity3;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.appcompat.app.AppCompatActivity;

public class WebViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_web_view);

        // Set a title for the activity's action bar
        setTitle("Help");

        // Find the WebView by the ID we gave it in the layout file
        WebView webView = findViewById(R.id.web_view);

        // Enable JavaScript (good practice for modern websites)
        webView.getSettings().setJavaScriptEnabled(true);

        // Set a WebViewClient to open links inside the app, not in an external browser
        webView.setWebViewClient(new WebViewClient());

        // Load the desired URL
        webView.loadUrl("https://en.wikipedia.org/wiki/Software_engineering");
    }
}
