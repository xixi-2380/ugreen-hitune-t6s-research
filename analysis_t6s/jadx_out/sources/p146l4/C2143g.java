package p146l4;

import B4.D;
import B4.l;
import B4.m;
import C4.AbstractC0166a;
import C4.w;
import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: l4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2143g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f35575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35576b;
    public final x c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f35577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35578e;

    public C2143g(l lVar, int i3, x xVar) {
        AbstractC0166a.e(i3 > 0);
        this.f35575a = lVar;
        this.f35576b = i3;
        this.c = xVar;
        this.f35577d = new byte[1];
        this.f35578e = i3;
    }

    @Override // B4.l
    public final void b(D d10) {
        d10.getClass();
        this.f35575a.b(d10);
    }

    @Override // B4.l
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // B4.l
    public final Map e() {
        return this.f35575a.e();
    }

    @Override // B4.l
    public final Uri getUri() {
        return this.f35575a.getUri();
    }

    @Override // B4.l
    public final long h(m mVar) {
        throw new UnsupportedOperationException();
    }

    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) {
        int i11 = this.f35578e;
        l lVar = this.f35575a;
        if (i11 == 0) {
            byte[] bArr2 = this.f35577d;
            int i12 = 0;
            if (lVar.read(bArr2, 0, 1) != -1) {
                int i13 = (bArr2[0] & 255) << 4;
                if (i13 != 0) {
                    byte[] bArr3 = new byte[i13];
                    int i14 = i13;
                    while (i14 > 0) {
                        int i15 = lVar.read(bArr3, i12, i14);
                        if (i15 != -1) {
                            i12 += i15;
                            i14 -= i15;
                        }
                    }
                    while (i13 > 0 && bArr3[i13 - 1] == 0) {
                        i13--;
                    }
                    if (i13 > 0) {
                        w wVar = new w(bArr3, i13);
                        x xVar = this.c;
                        long jMax = !xVar.f35629m ? xVar.f35627i : Math.max(xVar.f35630n.s(), xVar.f35627i);
                        int iB = wVar.b();
                        G g3 = xVar.f35628l;
                        g3.getClass();
                        g3.c(iB, wVar);
                        g3.d(jMax, 1, iB, 0, null);
                        xVar.f35629m = true;
                    }
                }
                this.f35578e = this.f35576b;
            }
            return -1;
        }
        int i16 = lVar.read(bArr, i3, Math.min(this.f35578e, i10));
        if (i16 != -1) {
            this.f35578e -= i16;
        }
        return i16;
    }
}
