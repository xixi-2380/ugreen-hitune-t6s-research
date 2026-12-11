package androidx.compose.material3;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.ui.graphics.C0737u;

/* JADX INFO: renamed from: androidx.compose.material3.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0618q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10411b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10414f;

    public C0618q1(long j, long j2, long j3, long j9, long j10, long j11) {
        this.f10410a = j;
        this.f10411b = j2;
        this.c = j3;
        this.f10412d = j9;
        this.f10413e = j10;
        this.f10414f = j11;
    }

    public final InterfaceC0662b0 a(boolean z10, boolean z11, C0691n c0691n) {
        long j;
        c0691n.U(1175394478);
        if (z10) {
            j = !z11 ? this.f10410a : this.f10413e;
        } else {
            j = this.c;
        }
        InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(j), c0691n);
        c0691n.q(false);
        return interfaceC0662b0N;
    }

    public final InterfaceC0662b0 b(boolean z10, boolean z11, C0691n c0691n) {
        long j;
        c0691n.U(1340854054);
        if (z10) {
            j = !z11 ? this.f10411b : this.f10414f;
        } else {
            j = this.f10412d;
        }
        InterfaceC0662b0 interfaceC0662b0N = C0663c.N(new C0737u(j), c0691n);
        c0691n.q(false);
        return interfaceC0662b0N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0618q1)) {
            return false;
        }
        C0618q1 c0618q1 = (C0618q1) obj;
        return C0737u.c(this.f10410a, c0618q1.f10410a) && C0737u.c(this.f10411b, c0618q1.f10411b) && C0737u.c(this.c, c0618q1.c) && C0737u.c(this.f10412d, c0618q1.f10412d) && C0737u.c(this.f10413e, c0618q1.f10413e) && C0737u.c(this.f10414f, c0618q1.f10414f);
    }

    public final int hashCode() {
        int i3 = C0737u.f11264g;
        return Long.hashCode(this.f10414f) + androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(androidx.appcompat.widget.d1.d(Long.hashCode(this.f10410a) * 31, 31, this.f10411b), 31, this.c), 31, this.f10412d), 31, this.f10413e);
    }
}
