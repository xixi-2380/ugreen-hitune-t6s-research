package re;

import androidx.appcompat.widget.d1;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37545b;

    public b(byte[] bArr) {
        this.f37544a = 0;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        int iE = 2;
        int i3 = ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
        this.f37545b = i3;
        if (i3 != 0) {
            int iM = com.bumptech.glide.c.m(i3) >>> 1;
            for (int i10 = 0; i10 < iM; i10++) {
                iE = com.bumptech.glide.c.E(iE, iE, i3);
                int i11 = iE ^ 2;
                int i12 = i3;
                while (i12 != 0) {
                    int iO = com.bumptech.glide.c.O(i11, i12);
                    i11 = i12;
                    i12 = iO;
                }
                if (i11 == 1) {
                }
            }
            this.f37544a = com.bumptech.glide.c.m(this.f37545b);
            return;
        }
        throw new IllegalArgumentException("byte array is not an encoded finite field");
    }

    public final int a(int i3) {
        int i10 = (1 << this.f37544a) - 2;
        if (i10 != 0) {
            if (i3 == 0) {
                return 0;
            }
            if (i3 != 1) {
                if (i10 < 0) {
                    i3 = a(i3);
                    i10 = -i10;
                }
                int iE = 1;
                while (i10 != 0) {
                    int i11 = i10 & 1;
                    int i12 = this.f37545b;
                    if (i11 == 1) {
                        iE = com.bumptech.glide.c.E(iE, i3, i12);
                    }
                    i3 = com.bumptech.glide.c.E(i3, i3, i12);
                    i10 >>>= 1;
                }
                return iE;
            }
        }
        return 1;
    }

    public final boolean b(int i3) {
        int i10 = this.f37544a;
        if (i10 == 31) {
            return i3 >= 0;
        }
        return i3 >= 0 && i3 < (1 << i10);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            b bVar = (b) obj;
            if (this.f37544a == bVar.f37544a && this.f37545b == bVar.f37545b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f37545b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Finite Field GF(2^");
        sb2.append(this.f37544a);
        sb2.append(") = GF(2)[X]/<");
        int i3 = this.f37545b;
        if (i3 == 0) {
            str = "0";
        } else {
            String strJ = ((byte) (i3 & 1)) == 1 ? "1" : "";
            int i10 = i3 >>> 1;
            int i11 = 1;
            while (i10 != 0) {
                if (((byte) (i10 & 1)) == 1) {
                    strJ = D0.c.j(i11, strJ, "+x^");
                }
                i10 >>>= 1;
                i11++;
            }
            str = strJ;
        }
        return d1.p(str, "> ", sb2);
    }
}
