package p146l4;

import C4.AbstractC0166a;
import He.b;
import O3.c;
import com.google.android.exoplayer2.C1155y;
import com.google.android.exoplayer2.drm.DrmSession$DrmSessionException;
import java.io.IOException;
import org.bouncycastle.jcajce.util.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A f35632b;

    public y(A a2, int i3) {
        this.f35632b = a2;
        this.f35631a = i3;
    }

    @Override // p146l4.H
    public final int a(com.bumptech.glide.load.resource.bitmap.y yVar, c cVar, int i3) {
        int i10;
        A a2 = this.f35632b;
        int i11 = this.f35631a;
        if (a2.C()) {
            return -3;
        }
        a2.v(i11);
        G g3 = a2.f35498r[i11];
        boolean z10 = a2.f35482J;
        g3.getClass();
        int i12 = 1;
        boolean z11 = (i3 & 2) != 0;
        b bVar = g3.f35527b;
        synchronized (g3) {
            try {
                cVar.f3876e = false;
                int i13 = g3.f35542t;
                if (i13 != g3.f35539q) {
                    C1155y c1155y = ((F) g3.c.k(g3.f35540r + i13)).f35521a;
                    if (z11 || c1155y != g3.f35532h) {
                        g3.k(c1155y, yVar);
                        i10 = -5;
                    } else {
                        int iH = g3.h(g3.f35542t);
                        if (g3.j(iH)) {
                            int i14 = g3.f35536n[iH];
                            cVar.f3874b = i14;
                            long j = g3.f35537o[iH];
                            cVar.f3877f = j;
                            if (j < g3.f35543u) {
                                cVar.f3874b = i14 | Integer.MIN_VALUE;
                            }
                            bVar.f2548b = g3.f35535m[iH];
                            bVar.c = g3.f35534l[iH];
                            bVar.f2549d = g3.f35538p[iH];
                            i10 = -4;
                        } else {
                            cVar.f3876e = true;
                            i10 = -3;
                            i12 = 1;
                        }
                    }
                } else {
                    if (!z10 && !g3.x) {
                        C1155y c1155y2 = g3.f35523A;
                        if (c1155y2 == null || (!z11 && c1155y2 == g3.f35532h)) {
                            i10 = -3;
                            i12 = 1;
                        }
                        g3.k(c1155y2, yVar);
                        i10 = -5;
                    }
                    cVar.f3874b = 4;
                    i10 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i10 == -4 && !cVar.b(4)) {
            int i15 = (i3 & 1) != 0 ? i12 : 0;
            if ((i3 & 4) == 0) {
                if (i15 != 0) {
                    E e10 = g3.f35526a;
                    E.e(e10.f35518e, cVar, g3.f35527b, e10.c);
                } else {
                    E e11 = g3.f35526a;
                    e11.f35518e = E.e(e11.f35518e, cVar, g3.f35527b, e11.c);
                }
            }
            if (i15 == 0) {
                g3.f35542t += i12;
            }
        }
        if (i10 == -3) {
            a2.w(i11);
        }
        return i10;
    }

    @Override // p146l4.H
    public final void f() throws IOException {
        int i3 = this.f35631a;
        A a2 = this.f35632b;
        G g3 = a2.f35498r[i3];
        a aVar = g3.f35533i;
        if (aVar == null || aVar.F() != 1) {
            a2.x();
        } else {
            DrmSession$DrmSessionException drmSession$DrmSessionExceptionD = g3.f35533i.D();
            drmSession$DrmSessionExceptionD.getClass();
            throw drmSession$DrmSessionExceptionD;
        }
    }

    @Override // p146l4.H
    public final boolean isReady() {
        A a2 = this.f35632b;
        return !a2.C() && a2.f35498r[this.f35631a].i(a2.f35482J);
    }

    @Override // p146l4.H
    public final int n(long j) {
        int iG;
        A a2 = this.f35632b;
        int i3 = this.f35631a;
        boolean z10 = false;
        if (a2.C()) {
            return 0;
        }
        a2.v(i3);
        G g3 = a2.f35498r[i3];
        boolean z11 = a2.f35482J;
        synchronized (g3) {
            int iH = g3.h(g3.f35542t);
            int i10 = g3.f35542t;
            int i11 = g3.f35539q;
            if ((i10 != i11) && j >= g3.f35537o[iH]) {
                if (j <= g3.w || !z11) {
                    iG = g3.g(iH, j, i11 - i10, true);
                    if (iG == -1) {
                    }
                } else {
                    iG = i11 - i10;
                }
            }
            iG = 0;
        }
        synchronized (g3) {
            if (iG >= 0) {
                try {
                    if (g3.f35542t + iG <= g3.f35539q) {
                        z10 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            AbstractC0166a.e(z10);
            g3.f35542t += iG;
        }
        if (iG == 0) {
            a2.w(i3);
        }
        return iG;
    }
}
