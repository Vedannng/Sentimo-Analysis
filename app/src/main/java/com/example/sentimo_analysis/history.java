package com.example.sentimo_analysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class history extends AppCompatActivity {

    private ImageButton homeButton, userButton, historyButton;
    private ListView historyListView;
    private SharedPreferences sharedPreferences;
    private ArrayAdapter<String> adapter;
    private List<String> historyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_history);

        homeButton = findViewById(R.id.home);
        userButton = findViewById(R.id.user);
        historyButton = findViewById(R.id.history);
        historyListView = findViewById(R.id.historyListView);

        sharedPreferences = getSharedPreferences("SearchHistory", MODE_PRIVATE);
        loadSearchHistory();

        userButton.setOnClickListener(v -> {
            Intent intent = new Intent(history.this, user.class);
            startActivity(intent);
        });

        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(history.this, home.class);
            startActivity(intent);
        });
    }

    private void loadSearchHistory() {
        Set<String> historySet = sharedPreferences.getStringSet("history", null);
        historyList = new ArrayList<>();

        if (historySet != null) {
            historyList.addAll(historySet);
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, historyList);
        historyListView.setAdapter(adapter);
    }
}
