package androidx.compose.ui.text;

import androidx.appcompat.widget.d1;
import androidx.compose.material3.AbstractC0581j;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.V;
import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B f12169d = new B(0, Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f12170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f12171b;
    public final r c;

    public B(v vVar, n nVar, r rVar) {
        this.f12170a = vVar;
        this.f12171b = nVar;
        this.c = rVar;
    }

    public static B a(B b10, long j, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.k kVar, long j3, long j9, androidx.compose.ui.text.style.g gVar, int i3) {
        androidx.compose.ui.text.style.m cVar;
        r rVar = AbstractC0581j.f10294a;
        long jB = (i3 & 1) != 0 ? b10.f12170a.f12443a.b() : j;
        long j10 = (i3 & 2) != 0 ? b10.f12170a.f12444b : j2;
        androidx.compose.ui.text.font.s sVar2 = (i3 & 4) != 0 ? b10.f12170a.c : sVar;
        v vVar = b10.f12170a;
        androidx.compose.ui.text.font.p pVar = vVar.f12445d;
        androidx.compose.ui.text.font.q qVar = vVar.f12446e;
        androidx.compose.ui.text.font.k kVar2 = (i3 & 32) != 0 ? vVar.f12447f : kVar;
        String str = vVar.f12448g;
        long j11 = (i3 & 128) != 0 ? vVar.f12449h : j3;
        androidx.compose.ui.text.style.a aVar = vVar.f12450i;
        androidx.compose.ui.text.style.n nVar = vVar.j;
        S.b bVar = vVar.k;
        long j12 = vVar.f12451l;
        androidx.compose.ui.text.style.i iVar = vVar.f12452m;
        V v3 = vVar.f12453n;
        G.f fVar = vVar.f12455p;
        int i10 = (i3 & 32768) != 0 ? b10.f12171b.f12362a : 3;
        n nVar2 = b10.f12171b;
        int i11 = nVar2.f12363b;
        long j13 = (i3 & 131072) != 0 ? nVar2.c : j9;
        androidx.compose.ui.text.style.o oVar = nVar2.f12364d;
        r rVar2 = (i3 & 524288) != 0 ? b10.c : rVar;
        androidx.compose.ui.text.style.g gVar2 = (i3 & 1048576) != 0 ? nVar2.f12366f : gVar;
        int i12 = nVar2.f12367g;
        int i13 = nVar2.f12368h;
        androidx.compose.ui.text.style.p pVar2 = nVar2.f12369i;
        if (C0737u.c(jB, vVar.f12443a.b())) {
            cVar = vVar.f12443a;
        } else {
            cVar = jB != C0737u.f11263f ? new androidx.compose.ui.text.style.c(jB) : androidx.compose.ui.text.style.l.f12418a;
        }
        return new B(new v(cVar, j10, sVar2, pVar, qVar, kVar2, str, j11, aVar, nVar, bVar, j12, iVar, v3, rVar2 != null ? rVar2.f12399a : null, fVar), new n(i10, i11, j13, oVar, rVar2 != null ? rVar2.f12400b : null, gVar2, i12, i13, pVar2), rVar2);
    }

    public static B e(B b10, long j, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.k kVar, long j3, androidx.compose.ui.text.style.i iVar, int i3, long j9, int i10) {
        long j10 = (i10 & 2) != 0 ? T.m.c : j2;
        androidx.compose.ui.text.font.s sVar2 = (i10 & 4) != 0 ? null : sVar;
        androidx.compose.ui.text.font.p pVar2 = (i10 & 8) != 0 ? null : pVar;
        androidx.compose.ui.text.font.k kVar2 = (i10 & 32) != 0 ? null : kVar;
        long j11 = (i10 & 128) != 0 ? T.m.c : j3;
        long j12 = C0737u.f11263f;
        androidx.compose.ui.text.style.i iVar2 = (i10 & 4096) != 0 ? null : iVar;
        int i11 = (32768 & i10) != 0 ? Integer.MIN_VALUE : i3;
        long j13 = (i10 & 131072) != 0 ? T.m.c : j9;
        v vVarA = w.a(b10.f12170a, j, null, Float.NaN, j10, sVar2, pVar2, null, kVar2, null, j11, null, null, null, j12, iVar2, null, null, null);
        n nVarA = o.a(b10.f12171b, i11, Integer.MIN_VALUE, j13, null, null, null, 0, Integer.MIN_VALUE, null);
        return (b10.f12170a == vVarA && b10.f12171b == nVarA) ? b10 : new B(vVarA, nVarA);
    }

    public final long b() {
        return this.f12170a.f12443a.b();
    }

    public final boolean c(B b10) {
        if (this != b10) {
            return kotlin.jvm.internal.h.b(this.f12171b, b10.f12171b) && this.f12170a.a(b10.f12170a);
        }
        return true;
    }

    public final B d(B b10) {
        return (b10 == null || b10.equals(f12169d)) ? this : new B(this.f12170a.c(b10.f12170a), this.f12171b.a(b10.f12171b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return kotlin.jvm.internal.h.b(this.f12170a, b10.f12170a) && kotlin.jvm.internal.h.b(this.f12171b, b10.f12171b) && kotlin.jvm.internal.h.b(this.c, b10.c);
    }

    public final int hashCode() {
        int iHashCode = (this.f12171b.hashCode() + (this.f12170a.hashCode() * 31)) * 31;
        r rVar = this.c;
        return iHashCode + (rVar != null ? rVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) C0737u.i(b()));
        sb2.append(", brush=");
        v vVar = this.f12170a;
        sb2.append(vVar.f12443a.d());
        sb2.append(", alpha=");
        sb2.append(vVar.f12443a.a());
        sb2.append(", fontSize=");
        sb2.append((Object) T.m.d(vVar.f12444b));
        sb2.append(", fontWeight=");
        sb2.append(vVar.c);
        sb2.append(", fontStyle=");
        sb2.append(vVar.f12445d);
        sb2.append(", fontSynthesis=");
        sb2.append(vVar.f12446e);
        sb2.append(", fontFamily=");
        sb2.append(vVar.f12447f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(vVar.f12448g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) T.m.d(vVar.f12449h));
        sb2.append(", baselineShift=");
        sb2.append(vVar.f12450i);
        sb2.append(", textGeometricTransform=");
        sb2.append(vVar.j);
        sb2.append(", localeList=");
        sb2.append(vVar.k);
        sb2.append(", background=");
        d1.B(sb2, ", textDecoration=", vVar.f12451l);
        sb2.append(vVar.f12452m);
        sb2.append(", shadow=");
        sb2.append(vVar.f12453n);
        sb2.append(", drawStyle=");
        sb2.append(vVar.f12455p);
        sb2.append(", textAlign=");
        n nVar = this.f12171b;
        sb2.append((Object) androidx.compose.ui.text.style.h.a(nVar.f12362a));
        sb2.append(", textDirection=");
        sb2.append((Object) androidx.compose.ui.text.style.j.a(nVar.f12363b));
        sb2.append(", lineHeight=");
        sb2.append((Object) T.m.d(nVar.c));
        sb2.append(", textIndent=");
        sb2.append(nVar.f12364d);
        sb2.append(", platformStyle=");
        sb2.append(this.c);
        sb2.append(", lineHeightStyle=");
        sb2.append(nVar.f12366f);
        sb2.append(", lineBreak=");
        sb2.append((Object) androidx.compose.ui.text.style.e.a(nVar.f12367g));
        sb2.append(", hyphens=");
        sb2.append((Object) androidx.compose.ui.text.style.d.a(nVar.f12368h));
        sb2.append(", textMotion=");
        sb2.append(nVar.f12369i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public B(v vVar, n nVar) {
        q qVar = vVar.f12454o;
        p pVar = nVar.f12365e;
        this(vVar, nVar, (qVar == null && pVar == null) ? null : new r(qVar, pVar));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public B(long j, int i3) {
        long j2 = (i3 & 1) != 0 ? C0737u.f11263f : j;
        long j3 = T.m.c;
        this(new v(j2, j3, (androidx.compose.ui.text.font.s) null, (androidx.compose.ui.text.font.p) null, (androidx.compose.ui.text.font.q) null, (androidx.compose.ui.text.font.k) null, (String) null, j3, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.n) null, (S.b) null, C0737u.f11263f, (androidx.compose.ui.text.style.i) null, (V) null, (q) null), new n(Integer.MIN_VALUE, Integer.MIN_VALUE, j3, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
