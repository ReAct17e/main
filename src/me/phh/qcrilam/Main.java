package me.phh.qcrilam;

import android.os.Looper;
import android.util.Log;

public class Main {
    private static final String TAG = "QcRilAm";

    public static void main(String[] args) {
        Log.i(TAG, "QcRilAm bridge starting (app_process)");
        try { Looper.prepare(); } catch (Exception e) { }

        new Thread(new Runnable() {
            public void run() {
                try { Looper.prepare(); } catch (Exception e) { }
                while (true) {
                    QtiAudio.registerAll();
                    QcRilAmLegacy.registerAll();
                    try { Thread.sleep(60000); } catch (InterruptedException e) { }
                }
            }
        }).start();

        while (true) {
            try { Thread.sleep(60000); } catch (InterruptedException e) { }
        }
    }
}
