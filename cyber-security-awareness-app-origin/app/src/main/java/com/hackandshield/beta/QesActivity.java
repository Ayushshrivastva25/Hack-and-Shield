package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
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

import java.util.ArrayList;
import java.util.List;

public class QesActivity extends AppCompatActivity {

    private static final String TAG = "QesActivity";
    private FirebaseAuth auth;
    private List<Question> questionList = new ArrayList<>();
    private int currentQuestionIndex = 0;
    private int score = 0;
    private   String email = FetchedData.EMAIL;
    private TextView questionText, Scored, topicTextview;
    private RadioGroup optionsGroup;
    private RadioButton option1, option2, option3, option4;
    private Button btnNext, btnSubmit, btnViewResult;
    private  String UID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qes);
        //  String email = getIntent().getStringExtra("email");
        // Initialize UI elements
        questionText = findViewById(R.id.questionText);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        btnNext = findViewById(R.id.btnNext);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnViewResult = findViewById(R.id.btnViewResult);
        topicTextview=findViewById(R.id.topicTextView);


        fetchQuestions();

        // Next button click listener
        btnNext.setOnClickListener(v -> {
            if (validateAnswer()) {
                currentQuestionIndex++;
                if (currentQuestionIndex < questionList.size()) {
                    loadQuestion();
                } else {
                    // If we reach the end, disable the Next button and show Submit
                    btnNext.setVisibility(View.GONE);
                    btnSubmit.setVisibility(View.VISIBLE);
                    Toast.makeText(this, "You've reached the last question!", Toast.LENGTH_SHORT).show();
                    Log.d(TAG, "FetchedData.EMAIL: " + FetchedData.EMAIL);
                }
            }
        });
        // Submit button click listener
        btnSubmit.setOnClickListener(v -> {
            saveResultToFirebase();
            btnSubmit.setVisibility(View.GONE);
            btnViewResult.setVisibility(View.VISIBLE);
            Toast.makeText(QesActivity.this, "Quiz Completed! Your Score: " + score + "/" + questionList.size(), Toast.LENGTH_LONG).show();
        });

        // View Result button click listener
        btnViewResult.setOnClickListener(v -> {

            Intent intent = new Intent(this, ResultActivity.class);
            Log.d("ViewResult", "calling Result ACtivtity");
            intent.putExtra("email", email);
            startActivity(intent);
        });
    }

    private void fetchQuestions() {
        String topic = FetchedData.TOPIC;  // Ensure the topic is set
        topicTextview.setText("Topic:"+topic);
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/");
        DatabaseReference databaseReference = database.getReference("quizzes");

        databaseReference.orderByChild("topic").equalTo(topic).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                questionList.clear();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Question question = snapshot.getValue(Question.class);
                    if (question != null) {
                        questionList.add(question);
                    }
                }
                if (!questionList.isEmpty()) {
                    loadQuestion();
                } else {
                    Toast.makeText(QesActivity.this, "No questions available for this topic.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Toast.makeText(QesActivity.this, "Failed to load questions.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadQuestion() {
        if (currentQuestionIndex >= 0 && currentQuestionIndex < questionList.size()) {
            Question currentQuestion = questionList.get(currentQuestionIndex);
            questionText.setText(currentQuestion.getQuestion());
            option1.setText(currentQuestion.getOption1());
            option2.setText(currentQuestion.getOption2());
            option3.setText(currentQuestion.getOption3());
            option4.setText(currentQuestion.getOption4());
            optionsGroup.clearCheck();
        } else {
            Log.e(TAG, "Index out of bounds: " + currentQuestionIndex + ", Total Questions: " + questionList.size());
            Toast.makeText(this, "No more questions available.", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateAnswer() {
        // Check if any option is selected
        int selectedId = optionsGroup.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(QesActivity.this, "Please select an answer.", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Ensure currentQuestionIndex is valid
        if (currentQuestionIndex < 0 || currentQuestionIndex >= questionList.size()) {
            Log.e("ValidateAnswer", "Index out of bounds: " + currentQuestionIndex + ", Total Questions: " + questionList.size());
            Toast.makeText(QesActivity.this, "Invalid question index.", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Get the selected option and validate the answer
        RadioButton selectedOption = findViewById(selectedId);
        String selectedAnswer = selectedOption.getText().toString();
        Question currentQuestion = questionList.get(currentQuestionIndex);

        // Check if the selected answer is correct
        if (selectedAnswer.equals(currentQuestion.getCorrectAnswer())) {
            score++;
        }
        return true;
    }

    private void saveResultToFirebase() {
        auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();

        UID= auth.getUid();
        if(user!=null){
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/");
        DatabaseReference databaseReference = database.getReference("Result");

        String userKey =  UID;
               // email.replace(".", "_"); // Replace '.' with '_' for Firebase compatibility
        String topic = FetchedData.TOPIC;

        // Save results under the user's topic node
        DatabaseReference userTopicRef = databaseReference.child(userKey).child(topic);
        userTopicRef.child("score").setValue(score);
        FetchedData.SCORE = score;
        FetchedData.NUMBEROFQUESTION = questionList.size();
        userTopicRef.child("numberOfQuestions").setValue(questionList.size())
                .addOnSuccessListener(aVoid -> Log.d(TAG, "Result saved successfully"))
                .addOnFailureListener(e -> Log.e(TAG, "Failed to save result", e));

    }
        else{
            Log.e("saveresultmethod", "usernotfound");
        }
    }

}