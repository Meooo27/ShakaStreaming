package com.meooo27.shakastreaming;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

public class ShakaStreamingActivity extends Activity {

    private ExoPlayer player;
    private ShakaMediaItem shakaItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        PlayerView playerView = new PlayerView(this);
        setContentView(playerView);

        player = new ExoPlayer.Builder(this).build();
        playerView.setPlayer(player);

        shakaItem = (ShakaMediaItem) getIntent().getSerializableExtra("SHAKA_ITEM");

        if (shakaItem == null) {
            returnResult(Activity.RESULT_CANCELED, "FAIL: URL NULL");
            return;
        }

        player.setMediaItem(shakaItem.toMediaItem());

        player.addListener(new Player.Listener() {
            @Override
            public void onPlaybackStateChanged(int state) {
                if (state == Player.STATE_ENDED) {
                    shakaItem.result = ShakaMediaItem.ShakaResult.PASSED;
                    returnResult(Activity.RESULT_OK, "PASS");
                }
            }

            @Override
            public void onPlayerError(PlaybackException error) {
                Log.e("hieu.ta", "Error: " + error);
                shakaItem.result = ShakaMediaItem.ShakaResult.FAILED;
                returnResult(Activity.RESULT_CANCELED, "FAIL: " + error.getMessage());
            }
        });

        player.prepare();
        player.play();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (player != null) player.release();
    }

    private void returnResult(int code, String message) {
        Intent data = new Intent();
        data.putExtra("RESULT", message);
        data.putExtra("SHAKA_ITEM", shakaItem);
        setResult(code, data);
        finish();
    }
}
