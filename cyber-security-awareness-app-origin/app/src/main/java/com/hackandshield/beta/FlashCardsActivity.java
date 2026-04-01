package com.hackandshield.beta;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.List;

public class FlashCardsActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private FlashCardAdapter adapter;
    private List<String> flashCardList;
    private TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flash_cards);

        viewPager = findViewById(R.id.viewPagerFlashCards);
        tabLayout = findViewById(R.id.tabLayoutIndicator);

        flashCardList = new ArrayList<>();
        loadFlashCards();

        adapter = new FlashCardAdapter(flashCardList);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {}).attach();
    }

    private void loadFlashCards() {
        flashCardList.add("Cybersecurity: Protect your data from cyber threats.");
        flashCardList.add("Phishing: Be cautious of suspicious emails and links.");
        flashCardList.add("Encryption: Secure your information using encryption techniques.");
        flashCardList.add("Passwords: Use strong and unique passwords for safety.");
        flashCardList.add("Malware: Avoid downloading files from untrusted sources.");
    }
}

