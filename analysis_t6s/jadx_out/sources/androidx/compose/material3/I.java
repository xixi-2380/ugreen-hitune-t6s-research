package androidx.compose.material3;

import androidx.compose.material3.tokens.ColorSchemeKeyTokens;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.graphics.C0737u;
import p285y.AbstractC2202q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.foundation.layout.W f9898b;
    public static final float c = 58;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f9899d = 40;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f9900e;

    static {
        float f10 = 24;
        float f11 = 8;
        f9897a = new androidx.compose.foundation.layout.W(f10, f11, f10, f11);
        float f12 = 12;
        f9898b = new androidx.compose.foundation.layout.W(f12, f11, f12, f11);
        ColorSchemeKeyTokens colorSchemeKeyTokens = AbstractC2202q.f38998a;
        f9900e = f11;
    }

    public static H a(C0562f0 c0562f0) {
        H h10 = c0562f0.f10169O;
        if (h10 != null) {
            return h10;
        }
        long j = C0737u.f11262e;
        H h11 = new H(j, AbstractC0572h0.c(c0562f0, p285y.b0.c), j, C0737u.b(0.38f, AbstractC0572h0.c(c0562f0, p285y.b0.f38751b)));
        c0562f0.f10169O = h11;
        return h11;
    }

    public static H b(long j, long j2, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1402274782);
        long j3 = (i3 & 1) != 0 ? C0737u.f11263f : j;
        long j9 = C0737u.f11263f;
        H hA = a((C0562f0) c0691n.k(AbstractC0572h0.f10251a));
        if (j3 == j9) {
            j3 = hA.f9887a;
        }
        long j10 = j3;
        long j11 = j2 != j9 ? j2 : hA.f9888b;
        long j12 = j9 != j9 ? j9 : hA.c;
        if (j9 == j9) {
            j9 = hA.f9889d;
        }
        H h10 = new H(j10, j11, j12, j9);
        c0691n.q(false);
        return h10;
    }
}
