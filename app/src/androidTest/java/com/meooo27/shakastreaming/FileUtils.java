package com.meooo27.shakastreaming;

import android.content.Context;
import android.util.Log;

import androidx.test.platform.app.InstrumentationRegistry;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {
    private static final String TAG = "FileUtils";

    private static String readStream(InputStream is) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buf = new byte[4096];
        int r;
        while ((r = is.read(buf)) != -1) {
            baos.write(buf, 0, r);
        }
        return baos.toString("UTF-8");
    }

    public static List<String> loadUrlsFromTestAssets() throws Exception {
        Context testContext = InstrumentationRegistry.getInstrumentation().getContext();
        Log.d(TAG, "Test package: " + testContext.getPackageName());
        String[] list = testContext.getAssets().list("");
        Log.d(TAG, "Assets in test apk: " + java.util.Arrays.toString(list));

        try (InputStream is = testContext.getAssets().open("test_content.json")) {
            String json = readStream(is);
            JSONArray arr = new JSONObject(json).getJSONArray("contents");
            List<String> urls = new ArrayList<>();
            for (int i = 0; i < arr.length(); i++) {
                urls.add(arr.getString(i));
            }
            return urls;
        }
    }
}
