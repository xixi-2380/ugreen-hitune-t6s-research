package androidx.compose.material3;

import androidx.compose.animation.core.C0373a;
import androidx.compose.animation.core.C0380h;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9990b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9993f;

    public Q(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f9989a = f10;
        this.f9990b = f11;
        this.c = f12;
        this.f9991d = f13;
        this.f9992e = f14;
        this.f9993f = f15;
    }

    public final androidx.compose.runtime.Q0 a(boolean z10, androidx.compose.foundation.interaction.m mVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0373a c0373a;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1763481333);
        c0691n.U(-1409178619);
        float f10 = this.f9989a;
        androidx.compose.runtime.T t3 = C0681i.f10754a;
        if (mVar == null) {
            c0691n.U(-1409178567);
            Object objJ = c0691n.J();
            if (objJ == t3) {
                objJ = C0663c.J(new T.e(f10), androidx.compose.runtime.T.f10671f);
                c0691n.d0(objJ);
            }
            InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
            androidx.appcompat.widget.d1.z(c0691n, false, false, false);
            return interfaceC0662b0;
        }
        c0691n.q(false);
        c0691n.U(-1421890746);
        c0691n.U(-748208142);
        Object objJ2 = c0691n.J();
        if (objJ2 == t3) {
            objJ2 = new androidx.compose.runtime.snapshots.p();
            c0691n.d0(objJ2);
        }
        androidx.compose.runtime.snapshots.p pVar = (androidx.compose.runtime.snapshots.p) objJ2;
        c0691n.q(false);
        c0691n.U(-748208053);
        boolean z11 = true;
        boolean z12 = (((i3 & 112) ^ 48) > 32 && c0691n.f(mVar)) || (i3 & 48) == 32;
        Object objJ3 = c0691n.J();
        if (z12 || objJ3 == t3) {
            objJ3 = new CardElevation$animateElevation$1$1(mVar, pVar, null);
            c0691n.d0(objJ3);
        }
        c0691n.q(false);
        C0663c.e(c0691n, mVar, (Function2) objJ3);
        androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) kotlin.collections.s.M0(pVar);
        if (!z10) {
            f10 = this.f9993f;
        } else if (kVar instanceof androidx.compose.foundation.interaction.p) {
            f10 = this.f9990b;
        } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
            f10 = this.f9991d;
        } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
            f10 = this.c;
        } else if (kVar instanceof androidx.compose.foundation.interaction.b) {
            f10 = this.f9992e;
        }
        c0691n.U(-748206009);
        Object objJ4 = c0691n.J();
        if (objJ4 == t3) {
            objJ4 = new C0373a(new T.e(f10), androidx.compose.animation.core.b0.c, null, 12);
            c0691n.d0(objJ4);
        }
        C0373a c0373a2 = (C0373a) objJ4;
        c0691n.q(false);
        T.e eVar = new T.e(f10);
        c0691n.U(-748205925);
        boolean zH = c0691n.h(c0373a2) | c0691n.c(f10) | ((((i3 & 14) ^ 6) > 4 && c0691n.g(z10)) || (i3 & 6) == 4);
        if ((((i3 & 896) ^ 384) <= 256 || !c0691n.f(this)) && (i3 & 384) != 256) {
            z11 = false;
        }
        boolean zH2 = zH | z11 | c0691n.h(kVar);
        Object objJ5 = c0691n.J();
        if (zH2 || objJ5 == t3) {
            c0373a = c0373a2;
            CardElevation$animateElevation$2$1 cardElevation$animateElevation$2$1 = new CardElevation$animateElevation$2$1(c0373a, f10, z10, this, kVar, null);
            c0691n.d0(cardElevation$animateElevation$2$1);
            objJ5 = cardElevation$animateElevation$2$1;
        } else {
            c0373a = c0373a2;
        }
        c0691n.q(false);
        C0663c.e(c0691n, eVar, (Function2) objJ5);
        C0380h c0380h = c0373a.c;
        c0691n.q(false);
        c0691n.q(false);
        return c0380h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Q)) {
            return false;
        }
        Q q3 = (Q) obj;
        return T.e.a(this.f9989a, q3.f9989a) && T.e.a(this.f9990b, q3.f9990b) && T.e.a(this.c, q3.c) && T.e.a(this.f9991d, q3.f9991d) && T.e.a(this.f9993f, q3.f9993f);
    }

    public final int hashCode() {
        return Float.hashCode(this.f9993f) + androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(androidx.appcompat.widget.d1.b(Float.hashCode(this.f9989a) * 31, this.f9990b, 31), this.c, 31), this.f9991d, 31);
    }
}
