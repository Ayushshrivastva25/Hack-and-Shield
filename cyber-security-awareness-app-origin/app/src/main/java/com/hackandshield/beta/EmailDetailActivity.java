package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;

public class EmailDetailActivity extends AppCompatActivity {

    private TextView senderName, emailSubject, emailBody, clueText, scoreText, questionText;
    private Button btnClickLink, btnReportPhishing, btnIgnoreMessage, btnNextEmail;

    private ArrayList<Email> emailList = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;
    private boolean emailAnswered = false;

    private DatabaseReference databaseReference;
    private FirebaseUser user;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email_detail);

        // Initialize views
        senderName = findViewById(R.id.senderName);
        emailSubject = findViewById(R.id.emailSubject);
        emailBody = findViewById(R.id.emailBody);
        clueText = findViewById(R.id.clueText);
        scoreText = findViewById(R.id.scoreText);
        questionText = findViewById(R.id.Question);

        btnClickLink = findViewById(R.id.btnClickLink);
        btnReportPhishing = findViewById(R.id.btnReportPhishing);
        btnIgnoreMessage = findViewById(R.id.btnIgnoreMessage);
        btnNextEmail = findViewById(R.id.btnNextEmail);

        // Disable buttons until data is loaded
        setButtonsEnabled(false);

        // Firebase init
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/");
        databaseReference = database.getReference("emailSamples");

        user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            userId = user.getUid();
        }

        loadEmailsFromFirebase();

        btnClickLink.setOnClickListener(v -> handleChoice("click"));
        btnReportPhishing.setOnClickListener(v -> handleChoice("report"));
        btnIgnoreMessage.setOnClickListener(v -> handleChoice("ignore"));

        btnNextEmail.setOnClickListener(v -> {
            if (!emailAnswered) {
                Toast.makeText(this, "Please make a choice first.", Toast.LENGTH_SHORT).show();
                return;
            }

            currentIndex++;

            if (currentIndex < emailList.size()) {
                displayEmail(emailList.get(currentIndex));
            } else {
                saveScoreToFirebase();
                Toast.makeText(this, "All emails done! Returning...", Toast.LENGTH_SHORT).show();
                finish(); // or startActivity(new Intent(...)) to go back to Home
            }
        });
    }

    private void loadEmailsFromFirebase() {
        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                emailList.clear();
                for (DataSnapshot emailSnap : snapshot.getChildren()) {
                    Email email = emailSnap.getValue(Email.class);
                    if (email != null) {
                        emailList.add(email);
                    }
                }

                if (!emailList.isEmpty()) {
                    currentIndex = 0;
                    displayEmail(emailList.get(currentIndex));
                    setButtonsEnabled(true);
                } else {
                    Toast.makeText(EmailDetailActivity.this, "No emails found.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(EmailDetailActivity.this, "Failed to load emails.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayEmail(Email email) {
        senderName.setText(email.getSender());
        emailSubject.setText(email.getSubject());
        emailBody.setText(email.getBody());
        clueText.setText("Clue: " + email.getClue());
        questionText.setText("What will be your action?");
        scoreText.setText("Score: " + score);
        emailAnswered = false;

        setButtonsEnabled(true);
        btnNextEmail.setEnabled(false);

        // If last email, change button text to "Submit"
        if (currentIndex == emailList.size() - 1) {
            btnNextEmail.setText("Submit");
        } else {
            btnNextEmail.setText("Next Email");
        }
    }

    private void handleChoice(String action) {
        if (emailAnswered) {
            Toast.makeText(this, "You've already made a choice.", Toast.LENGTH_SHORT).show();
            return;
        }

        Email currentEmail = emailList.get(currentIndex);
        //boolean isPhishing = currentEmail.isPhishing();
   String Action = currentEmail.getAction();
        Log.d("database Action", Action);
        Log.d("choice Action", action);
        boolean correct = false;
          if (action.equals(Action))
        {
            score += 10;
            Toast.makeText(this, "✅ Correct! +10 points", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "❌ Incorrect choice", Toast.LENGTH_SHORT).show();
        }

        scoreText.setText("Score: " + score);
        emailAnswered = true;
        setButtonsEnabled(false);
        btnNextEmail.setEnabled(true);
    }

    private void saveScoreToFirebase() {
        if (user != null) {
            DatabaseReference resultRef = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/")
                    .getReference("result2")
                    .child(userId)
                    .child("scenario1Score");

            resultRef.setValue(score).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Toast.makeText(this, "Score saved to Firebase.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Failed to save score.", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private void setButtonsEnabled(boolean enabled) {
        btnClickLink.setEnabled(enabled);
        btnReportPhishing.setEnabled(enabled);
        btnIgnoreMessage.setEnabled(enabled);
    }
}
