package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.I;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f9110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9111b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Orientation f9113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f9117i;
    public final d j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f9120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ I f9121o;

    public m(List list, int i3, int i10, int i11, Orientation orientation, int i12, int i13, int i14, d dVar, d dVar2, float f10, int i15, boolean z10, I i16, boolean z11) {
        this.f9110a = list;
        this.f9111b = i3;
        this.c = i10;
        this.f9112d = i11;
        this.f9113e = orientation;
        this.f9114f = i12;
        this.f9115g = i13;
        this.f9116h = i14;
        this.f9117i = dVar;
        this.j = dVar2;
        this.k = f10;
        this.f9118l = i15;
        this.f9119m = z10;
        this.f9120n = z11;
        this.f9121o = i16;
    }

    @Override // androidx.compose.ui.layout.I
    public final Map a() {
        return this.f9121o.a();
    }

    @Override // androidx.compose.ui.layout.I
    public final void b() {
        this.f9121o.b();
    }

    @Override // androidx.compose.ui.layout.I
    public final int e() {
        return this.f9121o.e();
    }

    @Override // androidx.compose.ui.layout.I
    public final int getHeight() {
        return this.f9121o.getHeight();
    }
}
