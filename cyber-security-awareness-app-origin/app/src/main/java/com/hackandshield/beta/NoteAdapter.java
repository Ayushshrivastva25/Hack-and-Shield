package com.hackandshield.beta;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {
    private final Context context;
    private final List<Note> noteList;
    private final OnNoteDeleteListener deleteListener;

    public interface OnNoteDeleteListener {
        void onNoteDelete(int position);
    }

    public NoteAdapter(Context context, List<Note> noteList, OnNoteDeleteListener listener) {
        this.context = context;
        this.noteList = noteList;
        this.deleteListener = listener;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.note_item, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = noteList.get(position);
        holder.noteText.setText(note.text);

        holder.deleteBtn.setOnClickListener(v -> deleteListener.onNoteDelete(position));
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    public static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView noteText;
        ImageButton deleteBtn;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            noteText = itemView.findViewById(R.id.noteText);
            deleteBtn = itemView.findViewById(R.id.deleteBtn);
        }
    }
}
