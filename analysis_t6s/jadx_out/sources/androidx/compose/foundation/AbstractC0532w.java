package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;

/* JADX INFO: renamed from: androidx.compose.foundation.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0532w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9719a = 30;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.ui.p f9720b;
    public static final androidx.compose.ui.p c;

    static {
        C0531v c0531v = new C0531v(0);
        androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
        f9720b = androidx.compose.ui.draw.f.b(mVar, c0531v);
        c = androidx.compose.ui.draw.f.b(mVar, new C0531v(1));
    }

    public static final androidx.compose.ui.p a(androidx.compose.ui.p pVar, Orientation orientation) {
        return pVar.f0(orientation == Orientation.Vertical ? c : f9720b);
    }
}
