package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f11130a = new S();

    public final RenderEffect a(Q q3, float f10, float f11, int i3) {
        return q3 == null ? RenderEffect.createBlurEffect(f10, f11, C.r(i3)) : RenderEffect.createBlurEffect(f10, f11, q3.a(), C.r(i3));
    }

    public final RenderEffect b(Q q3, long j) {
        return q3 == null ? RenderEffect.createOffsetEffect(F.c.d(j), F.c.e(j)) : RenderEffect.createOffsetEffect(F.c.d(j), F.c.e(j), q3.a());
    }
}
