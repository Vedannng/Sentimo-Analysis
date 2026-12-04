package com.example.sentimo_analysis;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;

public class user extends AppCompatActivity {

    private Button backButton, logoutButton, profleButton;
    private FirebaseAuth mAuth;
    private GoogleSignInClient mGoogleSignInClient;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("SearchHistory", MODE_PRIVATE);

        // Initialize Google Sign-In Client
        try {
            mGoogleSignInClient = GoogleSignIn.getClient(this,
                    new com.google.android.gms.auth.api.signin.GoogleSignInOptions.Builder(
                            com.google.android.gms.auth.api.signin.GoogleSignInOptions.DEFAULT_SIGN_IN
                    ).build()
            );
        } catch (Exception e) {
            Log.e("LogoutError", "Error initializing GoogleSignInClient: " + e.getMessage());
        }

        backButton = findViewById(R.id.backBtn3);
        logoutButton = findViewById(R.id.logoutBtn);
        profleButton = findViewById(R.id.profile1);

        backButton.setOnClickListener(v -> {
            Intent intent = new Intent(user.this, home.class);
            startActivity(intent);
        });

        profleButton.setOnClickListener(v -> {
            Intent intent = new Intent(user.this, profile.class);
            startActivity(intent);
        });

        logoutButton.setOnClickListener(v -> logoutUser()); // Logout when clicked
    }

    private void logoutUser() {
        clearSearchHistory(); // Clear history on logout

        if (mAuth != null) {
            mAuth.signOut(); // Firebase Sign-Out
        }

        if (mGoogleSignInClient != null) {
            mGoogleSignInClient.signOut().addOnCompleteListener(this, task -> {
                Toast.makeText(user.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                redirectToLogin();
            });
        } else {
            redirectToLogin();
        }
    }

    private void clearSearchHistory() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("history"); // Remove stored history
        editor.apply();
    }

    private void redirectToLogin() {
        Intent intent = new Intent(user.this, Login.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
