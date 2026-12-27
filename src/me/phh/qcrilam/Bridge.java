package me.phh.qcrilam;

import android.util.Log;

public class Bridge {
    private static final String TAG = "QcRilAm";

    public static void setParams(String p) {
        try {
            Class<?> as = Class.forName("android.media.AudioSystem");
            as.getMethod("setParameters", String.class).invoke(null, p);
            Log.d(TAG, "forwarded: " + p);
        } catch (Exception e) {
            Log.e(TAG, "setParameters failed", e);
        }
    }
}
