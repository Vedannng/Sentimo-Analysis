package com.example.sentimo_analysis;

import android.content.Context;
import android.util.Log;
import org.json.JSONObject;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.support.common.FileUtil;
import java.io.IOException;
import java.io.InputStream;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class SentimentAnalyzer {

    private static final String MODEL_PATH = "sentiment_model.tflite";
    private static final int MAX_LENGTH = 100;
    private Interpreter tflite;
    private Map<String, Integer> wordIndex;

    public SentimentAnalyzer(Context context) {
        try {
            tflite = new Interpreter(FileUtil.loadMappedFile(context, MODEL_PATH));
            wordIndex = loadWordIndex(context);
            Log.d("SentimentAnalyzer", "Model loaded successfully.");
        } catch (IOException e) {
            Log.e("MODEL LOAD ERROR:", "Failed to load model: " + e.getMessage());
        }
    }

    // Perform sentiment analysis on input text
    public String analyzeSentiment(String text) {
        Log.d("SentimentAnalyzer", "Analyzing: " + text);
        float[] resultArray = doInference(text);

        Log.d("SentimentAnalyzer", "Sentiment Scores: " + resultArray[0] + ", " + resultArray[1] + ", " + resultArray[2]);

        int sentiment = getPredictedSentiment(resultArray);
        String sentimentText = (sentiment == 0) ? "Negative 😞" : (sentiment == 1) ? "Positive 😀" : "Neutral 😊";

        Log.d("SentimentAnalyzer", "Predicted Sentiment: " + sentimentText);

        return sentimentText; }

    private float[] doInference(String inputText) {
        int[] tokenizedInput = tokenizeAndPad(inputText);
        float[] inputArray = new float[tokenizedInput.length];

        for (int i = 0; i < tokenizedInput.length; i++) {
            inputArray[i] = (float) tokenizedInput[i];
        }

        FloatBuffer inputBuffer = TensorHelper.floatArrayToBuffer(inputArray);
        float[][] outputArray = new float[1][3];

        tflite.run(inputBuffer, outputArray);
        return outputArray[0];
    }

    private int getPredictedSentiment(float[] probabilities) {
        int maxIndex = 0;
        for (int i = 1; i < probabilities.length; i++) {
            if (probabilities[i] > probabilities[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private int[] tokenizeAndPad(String inputText) {
        String[] words = inputText.toLowerCase().split("\\s+");
        int[] tokenized = new int[MAX_LENGTH];

        for (int i = 0; i < MAX_LENGTH; i++) {
            if (i < words.length) {
                tokenized[i] = wordIndex.getOrDefault(words[i], 1);
            } else {
                tokenized[i] = 0; // Pad with zeros
            }
        }
        return tokenized;
    }

    private Map<String, Integer> loadWordIndex(Context context) {
        Map<String, Integer> wordIndexMap = new HashMap<>();
        try {
            InputStream is = context.getAssets().open("word_index.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            JSONObject jsonObject = new JSONObject(json);

            Iterator<String> keys = jsonObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                wordIndexMap.put(key, jsonObject.getInt(key));
            }
        } catch (Exception e) {
            Log.e("WORD INDEX ERROR:", "Failed to load word index");
        }
        return wordIndexMap;
    }
}
