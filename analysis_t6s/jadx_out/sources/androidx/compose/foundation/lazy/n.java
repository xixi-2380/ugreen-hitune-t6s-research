package androidx.compose.foundation.lazy;

import androidx.appcompat.widget.y1;
import androidx.compose.foundation.lazy.layout.AbstractC0486i;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8982b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.c f8983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.d f8984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LayoutDirection f8985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f8988i;
    public final Object j;
    public final Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y1 f8989l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f8991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f8992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8994q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8995r = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int[] f8996s;

    public n(int i3, List list, boolean z10, androidx.compose.ui.c cVar, androidx.compose.ui.d dVar, LayoutDirection layoutDirection, boolean z11, int i10, int i11, int i12, long j, Object obj, Object obj2, y1 y1Var) {
        this.f8981a = i3;
        this.f8982b = list;
        this.c = z10;
        this.f8983d = cVar;
        this.f8984e = dVar;
        this.f8985f = layoutDirection;
        this.f8986g = z11;
        this.f8987h = i12;
        this.f8988i = j;
        this.j = obj;
        this.k = obj2;
        this.f8989l = y1Var;
        int size = list.size();
        int i13 = 0;
        int iMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            V v3 = (V) list.get(i14);
            boolean z12 = this.c;
            i13 += z12 ? v3.f11484b : v3.f11483a;
            iMax = Math.max(iMax, !z12 ? v3.f11484b : v3.f11483a);
        }
        this.f8991n = i13;
        int i15 = i13 + this.f8987h;
        this.f8992o = i15 >= 0 ? i15 : 0;
        this.f8993p = iMax;
        this.f8996s = new int[this.f8982b.size() * 2];
    }

    public final long a(int i3) {
        int i10 = i3 * 2;
        int[] iArr = this.f8996s;
        return ve.a.k(iArr[i10], iArr[i10 + 1]);
    }

    public final void b(U u3) {
        if (this.f8995r == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list = this.f8982b;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            V v3 = (V) list.get(i3);
            boolean z10 = this.c;
            if (z10) {
                int i10 = v3.f11484b;
            } else {
                int i11 = v3.f11483a;
            }
            long jA = a(i3);
            Function1 function1 = AbstractC0486i.f8945a;
            if (this.f8986g) {
                int i12 = T.i.c;
                jA = ve.a.k(z10 ? (int) (jA >> 32) : (this.f8995r - ((int) (jA >> 32))) - (z10 ? v3.f11484b : v3.f11483a), z10 ? (this.f8995r - ((int) (jA & 4294967295L))) - (z10 ? v3.f11484b : v3.f11483a) : (int) (jA & 4294967295L));
            }
            int i13 = T.i.c;
            long j = this.f8988i;
            long jK = ve.a.k(((int) (jA >> 32)) + ((int) (j >> 32)), ((int) (jA & 4294967295L)) + ((int) (j & 4294967295L)));
            if (z10) {
                U.m(u3, v3, jK, function1, 2);
            } else {
                U.i(u3, v3, jK, function1, 2);
            }
        }
    }

    public final void c(int i3, int i10, int i11) {
        int i12;
        this.f8990m = i3;
        boolean z10 = this.c;
        this.f8995r = z10 ? i11 : i10;
        List list = this.f8982b;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            V v3 = (V) list.get(i13);
            int i14 = i13 * 2;
            int[] iArr = this.f8996s;
            if (z10) {
                androidx.compose.ui.c cVar = this.f8983d;
                if (cVar == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                iArr[i14] = cVar.a(v3.f11483a, i10, this.f8985f);
                iArr[i14 + 1] = i3;
                i12 = v3.f11484b;
            } else {
                iArr[i14] = i3;
                int i15 = i14 + 1;
                androidx.compose.ui.d dVar = this.f8984e;
                if (dVar == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                iArr[i15] = ((androidx.compose.ui.h) dVar).a(v3.f11484b, i11);
                i12 = v3.f11483a;
            }
            i3 += i12;
        }
    }
}
