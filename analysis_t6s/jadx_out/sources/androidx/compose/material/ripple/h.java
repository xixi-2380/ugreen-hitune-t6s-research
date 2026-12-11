package androidx.compose.material.ripple;

import androidx.compose.ui.node.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9756a = 10;

    public static final float a(D d10, boolean z10, long j) {
        float fC = F.c.c(p000a.a.b(F.f.d(j), F.f.b(j))) / 2.0f;
        return z10 ? d10.k0(f9756a) + fC : fC;
    }
}
