package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Arrays;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private static final String TAG = "HomeActivity";
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private TextView welcomeTextView;
    private RecyclerView recyclerView;
    private exploreAdapter adapter;
    private ImageButton btnResult, btnProfile, btnFlashcard, btnNotes;
    private FirebaseAuth auth;
    private DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        Log.d(TAG, "HomeActivity started");

        // Initialize Firebase authentication and database reference
        auth = FirebaseAuth.getInstance();
        FirebaseUser user = auth.getCurrentUser();
        database = FirebaseDatabase.getInstance("https://hackandshieldbeta-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference();

        if (user == null) {
            Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "User authentication failed, redirecting to login.");
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // Initialize UI elements
        welcomeTextView = findViewById(R.id.tv_welcome);
        recyclerView = findViewById(R.id.recyclerView);
        btnResult = findViewById(R.id.btnResult);
        btnProfile = findViewById(R.id.btnProfile);
        btnFlashcard = findViewById(R.id.btnFlashcard);
        btnNotes = findViewById(R.id.btnNotes);

        // Retrieve email from intent and set it in FetchedData
        String email = getIntent().getStringExtra("email");
        FetchedData.EMAIL = email;

        // Fetch user details from Firebase
        database.child("users").child(user.getUid()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                User userDetails = snapshot.getValue(User.class);
                if (userDetails != null) {
                    welcomeTextView.setText("Welcome!" + userDetails.getUsername());
                } else {
                    Toast.makeText(HomeActivity.this, "User details not found", Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "User details not found in database.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(HomeActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e(TAG, "Database error: " + error.getMessage());
            }
        });

        // Setup RecyclerView
        setupRecyclerView();

        // Setup Navigation Drawer
        setupNavigationDrawer();

        // Set Click Listeners for Buttons
        setupButtonListeners(email);
    }

    private void setupRecyclerView() {
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        List<String> videoUrls = Arrays.asList(
                "https://www.youtube.com/embed/ppgnQgRhyfM?si=0yByzt1s5u8GHEue",
                "https://www.youtube.com/embed/FagsLxRZlBo?si=SIE4DZeTdEIGwbQL",
                "https://www.youtube.com/embed/hTH18oFobeo?si=YuaJ2CWWB9F1HHw8"
        );

        adapter = new exploreAdapter(videoUrls);
        recyclerView.setAdapter(adapter);
    }

    private void setupNavigationDrawer() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            handleNavigationItemClick(item);
            return true;
        });
    }

    private void handleNavigationItemClick(MenuItem item) {
        int id = item.getItemId();
        Intent intent = null;

        if (id == R.id.nav_profile) {
            intent = new Intent(HomeActivity.this, ProfileActivity.class);
        } else if (id == R.id.nav_quizzes) {
            intent = new Intent(HomeActivity.this, QuizActivity.class);
        } else if (id == R.id.nav_news) {
            intent = new Intent(HomeActivity.this, CyberSecurityActivity.class);
        } else if (id == R.id.nav_scenario) {
            intent = new Intent(HomeActivity.this, ScenariosActivity.class);
        } else if (id == R.id.nav_lec) {
            intent = new Intent(HomeActivity.this, LecturesActivity.class);
        } else if (id == R.id.nav_game) {
            intent = new Intent(HomeActivity.this, GameActivity.class);
        }
        else if (id == R.id.nav_abt) {
            intent = new Intent(HomeActivity.this, AboutActivity.class);
        }


        if (intent != null) {
            startActivity(intent);
        }
        drawerLayout.closeDrawers();
    }

    private void setupButtonListeners(String email) {
        btnProfile.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, ProfileActivity.class)));

        btnFlashcard.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, FlashCardsActivity.class)));

        btnResult.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, QuizResultActivity.class);
            intent.putExtra("email", email);
            startActivity(intent);
        });

        btnNotes.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, NotesActivity.class));
        });
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(navigationView)) {
            drawerLayout.closeDrawers();
        } else {
            super.onBackPressed();
        }
    }
}
