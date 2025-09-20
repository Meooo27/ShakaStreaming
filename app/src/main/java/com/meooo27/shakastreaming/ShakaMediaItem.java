package com.meooo27.shakastreaming;

import com.google.android.exoplayer2.MediaItem;

import java.io.Serializable;

public class ShakaMediaItem implements Serializable {
    public String url;
    public ShakaResult result = ShakaResult.UNSELECTED;

    public enum ShakaResult {
        UNSELECTED,
        PASSED,
        FAILED,
        ASSUMPTION_FAILURE
    }

    public ShakaMediaItem(String url) {
        this.url = url;
    }

    public MediaItem toMediaItem() {
        return MediaItem.fromUri(url);
    }
}
