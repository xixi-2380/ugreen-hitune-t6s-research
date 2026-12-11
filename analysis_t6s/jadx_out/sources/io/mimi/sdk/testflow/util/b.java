package io.mimi.sdk.testflow.util;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f32533a = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.util.AudioUtils$afr$2
        @Override // p051dc.a
        public final AudioFocusRequest invoke() {
            if (Build.VERSION.SDK_INT >= 26) {
                return new AudioFocusRequest.Builder(1).build();
            }
            throw new IllegalStateException("VERSION.SDK_INT < O");
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f32534b = kotlin.d.b(AudioUtils$fcl$2.INSTANCE);

    public static void a(TestFlowActivity testFlowActivity, boolean z10) {
        Object systemService = testFlowActivity.getSystemService("audio");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            Lazy lazy = f32533a;
            if (z10) {
                audioManager.requestAudioFocus((AudioFocusRequest) lazy.getValue());
                return;
            } else {
                audioManager.abandonAudioFocusRequest((AudioFocusRequest) lazy.getValue());
                return;
            }
        }
        Lazy lazy2 = f32534b;
        if (z10) {
            audioManager.requestAudioFocus((AudioManager.OnAudioFocusChangeListener) lazy2.getValue(), 3, 1);
        } else {
            audioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) lazy2.getValue());
        }
    }
}
