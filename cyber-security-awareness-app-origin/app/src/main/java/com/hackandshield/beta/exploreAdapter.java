package com.hackandshield.beta;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class exploreAdapter extends RecyclerView.Adapter<exploreAdapter.LectureViewHolder> {

    private List<String> videoUrls;

    public exploreAdapter(List<String> videoUrls) {
        this.videoUrls = videoUrls;
    }

    @NonNull
    @Override
    public LectureViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_explore, parent, false);
        return new LectureViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LectureViewHolder holder, int position) {
        holder.loadVideo(videoUrls.get(position));
    }

    @Override
    public int getItemCount() {
        return videoUrls.size();
    }

    static class LectureViewHolder extends RecyclerView.ViewHolder {
        WebView webView;

        public LectureViewHolder(@NonNull View itemView) {
            super(itemView);
            webView = itemView.findViewById(R.id.webView);
            WebSettings webSettings = webView.getSettings();
            webSettings.setJavaScriptEnabled(true);
            webView.setWebViewClient(new WebViewClient());
        }

        public void loadVideo(String videoUrl) {
            String iframe = "<html><body style='margin:0;padding:0;'><iframe width='100%' height='100%' src='" +
                    videoUrl + "' frameborder='0' allowfullscreen></iframe></body></html>";
            webView.loadData(iframe, "text/html", "utf-8");
        }
    }
}
