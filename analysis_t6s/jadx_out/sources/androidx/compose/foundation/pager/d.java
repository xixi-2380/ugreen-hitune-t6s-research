package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9087b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.c f9090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.d f9091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LayoutDirection f9092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9093i;
    public final boolean j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f9094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9095m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9096n;

    public d(int i3, int i10, List list, long j, Object obj, Orientation orientation, androidx.compose.ui.c cVar, androidx.compose.ui.d dVar, LayoutDirection layoutDirection, boolean z10) {
        this.f9086a = i3;
        this.f9087b = i10;
        this.c = list;
        this.f9088d = j;
        this.f9089e = obj;
        this.f9090f = cVar;
        this.f9091g = dVar;
        this.f9092h = layoutDirection;
        this.f9093i = z10;
        this.j = orientation == Orientation.Vertical;
        int size = list.size();
        int iMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            V v3 = (V) list.get(i11);
            iMax = Math.max(iMax, !this.j ? v3.f11484b : v3.f11483a);
        }
        this.k = iMax;
        this.f9094l = new int[this.c.size() * 2];
        this.f9096n = Integer.MIN_VALUE;
    }

    public final void a(int i3, int i10, int i11) {
        int i12;
        this.f9095m = i3;
        boolean z10 = this.j;
        this.f9096n = z10 ? i11 : i10;
        List list = this.c;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            V v3 = (V) list.get(i13);
            int i14 = i13 * 2;
            int[] iArr = this.f9094l;
            if (z10) {
                androidx.compose.ui.c cVar = this.f9090f;
                if (cVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                iArr[i14] = cVar.a(v3.f11483a, i10, this.f9092h);
                iArr[i14 + 1] = i3;
                i12 = v3.f11484b;
            } else {
                iArr[i14] = i3;
                int i15 = i14 + 1;
                androidx.compose.ui.d dVar = this.f9091g;
                if (dVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                iArr[i15] = ((androidx.compose.ui.h) dVar).a(v3.f11484b, i11);
                i12 = v3.f11483a;
            }
            i3 += i12;
        }
    }
}
