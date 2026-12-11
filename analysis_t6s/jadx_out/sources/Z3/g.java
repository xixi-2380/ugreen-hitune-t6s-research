package Z3;

import C4.AbstractC0166a;
import C4.w;
import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6522b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f6525f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w f6526g = new w(255);

    public final boolean a(R3.k kVar, boolean z10) throws ParserException, EOFException {
        boolean zD;
        boolean zD2;
        this.f6521a = 0;
        this.f6522b = 0L;
        this.c = 0;
        this.f6523d = 0;
        this.f6524e = 0;
        w wVar = this.f6526g;
        wVar.x(27);
        try {
            zD = kVar.d(wVar.f646b, 0, 27, z10);
        } catch (EOFException e10) {
            if (!z10) {
                throw e10;
            }
            zD = false;
        }
        if (zD && wVar.r() == 1332176723) {
            if (wVar.q() == 0) {
                this.f6521a = wVar.q();
                byte[] bArr = wVar.f646b;
                int i3 = wVar.c;
                int i10 = i3 + 1;
                wVar.c = i10;
                long j = ((long) bArr[i3]) & 255;
                int i11 = i3 + 2;
                wVar.c = i11;
                long j2 = j | ((((long) bArr[i10]) & 255) << 8);
                int i12 = i3 + 3;
                wVar.c = i12;
                long j3 = j2 | ((((long) bArr[i11]) & 255) << 16);
                int i13 = i3 + 4;
                wVar.c = i13;
                long j9 = j3 | ((((long) bArr[i12]) & 255) << 24);
                int i14 = i3 + 5;
                wVar.c = i14;
                long j10 = j9 | ((((long) bArr[i13]) & 255) << 32);
                int i15 = i3 + 6;
                wVar.c = i15;
                long j11 = j10 | ((((long) bArr[i14]) & 255) << 40);
                int i16 = i3 + 7;
                wVar.c = i16;
                long j12 = j11 | ((((long) bArr[i15]) & 255) << 48);
                wVar.c = i3 + 8;
                this.f6522b = ((((long) bArr[i16]) & 255) << 56) | j12;
                wVar.i();
                wVar.i();
                wVar.i();
                int iQ = wVar.q();
                this.c = iQ;
                this.f6523d = iQ + 27;
                wVar.x(iQ);
                try {
                    zD2 = kVar.d(wVar.f646b, 0, this.c, z10);
                } catch (EOFException e11) {
                    if (!z10) {
                        throw e11;
                    }
                    zD2 = false;
                }
                if (zD2) {
                    for (int i17 = 0; i17 < this.c; i17++) {
                        int iQ2 = wVar.q();
                        this.f6525f[i17] = iQ2;
                        this.f6524e += iQ2;
                    }
                    return true;
                }
            } else if (!z10) {
                throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(R3.k kVar, long j) {
        boolean zD;
        AbstractC0166a.e(kVar.getPosition() == kVar.i());
        w wVar = this.f6526g;
        wVar.x(4);
        while (true) {
            if (j != -1 && kVar.getPosition() + 4 >= j) {
                break;
            }
            try {
                zD = kVar.d(wVar.f646b, 0, 4, true);
            } catch (EOFException unused) {
                zD = false;
            }
            if (!zD) {
                break;
            }
            wVar.A(0);
            if (wVar.r() == 1332176723) {
                kVar.f();
                return true;
            }
            kVar.m(1);
        }
        do {
            if (j != -1 && kVar.getPosition() >= j) {
                break;
            }
        } while (kVar.o() != -1);
        return false;
    }
}
