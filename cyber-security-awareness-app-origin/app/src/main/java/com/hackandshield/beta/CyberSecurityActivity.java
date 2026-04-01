package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class CyberSecurityActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_cyber_security);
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
                    startActivity(new Intent(CyberSecurityActivity.this, ProfileActivity.class));
                } else if (id == R.id.nav_quizzes) {
                    startActivity(new Intent(CyberSecurityActivity.this, QuizActivity.class));
                } else if (id == R.id.nav_news) {
                    Toast.makeText(CyberSecurityActivity.this, "You are in this page", Toast.LENGTH_SHORT).show();
                   // startActivity(new Intent(CyberSecurityActivity.this, CyberSecurityActivity.class));

                } else if (id == R.id.nav_scenario) {

                    startActivity(new Intent(CyberSecurityActivity.this, ScenariosActivity.class));
                }
                else if (id == R.id.nav_lec) {

                    startActivity(new Intent(CyberSecurityActivity.this, LecturesActivity.class));
                }
                else if (id == R.id.nav_home) {

                    startActivity(new Intent(CyberSecurityActivity.this, HomeActivity.class));
                }
                else if (id == R.id.nav_game) {

                    startActivity(new Intent(CyberSecurityActivity.this, GameActivity.class));
                }
                else if (id == R.id.nav_abt) {

                    startActivity(new Intent(CyberSecurityActivity.this, AboutActivity.class));
                }
                drawerLayout.closeDrawers();
                return true;
            }
        });


        WebView webView = findViewById(R.id.webView);
        webView.setWebViewClient(new WebViewClient());
        webView.getSettings().setJavaScriptEnabled(true);

        webView.loadUrl("https://thehackernews.com/"); // Loads cybersecurity news website
    }
}
