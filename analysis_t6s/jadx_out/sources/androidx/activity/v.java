package androidx.activity;

import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends u {
    @Override // androidx.activity.t, F0.a
    public void i(Window window) {
        kotlin.jvm.internal.h.g(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
