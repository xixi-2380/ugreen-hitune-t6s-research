package p146l4;

import O3.c;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;

/* JADX INFO: renamed from: l4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2138b implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f35564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f35565b;
    public final /* synthetic */ C2139c c;

    public C2138b(C2139c c2139c, H h10) {
        this.c = c2139c;
        this.f35564a = h10;
    }

    @Override // p146l4.H
    public final int a(y yVar, c cVar, int i3) {
        C2139c c2139c = this.c;
        if (c2139c.n()) {
            return -3;
        }
        if (this.f35565b) {
            cVar.f3874b = 4;
            return -4;
        }
        int iA = this.f35564a.a(yVar, cVar, i3);
        if (iA != -5) {
            long j = c2139c.f35569e;
            if (j == Long.MIN_VALUE || ((iA != -4 || cVar.f3877f < j) && !(iA == -3 && c2139c.o() == Long.MIN_VALUE && !cVar.f3876e))) {
                return iA;
            }
            cVar.k();
            cVar.f3874b = 4;
            this.f35565b = true;
            return -4;
        }
        C1155y c1155y = (C1155y) yVar.c;
        c1155y.getClass();
        int i10 = c1155y.f20957C;
        int i11 = c1155y.f20956B;
        if (i11 == 0 && i10 == 0) {
            return -5;
        }
        if (c2139c.f35569e != Long.MIN_VALUE) {
            i10 = 0;
        }
        C1154x c1154xA = c1155y.a();
        c1154xA.f20930A = i11;
        c1154xA.f20931B = i10;
        yVar.c = new C1155y(c1154xA);
        return -5;
    }

    @Override // p146l4.H
    public final void f() {
        this.f35564a.f();
    }

    @Override // p146l4.H
    public final boolean isReady() {
        return !this.c.n() && this.f35564a.isReady();
    }

    @Override // p146l4.H
    public final int n(long j) {
        if (this.c.n()) {
            return -3;
        }
        return this.f35564a.n(j);
    }
}
