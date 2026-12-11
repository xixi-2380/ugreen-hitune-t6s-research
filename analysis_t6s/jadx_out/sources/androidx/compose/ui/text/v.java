package androidx.compose.ui.text;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.V;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.style.m f12443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12444b;
    public final androidx.compose.ui.text.font.s c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.text.font.p f12445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.text.font.q f12446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.text.font.k f12447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f12449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.ui.text.style.a f12450i;
    public final androidx.compose.ui.text.style.n j;
    public final S.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f12451l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.compose.ui.text.style.i f12452m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final V f12453n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f12454o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final G.f f12455p;

    public v(androidx.compose.ui.text.style.m mVar, long j, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.k kVar, String str, long j2, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, S.b bVar, long j3, androidx.compose.ui.text.style.i iVar, V v3, q qVar2, G.f fVar) {
        this.f12443a = mVar;
        this.f12444b = j;
        this.c = sVar;
        this.f12445d = pVar;
        this.f12446e = qVar;
        this.f12447f = kVar;
        this.f12448g = str;
        this.f12449h = j2;
        this.f12450i = aVar;
        this.j = nVar;
        this.k = bVar;
        this.f12451l = j3;
        this.f12452m = iVar;
        this.f12453n = v3;
        this.f12454o = qVar2;
        this.f12455p = fVar;
    }

    public final boolean a(v vVar) {
        if (this == vVar) {
            return true;
        }
        return T.m.a(this.f12444b, vVar.f12444b) && kotlin.jvm.internal.h.b(this.c, vVar.c) && kotlin.jvm.internal.h.b(this.f12445d, vVar.f12445d) && kotlin.jvm.internal.h.b(this.f12446e, vVar.f12446e) && kotlin.jvm.internal.h.b(this.f12447f, vVar.f12447f) && kotlin.jvm.internal.h.b(this.f12448g, vVar.f12448g) && T.m.a(this.f12449h, vVar.f12449h) && kotlin.jvm.internal.h.b(this.f12450i, vVar.f12450i) && kotlin.jvm.internal.h.b(this.j, vVar.j) && kotlin.jvm.internal.h.b(this.k, vVar.k) && C0737u.c(this.f12451l, vVar.f12451l) && kotlin.jvm.internal.h.b(this.f12454o, vVar.f12454o);
    }

    public final boolean b(v vVar) {
        return kotlin.jvm.internal.h.b(this.f12443a, vVar.f12443a) && kotlin.jvm.internal.h.b(this.f12452m, vVar.f12452m) && kotlin.jvm.internal.h.b(this.f12453n, vVar.f12453n) && kotlin.jvm.internal.h.b(this.f12455p, vVar.f12455p);
    }

    public final v c(v vVar) {
        if (vVar == null) {
            return this;
        }
        androidx.compose.ui.text.style.m mVar = vVar.f12443a;
        return w.a(this, mVar.b(), mVar.d(), mVar.a(), vVar.f12444b, vVar.c, vVar.f12445d, vVar.f12446e, vVar.f12447f, vVar.f12448g, vVar.f12449h, vVar.f12450i, vVar.j, vVar.k, vVar.f12451l, vVar.f12452m, vVar.f12453n, vVar.f12454o, vVar.f12455p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return a(vVar) && b(vVar);
    }

    public final int hashCode() {
        androidx.compose.ui.text.style.m mVar = this.f12443a;
        long jB = mVar.b();
        int i3 = C0737u.f11264g;
        int iHashCode = Long.hashCode(jB) * 31;
        AbstractC0734q abstractC0734qD = mVar.d();
        int iHashCode2 = (Float.hashCode(mVar.a()) + ((iHashCode + (abstractC0734qD != null ? abstractC0734qD.hashCode() : 0)) * 31)) * 31;
        T.n[] nVarArr = T.m.f4798b;
        int iD = d1.d(iHashCode2, 31, this.f12444b);
        androidx.compose.ui.text.font.s sVar = this.c;
        int i10 = (iD + (sVar != null ? sVar.f12268a : 0)) * 31;
        androidx.compose.ui.text.font.p pVar = this.f12445d;
        int iHashCode3 = (i10 + (pVar != null ? Integer.hashCode(pVar.f12263a) : 0)) * 31;
        androidx.compose.ui.text.font.q qVar = this.f12446e;
        int iHashCode4 = (iHashCode3 + (qVar != null ? Integer.hashCode(qVar.f12264a) : 0)) * 31;
        androidx.compose.ui.text.font.k kVar = this.f12447f;
        int iHashCode5 = (iHashCode4 + (kVar != null ? kVar.hashCode() : 0)) * 31;
        String str = this.f12448g;
        int iD2 = d1.d((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f12449h);
        androidx.compose.ui.text.style.a aVar = this.f12450i;
        int iHashCode6 = (iD2 + (aVar != null ? Float.hashCode(aVar.f12402a) : 0)) * 31;
        androidx.compose.ui.text.style.n nVar = this.j;
        int iHashCode7 = (iHashCode6 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        S.b bVar = this.k;
        int iD3 = d1.d((iHashCode7 + (bVar != null ? bVar.f4608a.hashCode() : 0)) * 31, 31, this.f12451l);
        androidx.compose.ui.text.style.i iVar = this.f12452m;
        int i11 = (iD3 + (iVar != null ? iVar.f12416a : 0)) * 31;
        V v3 = this.f12453n;
        int iHashCode8 = (i11 + (v3 != null ? v3.hashCode() : 0)) * 31;
        q qVar2 = this.f12454o;
        int iHashCode9 = (iHashCode8 + (qVar2 != null ? qVar2.hashCode() : 0)) * 31;
        G.f fVar = this.f12455p;
        return iHashCode9 + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        androidx.compose.ui.text.style.m mVar = this.f12443a;
        sb2.append((Object) C0737u.i(mVar.b()));
        sb2.append(", brush=");
        sb2.append(mVar.d());
        sb2.append(", alpha=");
        sb2.append(mVar.a());
        sb2.append(", fontSize=");
        sb2.append((Object) T.m.d(this.f12444b));
        sb2.append(", fontWeight=");
        sb2.append(this.c);
        sb2.append(", fontStyle=");
        sb2.append(this.f12445d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f12446e);
        sb2.append(", fontFamily=");
        sb2.append(this.f12447f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f12448g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) T.m.d(this.f12449h));
        sb2.append(", baselineShift=");
        sb2.append(this.f12450i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.j);
        sb2.append(", localeList=");
        sb2.append(this.k);
        sb2.append(", background=");
        d1.B(sb2, ", textDecoration=", this.f12451l);
        sb2.append(this.f12452m);
        sb2.append(", shadow=");
        sb2.append(this.f12453n);
        sb2.append(", platformStyle=");
        sb2.append(this.f12454o);
        sb2.append(", drawStyle=");
        sb2.append(this.f12455p);
        sb2.append(')');
        return sb2.toString();
    }

    public v(long j, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.k kVar, String str, long j3, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, S.b bVar, long j9, androidx.compose.ui.text.style.i iVar, V v3, int i3) {
        this((i3 & 1) != 0 ? C0737u.f11263f : j, (i3 & 2) != 0 ? T.m.c : j2, (i3 & 4) != 0 ? null : sVar, (i3 & 8) != 0 ? null : pVar, (i3 & 16) != 0 ? null : qVar, (i3 & 32) != 0 ? null : kVar, (i3 & 64) != 0 ? null : str, (i3 & 128) != 0 ? T.m.c : j3, (i3 & 256) != 0 ? null : aVar, (i3 & 512) != 0 ? null : nVar, (i3 & 1024) != 0 ? null : bVar, (i3 & 2048) != 0 ? C0737u.f11263f : j9, (i3 & 4096) != 0 ? null : iVar, (i3 & 8192) != 0 ? null : v3, (q) null);
    }

    public v(long j, long j2, androidx.compose.ui.text.font.s sVar, androidx.compose.ui.text.font.p pVar, androidx.compose.ui.text.font.q qVar, androidx.compose.ui.text.font.k kVar, String str, long j3, androidx.compose.ui.text.style.a aVar, androidx.compose.ui.text.style.n nVar, S.b bVar, long j9, androidx.compose.ui.text.style.i iVar, V v3, q qVar2) {
        this(j != C0737u.f11263f ? new androidx.compose.ui.text.style.c(j) : androidx.compose.ui.text.style.l.f12418a, j2, sVar, pVar, qVar, kVar, str, j3, aVar, nVar, bVar, j9, iVar, v3, qVar2, null);
    }
}
