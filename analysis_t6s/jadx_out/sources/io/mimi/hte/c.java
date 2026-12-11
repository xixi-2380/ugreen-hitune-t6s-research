package io.mimi.hte;

import android.content.Context;
import android.media.AudioManager;
import androidx.fragment.app.M;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import org.json.JSONObject;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Function1 f31185b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f31184a = new c();
    public static final HTENativeWrapper c = new HTENativeWrapper();

    public static void a() {
        c.clearReports();
    }

    public static TestStatusType b() {
        f fVar = TestStatusType.Companion;
        int testStatus = c.getTestStatus();
        fVar.getClass();
        return f.a(testStatus);
    }

    public static double c() {
        return c.getSampleRate();
    }

    public static float d() {
        return c.getLoudnessLevel();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    public static AmbientLoudnessRating e() throws Exception {
        a aVar = AmbientLoudnessRating.Companion;
        int loudnessRating = c.getLoudnessRating();
        aVar.getClass();
        for (AmbientLoudnessRating ambientLoudnessRating : AmbientLoudnessRating.values()) {
            if (ambientLoudnessRating.getValue() == loudnessRating) {
                if (ambientLoudnessRating != null) {
                    return ambientLoudnessRating;
                }
                throw new Exception(B.b(loudnessRating, "Unknown AmbientLoudnessRating for: "));
            }
        }
        ambientLoudnessRating = null;
        if (ambientLoudnessRating != null) {
            return ambientLoudnessRating;
        }
        throw new Exception(B.b(loudnessRating, "Unknown AmbientLoudnessRating for: "));
    }

    public static JSONObject f() {
        return new JSONObject(c.getMeasurementsAsJsonString());
    }

    public static float g() {
        float progress = c.getProgress();
        return progress == HTENativeWrapper.INITIAL_PROGRESS_VALUE ? CropImageView.DEFAULT_ASPECT_RATIO : progress;
    }

    public static Pair h(Context context) {
        Object systemService = context.getSystemService("audio");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
        }
        AudioManager audioManager = (AudioManager) systemService;
        String[] strArr = {"android.media.property.OUTPUT_SAMPLE_RATE", "android.media.property.OUTPUT_FRAMES_PER_BUFFER"};
        ArrayList arrayList = new ArrayList(2);
        for (int i3 = 0; i3 < 2; i3++) {
            arrayList.add(Integer.valueOf(Integer.parseInt(audioManager.getProperty(strArr[i3]))));
        }
        return new Pair(arrayList.get(0), arrayList.get(1));
    }

    public static JSONObject i() {
        HTENativeWrapper hTENativeWrapper = c;
        String reports = hTENativeWrapper.getReports();
        if (reports == null || reports.length() == 0) {
            return null;
        }
        return new JSONObject(hTENativeWrapper.getReports());
    }

    public static String j() {
        return c.getVersion();
    }

    public static void k(c cVar, M m2, TestScriptType testScriptType, EarSideType earSideType) {
        cVar.getClass();
        h.g(testScriptType, "testScriptType");
        h.g(earSideType, "earSideType");
        Pair pairH = h(m2);
        int iIntValue = ((Number) pairH.component1()).intValue();
        int iIntValue2 = ((Number) pairH.component2()).intValue();
        HTENativeWrapper hTENativeWrapper = c;
        hTENativeWrapper.createEngine(iIntValue, iIntValue2);
        hTENativeWrapper.listener = f31184a;
        hTENativeWrapper.registerCallbackAsStatusChangedListener();
        if (hTENativeWrapper.init(earSideType.getValue(), 4000, testScriptType.getValue(), iIntValue)) {
            return;
        }
        throw new IllegalStateException(("HTE failed to initialize for " + testScriptType + '.').toString());
    }

    public static boolean l() {
        return c.isMonitoring();
    }

    public static void m() {
        c.reset();
    }

    public static void n(e mode) {
        h.g(mode, "mode");
        c.setInteractionMode(mode.rawValue());
    }

    public static void o(boolean z10) {
        c.setIsResponding(z10);
    }

    public static boolean p(Context context, Integer num) {
        Pair pairH = h(context);
        int iIntValue = ((Number) pairH.component1()).intValue();
        int iIntValue2 = ((Number) pairH.component2()).intValue();
        HTENativeWrapper hTENativeWrapper = c;
        boolean zCreateAmbientMonitor = hTENativeWrapper.createAmbientMonitor(iIntValue, iIntValue2);
        if (zCreateAmbientMonitor) {
            hTENativeWrapper.setRecordingDeviceId(num.intValue());
        }
        return zCreateAmbientMonitor;
    }

    public static void q() {
        c.shutdownEngine();
        f31185b = null;
    }

    public static boolean r() {
        return c.start();
    }

    public static boolean s() {
        return c.startMonitoring();
    }

    public static void t() {
        c.startRecording();
    }

    public static void u() {
        c.stop();
    }

    public static boolean v() {
        return c.stopMonitoring();
    }

    public static void w() {
        c.stopRecording();
    }

    public static void x() {
        c.tearDownAmbientMonitor();
    }
}
