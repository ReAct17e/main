package me.phh.qcrilam;

import android.os.SystemClock;
import android.util.Log;

public class Main {
    private static final String TAG = "QcRilAm";

    public static void main(String[] args) {
        Log.i(TAG, "bridge starting");
        new Thread(new Runnable() {
            @Override
            public void run() {
                int attempt = 0;
                while (true) {
                    attempt++;
                    try {
                        QtiAudio.setup();
                        try {
                            QcRilAmLegacy.setup();
                        } catch (Throwable t) {
                            Log.i(TAG, "legacy branch skipped: " + t);
                        }
                    } catch (Throwable t) {
                        Log.e(TAG, "setup attempt " + attempt + ": " + t);
                    }
                    // ждём: rild может подняться позже нас
                    SystemClock.sleep(10000);
                }
            }
        }).start();
        // не даём процессу умереть
        while (true) {
            try { Thread.sleep(3600000); } catch (InterruptedException e) { }
        }
    }
}
