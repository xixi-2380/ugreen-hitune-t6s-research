package p067ee;

import org.bouncycastle.util.d;
import p000a.b;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30280b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[][][] f30281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public short[][][] f30282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[][] f30283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public short[] f30284g;

    public final boolean equals(Object obj) {
        boolean zC;
        boolean zC2;
        if (obj != null && (obj instanceof a)) {
            a aVar = (a) obj;
            if (this.f30279a == aVar.f30279a && this.f30280b == aVar.f30280b && this.c == aVar.c) {
                short[][][] sArr = this.f30281d;
                short[][][] sArr2 = aVar.f30281d;
                if (sArr.length != sArr2.length) {
                    zC = false;
                } else {
                    zC = true;
                    for (int length = sArr.length - 1; length >= 0; length--) {
                        zC &= b.C(sArr[length], sArr2[length]);
                    }
                }
                if (zC) {
                    short[][][] sArr3 = this.f30282e;
                    short[][][] sArr4 = aVar.f30282e;
                    if (sArr3.length != sArr4.length) {
                        zC2 = false;
                    } else {
                        zC2 = true;
                        for (int length2 = sArr3.length - 1; length2 >= 0; length2--) {
                            zC2 &= b.C(sArr3[length2], sArr4[length2]);
                        }
                    }
                    if (zC2 && b.C(this.f30283f, aVar.f30283f) && b.B(this.f30284g, aVar.f30284g)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = ((((this.f30279a * 37) + this.f30280b) * 37) + this.c) * 37;
        short[][][] sArr = this.f30281d;
        int iM = 0;
        for (int i10 = 0; i10 != sArr.length; i10++) {
            iM = (iM * 257) + d.m(sArr[i10]);
        }
        int i11 = (iM + i3) * 37;
        short[][][] sArr2 = this.f30282e;
        int iM2 = 0;
        for (int i12 = 0; i12 != sArr2.length; i12++) {
            iM2 = (iM2 * 257) + d.m(sArr2[i12]);
        }
        return d.l(this.f30284g) + ((d.m(this.f30283f) + ((iM2 + i11) * 37)) * 37);
    }
}
