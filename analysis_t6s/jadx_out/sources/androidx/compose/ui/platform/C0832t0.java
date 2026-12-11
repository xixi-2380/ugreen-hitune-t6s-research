package androidx.compose.ui.platform;

import android.view.MotionEvent;

/* JADX INFO: renamed from: androidx.compose.ui.platform.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0832t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0832t0 f12060a = new C0832t0();

    public final boolean a(MotionEvent motionEvent, int i3) {
        float rawX = motionEvent.getRawX(i3);
        if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
            return false;
        }
        float rawY = motionEvent.getRawY(i3);
        return (Float.isInfinite(rawY) || Float.isNaN(rawY)) ? false : true;
    }
}
