package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<String> itemList;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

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
                    startActivity(new Intent(QuizActivity.this, ProfileActivity.class));
                } else if (id == R.id.nav_quizzes) {
                    startActivity(new Intent(QuizActivity.this, QuizActivity.class));
                } else if (id == R.id.nav_news) {
                    startActivity(new Intent(QuizActivity.this, CyberSecurityActivity.class));
                }
                else if (id == R.id.nav_scenario) {

                    startActivity(new Intent(QuizActivity.this, ScenariosActivity.class));
                }
                else if (id == R.id.nav_lec) {

                    startActivity(new Intent(QuizActivity.this, LecturesActivity.class));
                }
                else if (id == R.id.nav_home) {

                    startActivity(new Intent(QuizActivity.this, HomeActivity.class));
                }
                else if (id == R.id.nav_game) {

                    startActivity(new Intent(QuizActivity.this, GameActivity.class));
                }
                else if (id == R.id.nav_abt) {

                    startActivity(new Intent(QuizActivity.this, AboutActivity.class));
                }
                drawerLayout.closeDrawers();
                return true;
            }
        });

        recyclerView = findViewById(R.id.recyclerView);

        itemList = new ArrayList<>();
        itemList.add("Basic Of Cyber Security");
        itemList.add("Cyber Attacks");
        itemList.add("Risk Management");
        itemList.add("Network Security");
        itemList.add("Operating System Security");

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new RecyclerView.Adapter<ItemViewHolder>() {

            @NonNull
            @Override
            public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_question, parent, false);
                return new ItemViewHolder(view);
            }

            @Override
            public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
                String item = itemList.get(position);
                holder.itemTextView.setText(item);

                holder.itemButton.setTag(position); // Set tag as position

                holder.itemButton.setOnClickListener(v -> {
                    int pos = (int) v.getTag(); // Get position from tag
                    switch (pos) {
                        case 0:
                            handleBasicOfCyberSecurityClick();
                            break;
                        case 1:
                            handleCyberAttacksClick();
                            break;
                        case 2:
                            handleRiskManagementClick();
                            break;
                        case 3:
                            handleNetworkSecurityClick();
                            break;
                        case 4:
                            handleOperatingSystemSecurityClick();
                            break;
                    }
                });
            }

            @Override
            public int getItemCount() {
                return itemList.size();
            }
        });
    }

    private void handleBasicOfCyberSecurityClick() {
        FetchedData.TOPIC = "BasicOfCyberSecurity";

        String email = getIntent().getStringExtra("email");

        Intent intent = new Intent(this, QesActivity.class);
        intent.putExtra("email", email);
        startActivity(intent);

        Log.d("quizbutton", "handleBasicOfCyberSecurityClick: Called NewQuizActivity");
    }

    private void handleCyberAttacksClick() {
        // Handle Cyber Attacks button click
    }

    private void handleRiskManagementClick() {
        // Handle Risk Management button click
    }

    private void handleNetworkSecurityClick() {
        // Handle Network Security button click
    }

    private void handleOperatingSystemSecurityClick() {
        // Handle Operating System Security button click
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView itemTextView;
        Button itemButton;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            itemTextView = itemView.findViewById(R.id.itemTextView);
            itemButton = itemView.findViewById(R.id.itemButton);
        }
    }
}
