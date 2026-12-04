package com.example.sentimo_analysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Search extends AppCompatActivity {

    private ImageButton userButton, homeButton, historyButton;
    private Button backButton;
    private TextView displayText, sentimentTextView, resultText;
    private SentimentAnalyzer sentimentAnalyzer;
    private Handler backgroundHandler; // Handler for background processing
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);

        // Initialize UI elements
        userButton = findViewById(R.id.user);
        backButton = findViewById(R.id.BackBtn);
        homeButton = findViewById(R.id.home);
        historyButton = findViewById(R.id.history);
        displayText = findViewById(R.id.displayText);
        sentimentTextView = findViewById(R.id.textView5);
        resultText = findViewById(R.id.result_text);

        String userInputText = getIntent().getStringExtra("user_text");
        if (userInputText != null) {
            displayText.setText(userInputText); // ✅ Set the entered text
            Log.d("SearchActivity", "Displaying Entered Text: " + userInputText);
        } else {
            displayText.setText("No text entered.");
            Log.e("SearchActivity", "User input text is NULL");
        }

        String sentimentResult = getIntent().getStringExtra("sentiment_result");
        if (sentimentResult != null) {
            sentimentTextView.setText("Sentiment: " + sentimentResult);
            Log.d("SearchActivity", "Displaying Sentiment: " + sentimentResult);
        } else {
            sentimentTextView.setText("No Sentiment Data");
            Log.e("SearchActivity", "Sentiment result is NULL");
        }

        userButton.setOnClickListener(v -> {
            Intent intent = new Intent(Search.this, user.class);
            startActivity(intent);
        });

        historyButton.setOnClickListener(v -> {
            Intent intent = new Intent(Search.this, history.class);
            startActivity(intent);
        });
    }
    private void saveSearchHistory(String searchText) {
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Get existing history
        Set<String> historySet = sharedPreferences.getStringSet("history", new HashSet<>());

        // Convert HashSet to List to maintain order
        List<String> historyList = new ArrayList<>(historySet);
        historyList.remove(searchText); // Avoid duplicates
        historyList.add(0, searchText); // Add at the top

        // Convert back to HashSet for storage
        historySet = new HashSet<>(historyList);
        editor.putStringSet("history", historySet);
        editor.apply();
    }
}
