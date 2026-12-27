package me.phh.qcrilam;

import android.util.Log;

public class Bridge {
    private static String last = "";

    public static void setParams(String p) {
        try {
            last = p;
            Class<?> as = Class.forName("android.media.AudioSystem");
            as.getMethod("setParameters", String.class).invoke(null, p);
        } catch (Throwable t) {
            Log.e("QcRilAm", "setParameters failed", t);
        }
    }

    public static String getParams(String keys) {
        try {
            Class<?> as = Class.forName("android.media.AudioSystem");
            return (String) as.getMethod("getParameters", String.class).invoke(null, keys);
        } catch (Throwable t) {
            Log.e("QcRilAm", "getParameters failed", t);
            return "";
        }
    }
}
