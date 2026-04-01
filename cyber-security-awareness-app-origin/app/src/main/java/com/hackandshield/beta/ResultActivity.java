package com.hackandshield.beta;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView scoreTextView, reviewTextView;
    private TextView topicTextView, quesnmbrTextView;
    private Button  donebutton;
 private static    String email= FetchedData.EMAIL;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Initialize TextViews
        scoreTextView = findViewById(R.id.scoreTextView);
        topicTextView = findViewById(R.id.topicTextView);
        quesnmbrTextView = findViewById(R.id.quesnmbrTextView); // This was missing
        reviewTextView = findViewById(R.id.reviewTextView);

        // Get score and topic from intent
        int score = FetchedData.SCORE;
        int totalQuestions = FetchedData.NUMBEROFQUESTION;
        String topic = FetchedData.TOPIC;

        // Display score and topic
        scoreTextView.setText("Score: " + score + "/" + totalQuestions);
        topicTextView.setText("Topic: " + topic);
        quesnmbrTextView.setText("Number OF Questions: " + totalQuestions);

        ProgressBar progressBar = findViewById(R.id.progressBar2);
        int progressValue=0;
     try {
         progressValue = (score * 100) / totalQuestions;
         progressBar.setProgress(progressValue);
     }
        catch (Exception e){
            Log.e("Exception", "divde by zero",e );

        }


        // Change color based on progress value
        if(progressValue < 30){
            progressBar.getProgressDrawable().setColorFilter(Color.RED, PorterDuff.Mode.SRC_IN);
            reviewTextView.setText("Try To Improve Your Result!");
            reviewTextView.setTextColor(Color.RED);
        }
      else  if (progressValue < 60) {
            progressBar.getProgressDrawable().setColorFilter(Color.RED, PorterDuff.Mode.SRC_IN);
            reviewTextView.setText("Average");
            reviewTextView.setTextColor(Color.YELLOW);
        } else if (progressValue < 80) {
            progressBar.getProgressDrawable().setColorFilter(Color.YELLOW, PorterDuff.Mode.SRC_IN);
            reviewTextView.setText("Good Job!");
            reviewTextView.setTextColor(Color.GREEN);
        } else {
            progressBar.getProgressDrawable().setColorFilter(Color.GREEN, PorterDuff.Mode.SRC_IN);
            reviewTextView.setText("Excellent Job!");
            reviewTextView.setTextColor(Color.GREEN);

      }
      donebutton = findViewById(R.id.donebutton);
      donebutton.setOnClickListener(v -> {
          Intent intent =new Intent(ResultActivity.this, HomeActivity.class);
          intent.putExtra("email" , email);
          startActivity(intent);

      });
    }
    }

