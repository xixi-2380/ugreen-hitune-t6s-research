package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.x;
import androidx.compose.foundation.lazy.layout.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f8903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x f8904b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f8905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f8906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.c f8909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.d f8910i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f8911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f8912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f8913n;

    public l(long j, boolean z10, k kVar, x xVar, int i3, int i10, androidx.compose.ui.c cVar, androidx.compose.ui.d dVar, boolean z11, int i11, int i12, long j2, r rVar) {
        this.f8905d = z10;
        this.f8906e = xVar;
        this.f8907f = i3;
        this.f8908g = i10;
        this.f8909h = cVar;
        this.f8910i = dVar;
        this.j = z11;
        this.k = i11;
        this.f8911l = i12;
        this.f8912m = j2;
        this.f8913n = rVar;
        this.f8903a = kVar;
        this.f8904b = xVar;
        this.c = kotlin.reflect.full.a.b(z10 ? T.a.i(j) : Integer.MAX_VALUE, z10 ? Integer.MAX_VALUE : T.a.h(j), 5);
    }

    public final n a(int i3) {
        k kVar = this.f8903a;
        Object objD = kVar.d(i3);
        Object objL = kVar.f8901b.l(i3);
        return new n(i3, ((y) this.f8904b).a(i3, this.c), this.f8905d, this.f8909h, this.f8910i, ((y) this.f8906e).f8965b.getLayoutDirection(), this.j, this.k, this.f8911l, i3 == this.f8907f + (-1) ? 0 : this.f8908g, this.f8912m, objD, objL, this.f8913n.f9018q);
    }
}
