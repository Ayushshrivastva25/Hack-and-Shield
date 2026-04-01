package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ProfileActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private TextView tvUsername, tvEmail, tvGender, tvWork;
    private Button btnLogout;
    private FirebaseAuth auth;
    private DatabaseReference database;
    private TextView progressTextView, gradeTextView, aware;
    private int ScenarioPoint;
    private ImageView noBadge, silverBadge, goldBadge, diamondBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        fetchScenarioScore();
        // Initialize DrawerLayout and NavigationView
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_profile) {
                Toast.makeText(ProfileActivity.this, "You are in this page", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_quizzes) {
                startActivity(new Intent(ProfileActivity.this, QuizActivity.class));
            } else if (id == R.id.nav_news) {
                startActivity(new Intent(ProfileActivity.this, CyberSecurityActivity.class));
            } else if (id == R.id.nav_scenario) {
                startActivity(new Intent(ProfileActivity.this, ScenariosActivity.class));
            } else if (id == R.id.nav_lec) {
                startActivity(new Intent(ProfileActivity.this, LecturesActivity.class));
            } else if (id == R.id.nav_home) {
                startActivity(new Intent(ProfileActivity.this, HomeActivity.class));
            } else if (id == R.id.nav_game) {
                startActivity(new Intent(ProfileActivity.this, GameActivity.class));
            } else if (id == R.id.nav_abt) {
                startActivity(new Intent(ProfileActivity.this, AboutActivity.class));
            }
            drawerLayout.closeDrawers();
            return true;
        });

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference();

        tvUsername = findViewById(R.id.tv_username);
        tvEmail = findViewById(R.id.tv_email);
        tvGender = findViewById(R.id.tv_gender);
        tvWork = findViewById(R.id.tv_work);
        btnLogout = findViewById(R.id.btn_Logout);
        progressTextView = findViewById(R.id.prgs);
        gradeTextView = findViewById(R.id.grds);
        aware = findViewById(R.id.aware);

        noBadge = findViewById(R.id.no_badge);
        silverBadge = findViewById(R.id.silver);
        goldBadge = findViewById(R.id.gold);
        diamondBadge = findViewById(R.id.diamond);

        FirebaseUser user = auth.getCurrentUser();

        if (user != null) {
            tvEmail.setText("Email: " + user.getEmail());
            fetchUserDetails(user.getUid());
            fetchQuizResults();
        } else {
            Toast.makeText(this, "No user is logged in", Toast.LENGTH_SHORT).show();
        }

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(ProfileActivity.this, "Logging Out!", Toast.LENGTH_SHORT).show();
            auth.signOut();
            getSharedPreferences("UserPrefs", MODE_PRIVATE).edit().clear().apply();
            startActivity(new Intent(ProfileActivity.this, LoginActivity.class)
                    .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
            finish();
        });
    }

    private void fetchUserDetails(String uid) {
        database.child("users").child(uid).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                User userDetails = snapshot.getValue(User.class);
                if (userDetails != null) {
                    tvUsername.setText("Username: " + userDetails.getUsername());
                    tvGender.setText("Gender: " + userDetails.getGender());
                    tvWork.setText("Work: " + userDetails.getWork());
                } else {
                    Toast.makeText(ProfileActivity.this, "User details not found", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ProfileActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
    private int fetchScenarioScore() {
        DatabaseReference ref = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/")
                .getReference("result2")
                .child(FirebaseAuth.getInstance().getUid())
                .child("scenario1Score");

        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Integer scenarioScore = snapshot.getValue(Integer.class);
                if (scenarioScore != null) {
                    ScenarioPoint = scenarioScore;
                  //  TextView scenarioScoreText = findViewById(R.id.scenario_score); // your TextView
                 //   scenarioScoreText.setText("Scenario Score: " + scenarioScore);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("profile", "Error fetching scenario score: " + error.getMessage());
            }
        });
        return  ScenarioPoint;
    }

    private void fetchQuizResults() {
        DatabaseReference resultRef = FirebaseDatabase.getInstance(
                        "https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/")
                .getReference("Result").child(auth.getUid());

        resultRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                int totalScore = 0;
                int totalQuestions = 0;

                for (DataSnapshot topicSnapshot : snapshot.getChildren()) {
                    Integer score = topicSnapshot.child("score").getValue(Integer.class);
                    Integer numQuestions = topicSnapshot.child("numberOfQuestions").getValue(Integer.class);
                    if (score != null && numQuestions != null) {
                        totalScore += score;
                        totalQuestions += numQuestions;
                    }
                }

                progressTextView.setText("Total Points: " + totalScore);

                String grade = calculateGrade(totalScore, totalQuestions);
                gradeTextView.setText("Grade: " + grade);

                if (totalScore>=85) {
                    aware.setText("Awareness Level: PRO");
                    aware.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                } else if (totalScore>60|| totalScore<85) {
                    aware.setText("Awareness Level: Medium");
                    aware.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
                } else if (totalScore >40||totalScore<=60) {
                    aware.setText("Awareness Level: Beginner");
                    aware.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
                } else {
                    aware.setText("Awareness Level: NOOB");
                    aware.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                }

                showBadges(totalScore);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("profile", "Failed to fetch quiz results", error.toException());
            }
        });
    }

    private void showBadges(int totalScore) {
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        int badgescore = totalScore+ ScenarioPoint;
        String testinscor = Integer.toString(badgescore);


        noBadge.setVisibility(ImageView.GONE);
        silverBadge.setVisibility(ImageView.GONE);
        goldBadge.setVisibility(ImageView.GONE);
        diamondBadge.setVisibility(ImageView.GONE);

        if (badgescore <= 30) {
            noBadge.setVisibility(ImageView.VISIBLE);
            noBadge.startAnimation(fadeIn);
            Log.d("full score",testinscor );
        } else if (badgescore <= 60) {
            silverBadge.setVisibility(ImageView.VISIBLE);
            silverBadge.startAnimation(fadeIn);
        } else if (badgescore <= 85) {
            silverBadge.setVisibility(ImageView.VISIBLE);
            silverBadge.startAnimation(fadeIn);
            goldBadge.setVisibility(ImageView.VISIBLE);
            goldBadge.startAnimation(fadeIn);
        } else {
            silverBadge.setVisibility(ImageView.VISIBLE);
            silverBadge.startAnimation(fadeIn);
            goldBadge.setVisibility(ImageView.VISIBLE);
            goldBadge.startAnimation(fadeIn);
            diamondBadge.setVisibility(ImageView.VISIBLE);
            diamondBadge.startAnimation(fadeIn);
        }
    }

    private String calculateGrade(int score, int totalQuestions) {
        if (totalQuestions == 0) return "N/A";

        double percentage = ((double) score / totalQuestions) * 100;
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }
}
