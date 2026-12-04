package com.example.sentimo_analysis;

import android.app.Application;

public class MyApplication extends Application {
    private SentimentAnalyzer sentimentAnalyzer;

    @Override
    public void onCreate() {
        super.onCreate();
        try {
            sentimentAnalyzer = new SentimentAnalyzer(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public SentimentAnalyzer getSentimentAnalyzer() {
        return sentimentAnalyzer;
    }
}
