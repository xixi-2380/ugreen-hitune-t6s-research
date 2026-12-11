package androidx.core.view;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v0 f12802a;

    public w0(int i3, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f12802a = new u0(s0.b(i3, interpolator, j));
        } else {
            this.f12802a = new r0(i3, interpolator, j);
        }
    }
}
