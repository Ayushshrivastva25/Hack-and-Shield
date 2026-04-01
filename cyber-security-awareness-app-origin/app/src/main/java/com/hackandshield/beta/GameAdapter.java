package com.hackandshield.beta;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GameAdapter extends RecyclerView.Adapter<GameAdapter.GameViewHolder> {

    private final List<String> gameList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(String game);
    }

    public GameAdapter(List<String> gameList, OnItemClickListener listener) {
        this.gameList = gameList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.game_item, parent, false); // Updated here
        return new GameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GameViewHolder holder, int position) {
        String gameTitle = gameList.get(position);
        holder.tvGameTitle.setText(gameTitle);

        holder.cardView.setOnClickListener(v -> listener.onItemClick(gameTitle));
    }

    @Override
    public int getItemCount() {
        return gameList.size();
    }

    public static class GameViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvGameTitle;
        private final CardView cardView;

        public GameViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGameTitle = itemView.findViewById(R.id.tvGameTitle);
            cardView = (CardView) itemView;
        }
    }
}
