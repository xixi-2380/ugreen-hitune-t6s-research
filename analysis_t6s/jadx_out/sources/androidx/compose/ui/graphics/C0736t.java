package androidx.compose.ui.graphics;

import android.graphics.Canvas;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0736t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0736t f11259a = new C0736t();

    public final void a(Canvas canvas, boolean z10) {
        if (z10) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
