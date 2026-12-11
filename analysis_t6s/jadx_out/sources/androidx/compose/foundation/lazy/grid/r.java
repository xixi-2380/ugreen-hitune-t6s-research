package androidx.compose.foundation.lazy.grid;

import androidx.appcompat.widget.y1;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8862b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutDirection f8865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f8866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f8868i;
    public final y1 j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8869l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8870m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f8871n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8872o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8873p;

    public r(int i3, Object obj, boolean z10, int i10, int i11, boolean z11, LayoutDirection layoutDirection, int i12, int i13, List list, long j, Object obj2, y1 y1Var) {
        this.f8861a = i3;
        this.f8862b = obj;
        this.c = z10;
        this.f8863d = i10;
        this.f8864e = z11;
        this.f8865f = layoutDirection;
        this.f8866g = list;
        this.f8867h = j;
        this.f8868i = obj2;
        this.j = y1Var;
        int size = list.size();
        int iMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            V v3 = (V) list.get(i14);
            iMax = Math.max(iMax, this.c ? v3.f11484b : v3.f11483a);
        }
        this.k = iMax;
        int i15 = iMax + i11;
        this.f8869l = i15 >= 0 ? i15 : 0;
        this.f8871n = T.i.f4791b;
        this.f8872o = -1;
        this.f8873p = -1;
    }

    public final void a(int i3, int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = this.c;
        this.f8870m = z10 ? i12 : i11;
        if (!z10) {
            i11 = i12;
        }
        if (z10 && this.f8865f == LayoutDirection.Rtl) {
            i10 = (i11 - i10) - this.f8863d;
        }
        this.f8871n = z10 ? ve.a.k(i10, i3) : ve.a.k(i3, i10);
        this.f8872o = i13;
        this.f8873p = i14;
    }
}
