package com.hackandshield.beta;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class NotesActivity extends AppCompatActivity {

    private EditText noteInput;
    private Button addNoteButton;
    private RecyclerView recyclerView;

    private List<Note> notes = new ArrayList<>();
    private NoteAdapter adapter;
    private SharedPreferences prefs;
    private final String NOTES_KEY = "notes_list";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        noteInput = findViewById(R.id.noteInput);
        addNoteButton = findViewById(R.id.addNoteButton);
        recyclerView = findViewById(R.id.notesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        prefs = getSharedPreferences("notes_pref", MODE_PRIVATE);
        loadNotes();

        adapter = new NoteAdapter(this, notes, this::deleteNote);
        recyclerView.setAdapter(adapter);

        addNoteButton.setOnClickListener(v -> {
            String noteText = noteInput.getText().toString().trim();
            if (!noteText.isEmpty()) {
                notes.add(new Note(noteText));
                adapter.notifyItemInserted(notes.size() - 1);
                saveNotes();
                noteInput.setText("");
            }
        });
    }

    private void deleteNote(int position) {
        notes.remove(position);
        adapter.notifyItemRemoved(position);
        saveNotes();
    }

    private void loadNotes() {
        String json = prefs.getString(NOTES_KEY, null);
        if (json != null) {
            Type type = new TypeToken<List<Note>>() {}.getType();
            notes = new Gson().fromJson(json, type);
        }
    }

    private void saveNotes() {
        SharedPreferences.Editor editor = prefs.edit();
        String json = new Gson().toJson(notes);
        editor.putString(NOTES_KEY, json);
        editor.apply();
    }
}
