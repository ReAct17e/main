package me.phh.qcrilam;

import android.util.Log;

public class QcRilAmLegacy {
    private static final String TAG = "QcRilAm";

    public static void setup() {
        for (int n = 1; n <= 2; n++) {
            final String slot = "slot" + n;
            try {
                vendor.qti.qcril.am.V1_0.IQcRilAudio s =
                    vendor.qti.qcril.am.V1_0.IQcRilAudio.getService(true);
                vendor.qti.qcril.am.V1_0.IQcRilAudioCallback cb =
                    new vendor.qti.qcril.am.V1_0.IQcRilAudioCallback.Stub() {
                        @Override
                        public int setParameters(String p) {
                            Log.d(TAG, slot + " params(legacy): " + p);
                            Bridge.setParams(p);
                            return 0;
                        }
                        @Override
                        public String getParameters(String keys) {
                            Log.d(TAG, slot + " getParams(legacy): " + keys);
                            return Bridge.getParams(keys);
                        }
                    };
                s.setCallback(cb);
                Log.i(TAG, "Callback registered on " + slot + " (legacy)");
            } catch (Exception e) {
                Log.e(TAG, slot + " (legacy): " + e);
            }
        }
    }
}
