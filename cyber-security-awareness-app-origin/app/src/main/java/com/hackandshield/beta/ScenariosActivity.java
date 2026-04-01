package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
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

import org.w3c.dom.Document;

public class ScenariosActivity extends AppCompatActivity {
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
  private Button emailphising , passwordstrength;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
       setContentView(R.layout.activity_scenarios);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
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
                    startActivity(new Intent(ScenariosActivity.this, ProfileActivity.class));
                } else if (id == R.id.nav_quizzes) {
                    startActivity(new Intent(ScenariosActivity.this, QuizActivity.class));
                } else if (id == R.id.nav_news) {

                     startActivity(new Intent(ScenariosActivity.this, CyberSecurityActivity.class));

                }else if (id == R.id.nav_scenario) {
                    Toast.makeText(ScenariosActivity.this, "You are in this page", Toast.LENGTH_SHORT).show();

                }else if (id == R.id.nav_lec) {
                    startActivity(new Intent(ScenariosActivity.this, LecturesActivity.class));

                }
                else if (id == R.id.nav_game) {
                    startActivity(new Intent(ScenariosActivity.this, GameActivity.class));

                }
                else if (id == R.id.nav_home) {
                    startActivity(new Intent(ScenariosActivity.this, HomeActivity.class));

                }
                else if (id == R.id.nav_abt) {
                    startActivity(new Intent(ScenariosActivity.this, AboutActivity.class));

                }
                drawerLayout.closeDrawers();
                return true;
            }
        });
         emailphising= findViewById(R.id.emailphising);
         emailphising.setOnClickListener(v->{
             startActivity(new Intent(ScenariosActivity.this, EmailDetailActivity.class));
         });
       passwordstrength = findViewById(R.id.paswordStrength);
       passwordstrength.setOnClickListener(v->{
         //  Toast.makeText(ScenariosActivity.this, "passwordbutton is clicked", Toast.LENGTH_SHORT).show();
           startActivity(new Intent(ScenariosActivity.this, PasswordStrengthChecker.class));
       });
    }
}