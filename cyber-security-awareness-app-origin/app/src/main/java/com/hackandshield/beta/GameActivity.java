package com.hackandshield.beta;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Sample list of games
        List<String> gameList = Arrays.asList("Decode the Word", "Trivia Challenge", "Puzzle Mania");

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        GameAdapter adapter = new GameAdapter(gameList, game -> {
            // Handle item clicks
            switch (game) {
                case "Decode the Word":
                    startActivity(new Intent(GameActivity.this, DecodeTheWordActivity.class));
                    break;
                case "Trivia Challenge":
                    //startActivity(new Intent(GameActivity.this, TriviaChallengeActivity.class));
                    Toast.makeText(this, "Coming Soon!", Toast.LENGTH_SHORT).show();
                    break;
                default:
                    Toast.makeText(this, "Coming Soon!", Toast.LENGTH_SHORT).show();
                    break;
            }
        });

        recyclerView.setAdapter(adapter);
    }
}
