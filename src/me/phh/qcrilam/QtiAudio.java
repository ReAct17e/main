package me.phh.qcrilam;

import android.util.Log;

public class QtiAudio {
    private static final String TAG = "QcRilAm";

    public static void setup() {
        for (int n = 1; n <= 2; n++) {
            final String slot = "slot" + n;
            try {
                vendor.qti.hardware.radio.am.V1_0.IQcRilAudio s =
                    vendor.qti.hardware.radio.am.V1_0.IQcRilAudio.getService(slot);
                vendor.qti.hardware.radio.am.V1_0.IQcRilAudioCallback cb =
                    new vendor.qti.hardware.radio.am.V1_0.IQcRilAudioCallback.Stub() {
                        @Override
                        public int setParameters(String p) {
                            Log.d(TAG, slot + " params: " + p);
                            Bridge.setParams(p);
                            return 0;
                        }
                        @Override
                        public String getParameters(String keys) {
                            Log.d(TAG, slot + " getParams: " + keys);
                            return Bridge.getParams(keys);
                        }
                    };
                s.setCallback(cb);
                Log.i(TAG, "Callback registered on " + slot);
            } catch (Throwable t) {
                Log.e(TAG, slot + ": " + t);
            }
        }
    }
}
