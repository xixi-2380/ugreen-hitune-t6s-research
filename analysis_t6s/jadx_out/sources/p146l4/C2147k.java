package p146l4;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.g0;
import com.google.android.exoplayer2.h0;
import com.google.android.exoplayer2.i0;
import p157m4.b;

/* JADX INFO: renamed from: l4.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2147k extends i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f35589b;

    public C2147k(C c) {
        this.f35589b = c;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int b(Object obj) {
        return obj == C2146j.f35587e ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final g0 f(int i3, g0 g0Var, boolean z10) {
        Integer num = z10 ? 0 : null;
        Object obj = z10 ? C2146j.f35587e : null;
        b bVar = b.c;
        g0Var.getClass();
        b bVar2 = b.c;
        g0Var.f20796a = num;
        g0Var.f20797b = obj;
        g0Var.c = 0;
        g0Var.f20798d = -9223372036854775807L;
        g0Var.f20799e = 0L;
        g0Var.f20801g = bVar2;
        g0Var.f20800f = true;
        return g0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int h() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.i0
    public final Object l(int i3) {
        return C2146j.f35587e;
    }

    @Override // com.google.android.exoplayer2.i0
    public final h0 m(int i3, h0 h0Var, long j) {
        Object obj = h0.f20810p;
        h0Var.b(this.f35589b, false, true, null, 0L, -9223372036854775807L);
        h0Var.k = true;
        return h0Var;
    }

    @Override // com.google.android.exoplayer2.i0
    public final int n() {
        return 1;
    }
}
