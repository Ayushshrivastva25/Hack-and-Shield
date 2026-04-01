package com.hackandshield.beta;

import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class QuizResultActivity extends AppCompatActivity {

    private TableLayout tableLayout;
    private DatabaseReference databaseReference;
    private String email;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        email = getIntent().getStringExtra("email");
        if (email == null) {
            email = FetchedData.EMAIL;
        }

        tableLayout = findViewById(R.id.resultTable);
        fetchQuizResults();
    }

    private void fetchQuizResults() {
        auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        if (user != null) {
            String userKey = user.getUid();
            databaseReference = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/")
                    .getReference("Result").child(userKey);
        }

        if (databaseReference == null) {
            Toast.makeText(this, "Database reference is null.", Toast.LENGTH_SHORT).show();
            return;
        }

        databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                tableLayout.removeAllViews();
                addTableHeader();

                for (DataSnapshot topicSnapshot : snapshot.getChildren()) {
                    String quizName = topicSnapshot.getKey();

                    Long scoreObj = topicSnapshot.child("score").getValue(Long.class);
                    Long totalQuestionsObj = topicSnapshot.child("numberOfQuestions").getValue(Long.class);

                    // Debug log
                    Log.d("QuizResultDebug", "Quiz: " + quizName +
                            ", Score: " + scoreObj + ", Questions: " + totalQuestionsObj);

                    if (scoreObj != null && totalQuestionsObj != null && totalQuestionsObj != 0) {
                        long score = scoreObj;
                        long totalQuestions = totalQuestionsObj;

                        String grade = calculateGrade(score, totalQuestions);
                        addTableRow(quizName, totalQuestions, score, grade);
                    } else {
                        addTableRow(quizName, 0, 0, "N/A");
                        Toast.makeText(QuizResultActivity.this,
                                "Missing or invalid data for quiz: " + quizName,
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(QuizResultActivity.this, "Failed to load quiz results.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void addTableHeader() {
        TableRow headerRow = new TableRow(this);
        String[] headers = {"Quiz Name", "Questions", "Marks", "Grade"};

        for (String header : headers) {
            TextView textView = new TextView(this);
            textView.setText(header);
            textView.setPadding(10, 10, 10, 10);
            textView.setTypeface(null, Typeface.BOLD);
            headerRow.addView(textView);
        }

        tableLayout.addView(headerRow);
    }

    private void addTableRow(String quizName, long totalQuestions, long score, String grade) {
        TableRow row = new TableRow(this);

        String[] rowData = {
                quizName != null ? quizName : "Unknown",
                String.valueOf(totalQuestions),
                String.valueOf(score),
                grade
        };

        for (String data : rowData) {
            TextView textView = new TextView(this);
            textView.setText(data);
            textView.setPadding(10, 10, 10, 10);
            row.addView(textView);
        }

        tableLayout.addView(row);
    }

    private String calculateGrade(long score, long totalQuestions) {
        double percentage = (score * 100.0) / totalQuestions;
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }
}
