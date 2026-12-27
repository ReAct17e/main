package me.phh.qcrilam;

import android.media.AudioSystem;
import android.util.Log;

public class Bridge {
    private static String last = "";

    public static void setParams(String p) {
        try {
            last = p;
            AudioSystem.setParameters(p);
        } catch (Throwable t) {
            Log.e("QcRilAm", "setParameters failed", t);
        }
    }

    public static String getParams(String keys) {
        try {
            return AudioSystem.getParameters(keys);
        } catch (Throwable t) {
            Log.e("QcRilAm", "getParameters failed", t);
            return "";
        }
    }
}
