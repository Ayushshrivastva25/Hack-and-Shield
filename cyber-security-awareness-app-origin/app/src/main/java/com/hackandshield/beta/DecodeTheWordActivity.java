package com.hackandshield.beta;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DecodeTheWordActivity extends AppCompatActivity {

    private String correctWord;
    private TextView tvScrambledWord, tvResult;
    private EditText etUserInput;
    private Button btnSubmit, btnNewWord;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_decode_the_word);

        // Initialize views
        tvScrambledWord = findViewById(R.id.tvScrambledWord);
        etUserInput = findViewById(R.id.etUserInput);
        tvResult = findViewById(R.id.tvResult);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnNewWord = findViewById(R.id.btnNewWord);

        // Load a new scrambled word
        loadNewWord();

        // Submit button click listener
        btnSubmit.setOnClickListener(view -> {
            String userAnswer = etUserInput.getText().toString().trim();
            if (userAnswer.isEmpty()) {
                tvResult.setText("Please enter a guess!");
                return;
            }

            if (WordScramble.checkAnswer(userAnswer, correctWord)) {
                tvResult.setText("Correct! 🎉");
            } else {
                tvResult.setText("Wrong! Try again. 😔");
            }
        });

        // New Word button click listener
        btnNewWord.setOnClickListener(view -> loadNewWord());
    }

    /**
     * Loads a new scrambled word and updates the UI.
     */
    private void loadNewWord() {
        String[] wordPair = WordScramble.getScrambledWord();
        correctWord = wordPair[1]; // Get the original word
        tvScrambledWord.setText(wordPair[0]); // Display the scrambled word
        tvResult.setText(""); // Clear result message
        etUserInput.setText(""); // Clear input field
    }
}
