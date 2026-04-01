package com.hackandshield.beta;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class FlashCardAdapter extends RecyclerView.Adapter<FlashCardAdapter.FlashCardViewHolder> {
    private List<String> flashCards;

    public FlashCardAdapter(List<String> flashCards) {
        this.flashCards = flashCards;
    }

    @NonNull
    @Override
    public FlashCardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_flash_card, parent, false);
        return new FlashCardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FlashCardViewHolder holder, int position) {
        holder.textView.setText(flashCards.get(position));
    }

    @Override
    public int getItemCount() {
        return flashCards.size();
    }

    public static class FlashCardViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public FlashCardViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.textFlashCard);
        }
    }
}
