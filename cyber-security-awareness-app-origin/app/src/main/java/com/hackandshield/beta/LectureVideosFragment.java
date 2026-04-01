package com.hackandshield.beta;

import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.util.Util;

import java.io.File;

public class LectureVideosFragment extends Fragment {

    private ExoPlayer player;
    private PlayerView playerView;
    private long playbackPosition = 0;
    private String lectureUrl;
    private VideoDatabaseHelper dbHelper;

    public LectureVideosFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_lecture_videos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        playerView = view.findViewById(R.id.playerView);
        ImageButton downloadButton = view.findViewById(R.id.btn_download);
        ImageButton backButton = view.findViewById(R.id.btn_back); // ⬅️ Back Button Reference

        // Handle Back Button Click
        backButton.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.main, new LectureListFragment()) // Navigate back to Lecture List
                    .addToBackStack(null) // Allows back navigation
                    .commit();
        });

        // Database Helper
        dbHelper = new VideoDatabaseHelper(getContext());

        // Retrieve the lecture URL
        lectureUrl = getArguments() != null ? getArguments().getString("lecture_url") : null;

        if (lectureUrl != null) {
            String localPath = dbHelper.getDownloadedVideoPath(lectureUrl);

            if (localPath != null && new File(localPath).exists()) {
                initializePlayer(localPath); // Play downloaded file
            } else {
                initializePlayer(lectureUrl);
            }
        } else {
            Toast.makeText(getContext(), "No video URL provided", Toast.LENGTH_SHORT).show();
        }

        if (savedInstanceState != null) {
            playbackPosition = savedInstanceState.getLong("playbackPosition", 0);
        }

        downloadButton.setOnClickListener(v -> downloadVideo(lectureUrl));
    }

    private void initializePlayer(String videoSource) {
        player = new ExoPlayer.Builder(getContext()).build();
        playerView.setPlayer(player);

        Uri uri = Uri.parse(videoSource);
        MediaItem mediaItem = MediaItem.fromUri(uri);
        player.setMediaItem(mediaItem);
        player.prepare();
    }

    private void downloadVideo(String videoUrl) {
        if (videoUrl == null) {
            Toast.makeText(getContext(), "Invalid video URL", Toast.LENGTH_SHORT).show();
            return;
        }

        String fileName = "lecture_" + System.currentTimeMillis() + ".mp4";
        File downloadDir = new File(getContext().getExternalFilesDir(Environment.DIRECTORY_MOVIES), "DownloadedVideos");
        if (!downloadDir.exists()) downloadDir.mkdirs();

        File file = new File(downloadDir, fileName);
        Uri destinationUri = Uri.fromFile(file);

        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(videoUrl))
                .setTitle("Downloading Video")
                .setDescription("Lecture is being downloaded")
                .setDestinationUri(destinationUri)
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);

        DownloadManager downloadManager = (DownloadManager) getContext().getSystemService(Context.DOWNLOAD_SERVICE);
        long downloadId = downloadManager.enqueue(request);

        new Thread(() -> {
            boolean downloading = true;
            while (downloading) {
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(downloadId);
                Cursor cursor = downloadManager.query(query);

                if (cursor != null && cursor.moveToFirst()) {
                    int status = cursor.getInt(cursor.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS));
                    if (status == DownloadManager.STATUS_SUCCESSFUL) {
                        dbHelper.insertVideo("Lecture Video", videoUrl, file.getAbsolutePath());
                        downloading = false;
                        getActivity().runOnUiThread(() ->
                                Toast.makeText(getContext(), "Download complete", Toast.LENGTH_SHORT).show()
                        );
                    }
                }
                if (cursor != null) cursor.close();
            }
        }).start();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        playbackPosition = player != null ? player.getCurrentPosition() : 0;
        outState.putLong("playbackPosition", playbackPosition);
    }

    @Override
    public void onPause() {
        super.onPause();
        if (player != null) {
            playbackPosition = player.getCurrentPosition();
            player.pause();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        if (player != null) {
            player.seekTo(playbackPosition);
            player.play();
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        releasePlayer();
    }

    private void releasePlayer() {
        if (player != null) {
            player.release();
            player = null;
        }
    }
}
