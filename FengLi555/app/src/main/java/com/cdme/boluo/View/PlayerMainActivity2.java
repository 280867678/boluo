package com.cdme.boluo.View;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.MyDefaultHttpDataSource;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.EventLogger;

public class PlayerMainActivity2 extends AppCompatActivity {
    ExoPlayer exoPlayer;
    PlayerView playerView;
    private boolean playWhenReady;
    private int currentWindow;
    private long playbackPosition;
    String playerUrl;//
    String name;//
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_main2);

        playerUrl =  getIntent().getStringExtra("playerUrl");
        name =  getIntent().getStringExtra("name");
        playerView = findViewById(R.id.video_view);
        exoPlayer = new ExoPlayer.Builder(getApplication()).build();
        playerView.setPlayer(exoPlayer);


        DataSource.Factory m=new MyDefaultHttpDataSource.Factory();
        HlsMediaSource hlsMediaSource =
                new HlsMediaSource.Factory(m)
                        .createMediaSource(MediaItem.fromUri(playerUrl));
        exoPlayer.setMediaSource(hlsMediaSource);
        exoPlayer.addAnalyticsListener(new EventLogger(/* trackSelector= */ null));
        exoPlayer.prepare();
        exoPlayer.play();
    }
}