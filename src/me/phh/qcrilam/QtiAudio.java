package me.phh.qcrilam;

import android.util.Log;

public class QtiAudio {
    private static final String TAG = "QcRilAm";

    // Возвращает true, если на обоих слотах колбэк успешно зарегистрирован
    public static boolean registerAll() {
        boolean all = true;
        for (int n = 1; n <= 2; n++) {
            final String slot = "slot" + n;
            try {
                vendor.qti.hardware.radio.am.V1_0.IQcRilAudio s =
                    vendor.qti.hardware.radio.am.V1_0.IQcRilAudio.getService(slot);
                if (s == null) { all = false; continue; }
                vendor.qti.hardware.radio.am.V1_0.IQcRilAudioCallback cb =
                    new vendor.qti.hardware.radio.am.V1_0.IQcRilAudioCallback.Stub() {
                        @Override
                        public void setParameters(String p) {
                            Log.d(TAG, slot + " params: " + p);
                            Bridge.setParams(p);
                        }
                    };
                s.setCallback(cb);
                Log.i(TAG, "Callback registered on " + slot + " (radio.am)");
            } catch (Exception e) {
                Log.e(TAG, slot + " (radio.am): " + e);
                all = false;
            }
        }
        return all;
    }
}
