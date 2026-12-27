package me.phh.qcrilam;

import android.util.Log;

// Этот класс регистрирует колбэк на старую ветку интерфейса vendor.qti.qcril.am@1.0.
// Если стаба vendor.qti.qcril.am-V1.0-java.jar в stubs/ нет — УДАЛИТЕ этот файл.
public class QcRilAmLegacy {
    private static final String TAG = "QcRilAm";

    public static void registerAll() {
        for (int n = 1; n <= 2; n++) {
            final String slot = "slot" + n;
            try {
                vendor.qti.qcril.am.V1_0.IQcRilAudio s =
                    vendor.qti.qcril.am.V1_0.IQcRilAudio.getService(slot);
                if (s == null) continue;
                vendor.qti.qcril.am.V1_0.IQcRilAudioCallback cb =
                    new vendor.qti.qcril.am.V1_0.IQcRilAudioCallback.Stub() {
                        @Override
                        public void setParameters(String p) {
                            Log.d(TAG, slot + " params (qcril.am): " + p);
                            Bridge.setParams(p);
                        }
                    };
                s.setCallback(cb);
                Log.i(TAG, "Callback registered on " + slot + " (qcril.am)");
            } catch (Exception e) {
                Log.e(TAG, slot + " (qcril.am): " + e);
            }
        }
    }
}
