package com.meooo27.shakastreaming;

import android.app.Activity;

import android.app.Instrumentation;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Collection;

@RunWith(Parameterized.class)
public class StreamingParameterizedTest {

    @Parameterized.Parameters(name = "{index}: play({0})")
    public static Collection<String> data() throws Exception {
        return FileUtils.loadUrlsFromTestAssets();
    }

    private final String url;

    public StreamingParameterizedTest(String url) {
        this.url = url;
    }

    @Test
    public void testPlayback() {
        ShakaMediaItem item = new ShakaMediaItem(url);
        Intent intent = new Intent(
                ApplicationProvider.getApplicationContext(),
                ShakaStreamingActivity.class
        );
        intent.putExtra("SHAKA_ITEM", item);

        try (ActivityScenario<ShakaStreamingActivity> scenario =
                     ActivityScenario.launchActivityForResult(intent)) {

            Instrumentation.ActivityResult result = scenario.getResult();

            Assert.assertEquals(
                    "Playback failed for: " + url,
                    Activity.RESULT_OK,
                    result.getResultCode()
            );

            ShakaMediaItem resultItem =
                    (ShakaMediaItem) result.getResultData().getSerializableExtra("SHAKA_ITEM");

            Assert.assertNotNull("Result item is null for: " + url, resultItem);
            Assert.assertEquals(
                    "Play item failed: " + url,
                    ShakaMediaItem.ShakaResult.PASSED,
                    resultItem.result
            );
        }
    }
}
