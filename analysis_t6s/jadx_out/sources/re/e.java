package re;

import androidx.compose.foundation.text.o;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f37548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37549b;
    public int[] c;

    public e(b bVar, byte[] bArr) {
        this.f37548a = bVar;
        int i3 = 8;
        int i10 = 1;
        while (bVar.f37544a > i3) {
            i10++;
            i3 += 8;
        }
        if (bArr.length % i10 != 0) {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
        this.c = new int[bArr.length / i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i11 >= iArr.length) {
                if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
                c();
                return;
            }
            int i13 = 0;
            while (i13 < i3) {
                int[] iArr2 = this.c;
                iArr2[i11] = ((bArr[i12] & 255) << i13) ^ iArr2[i11];
                i13 += 8;
                i12++;
            }
            if (!this.f37548a.b(this.c[i11])) {
                throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
            }
            i11++;
        }
    }

    public static int b(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public final int[] a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            b bVar = this.f37548a;
            int i3 = iArr3[length];
            int i10 = iArr[length];
            bVar.getClass();
            iArr3[length] = i3 ^ i10;
        }
        return iArr3;
    }

    public final void c() {
        int length = this.c.length;
        do {
            this.f37549b = length - 1;
            length = this.f37549b;
            if (length < 0) {
                return;
            }
        } while (this.c[length] == 0);
    }

    public final int d(int i3) {
        if (i3 < 0 || i3 > this.f37549b) {
            return 0;
        }
        return this.c[i3];
    }

    public final int e() {
        int[] iArr = this.c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof e)) {
            e eVar = (e) obj;
            if (this.f37548a.equals(eVar.f37548a) && this.f37549b == eVar.f37549b) {
                int[] iArr = this.c;
                int[] iArr2 = eVar.c;
                int iB = b(iArr);
                if (iB == b(iArr2)) {
                    for (int i3 = 0; i3 <= iB; i3++) {
                        if (iArr[i3] == iArr2[i3]) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final byte[] f() {
        int i3 = 8;
        int i10 = 1;
        while (this.f37548a.f37544a > i3) {
            i10++;
            i3 += 8;
        }
        byte[] bArr = new byte[this.c.length * i10];
        int i11 = 0;
        for (int i12 = 0; i12 < this.c.length; i12++) {
            int i13 = 0;
            while (i13 < i3) {
                bArr[i11] = (byte) (this.c[i12] >>> i13);
                i13 += 8;
                i11++;
            }
        }
        return bArr;
    }

    public final int[] g(int i3, int[] iArr) {
        int iB = b(iArr);
        if (iB == -1 || i3 == 0) {
            return new int[1];
        }
        if (i3 == 1) {
            int[] iArr2 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            return iArr2;
        }
        int[] iArr3 = new int[iB + 1];
        while (iB >= 0) {
            iArr3[iB] = com.bumptech.glide.c.E(iArr[iB], i3, this.f37548a.f37545b);
            iB--;
        }
        return iArr3;
    }

    public final int hashCode() {
        int i3 = this.f37548a.f37545b;
        int i10 = 0;
        while (true) {
            int[] iArr = this.c;
            if (i10 >= iArr.length) {
                return i3;
            }
            i3 = (i3 * 31) + iArr[i10];
            i10++;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(" Polynomial over ");
        b bVar = this.f37548a;
        sb2.append(bVar.toString());
        sb2.append(": \n");
        String string = sb2.toString();
        for (int i3 = 0; i3 < this.c.length; i3++) {
            StringBuilder sbW = o.w(string);
            int i10 = this.c[i3];
            String strK = "";
            for (int i11 = 0; i11 < bVar.f37544a; i11++) {
                strK = D0.c.k((((byte) i10) & 1) == 0 ? "0" : "1", strK);
                i10 >>>= 1;
            }
            sbW.append(strK);
            sbW.append("Y^");
            sbW.append(i3);
            sbW.append(MqttTopic.SINGLE_LEVEL_WILDCARD);
            string = sbW.toString();
        }
        return o.m(string, ";");
    }

    public e(b bVar, int[] iArr) {
        int[] iArr2;
        this.f37548a = bVar;
        int iB = b(iArr);
        if (iB == -1) {
            iArr2 = new int[1];
        } else {
            int i3 = iB + 1;
            if (iArr.length == i3) {
                iArr2 = new int[iArr.length];
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                int[] iArr3 = new int[i3];
                System.arraycopy(iArr, 0, iArr3, 0, i3);
                iArr2 = iArr3;
            }
        }
        this.c = iArr2;
        c();
    }
}
