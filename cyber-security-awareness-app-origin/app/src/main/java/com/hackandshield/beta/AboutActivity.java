package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class AboutActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private TextView aboutAppText, aboutDevText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Toolbar setup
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

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_profile) {
                    startActivity(new Intent(AboutActivity.this, ProfileActivity.class));
                } else if (id == R.id.nav_quizzes) {
                    startActivity(new Intent(AboutActivity.this, QuizActivity.class));
                } else if (id == R.id.nav_news) {
                    startActivity(new Intent(AboutActivity.this, CyberSecurityActivity.class));
                } else if (id == R.id.nav_scenario) {
                    startActivity(new Intent(AboutActivity.this, ScenariosActivity.class));
                } else if (id == R.id.nav_lec) {
                    startActivity(new Intent(AboutActivity.this, LecturesActivity.class));
                } else if (id == R.id.nav_home) {
                    startActivity(new Intent(AboutActivity.this, HomeActivity.class));
                } else if (id == R.id.nav_game) {
                    startActivity(new Intent(AboutActivity.this, GameActivity.class));
                } else if (id == R.id.nav_abt) {
                    Toast.makeText(AboutActivity.this, "You are in this page", Toast.LENGTH_SHORT).show();
                }
                drawerLayout.closeDrawers();
                return true;
            }
        });

        // TextViews
        aboutAppText = findViewById(R.id.about_app_text);
        aboutDevText = findViewById(R.id.about_dev_text);

        // Set about info
        aboutAppText.setText("Hack & Shield is a Cybersecurity Awareness app that educates users on online threats through quizzes, real-life scenarios, lectures, and games.");
        aboutDevText.setText("Developed by:\n1. Ankit - Android Developer\n2. Ayush - Backend & Firebase\n3. Abhishek - UI/UX & Content\nGuided by ~ prof Krupali Gosai");
    }
}
