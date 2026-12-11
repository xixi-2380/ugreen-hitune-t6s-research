package io.mimi.hte;

import kotlin.jvm.functions.Function1;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
final class HTENativeWrapper {
    static float INITIAL_PROGRESS_VALUE;
    d listener;

    static {
        System.loadLibrary("hte-native-lib");
        INITIAL_PROGRESS_VALUE = -1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    public void callbackEngineStatus(int i3) throws Exception {
        d dVar = this.listener;
        if (dVar != null) {
            ((c) dVar).getClass();
            EngineStatusType.Companion.getClass();
            for (EngineStatusType engineStatusType : EngineStatusType.values()) {
                if (engineStatusType.getValue() == i3) {
                    if (engineStatusType != null) {
                        throw new Exception(B.b(i3, "Unknown EngineStatusType for: "));
                    }
                }
            }
            engineStatusType = null;
            if (engineStatusType != null) {
                throw new Exception(B.b(i3, "Unknown EngineStatusType for: "));
            }
        }
    }

    public void callbackTestStatus(int i3) throws Exception {
        if (this.listener != null) {
            TestStatusType.Companion.getClass();
            TestStatusType testStatusTypeA = f.a(i3);
            Function1 function1 = c.f31185b;
            if (function1 != null) {
                function1.invoke(testStatusTypeA);
            }
        }
    }

    public native void clearReports();

    public native boolean createAmbientMonitor(int i3, int i10);

    public native void createEngine(int i3, int i10);

    public native float getAverageDbSpl();

    public native float getAverageRmsDb();

    public native float getCurrentRmsDb();

    public native float getLoudnessLevel();

    public native int getLoudnessRating();

    public native String getMeasurementsAsJsonString();

    public native float getProgress();

    public native String getReports();

    public native double getSampleRate();

    public native int getTestStatus();

    public native String getVersion();

    public native boolean init(int i3, double d10, int i10, int i11);

    public native boolean isMonitoring();

    public native void registerCallbackAsStatusChangedListener();

    public native void reset();

    public native void setInteractionMode(int i3);

    public native void setIsResponding(boolean z10);

    public native void setMicSensitivityOffset(float f10);

    public native void setRecordingDeviceId(int i3);

    public native void shutdownEngine();

    public native boolean start();

    public native boolean startMonitoring();

    public native void startRecording();

    public native void stop();

    public native boolean stopMonitoring();

    public native void stopRecording();

    public native void tearDownAmbientMonitor();
}
