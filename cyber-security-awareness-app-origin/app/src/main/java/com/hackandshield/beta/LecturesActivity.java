package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class LecturesActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lectures);

        // Apply window insets to handle UI overlaps properly
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Load LectureListFragment on first creation
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.main, new LectureListFragment())
                    .commit();
        }

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize DrawerLayout and NavigationView
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);

        // Setup Drawer Toggle
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Handle Navigation Item Clicks
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();

                if (id == R.id.nav_profile) {
                    startActivity(new Intent(LecturesActivity.this, ProfileActivity.class));
                } else if (id == R.id.nav_quizzes) {
                    startActivity(new Intent(LecturesActivity.this, QuizActivity.class));
                } else if (id == R.id.nav_news) {
                    startActivity(new Intent(LecturesActivity.this, CyberSecurityActivity.class));
                } else if (id == R.id.nav_scenario) {
                    startActivity(new Intent(LecturesActivity.this, ScenariosActivity.class));
                } else if (id == R.id.nav_lec) {
                    // Reload the LectureListFragment instead of just showing a toast
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.main, new LectureListFragment())
                            .commit();
                    Toast.makeText(LecturesActivity.this, "You are in this page", Toast.LENGTH_SHORT).show();
                } else if (id == R.id.nav_home) {
                    startActivity(new Intent(LecturesActivity.this, HomeActivity.class));
                } else if (id == R.id.nav_game) {
                    startActivity(new Intent(LecturesActivity.this, GameActivity.class));
                }
                else if (id == R.id.nav_abt) {
                    startActivity(new Intent(LecturesActivity.this, AboutActivity.class));
                }

                // Close drawer after selection
                drawerLayout.closeDrawers();
                return true;
            }
        });
    }
}
