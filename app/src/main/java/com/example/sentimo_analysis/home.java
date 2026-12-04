package com.example.sentimo_analysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class home extends AppCompatActivity {

    private Button submitButton;
    private ImageButton userButton, historyButton;
    private EditText userInput;
    private SharedPreferences sharedPreferences;
    private SentimentAnalyzer sentimentAnalyzer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        submitButton = findViewById(R.id.submit);
        userButton = findViewById(R.id.user);
        historyButton = findViewById(R.id.history);
        userInput = findViewById(R.id.userInput);

        sharedPreferences = getSharedPreferences("SearchHistory", MODE_PRIVATE);
        sentimentAnalyzer = new SentimentAnalyzer(this);

        submitButton.setOnClickListener(v -> {
            String inputText = userInput.getText().toString().trim();
            if (!inputText.isEmpty()) {
                saveSearchHistory(inputText);

                // Perform sentiment analysis
                String sentimentResult = sentimentAnalyzer.analyzeSentiment(inputText);

                Toast.makeText(home.this, "Sentiment: " + sentimentResult, Toast.LENGTH_LONG).show();

                Intent intent = new Intent(home.this, Search.class);
                intent.putExtra("user_text", inputText);
                intent.putExtra("sentiment_result", sentimentResult);
                startActivity(intent);
            }
            else {
                Toast.makeText(home.this, "Please enter text!", Toast.LENGTH_SHORT).show();
            }
        });

        userButton.setOnClickListener(v -> {
            Intent intent = new Intent(home.this, user.class);
            startActivity(intent);
        });

        historyButton.setOnClickListener(v -> {
            Intent intent = new Intent(home.this, history.class);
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
