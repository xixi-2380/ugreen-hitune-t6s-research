package C4;

import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f646b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f647d;

    public /* synthetic */ w(int i3, int i10, int i11, byte[] bArr) {
        this.f645a = i11;
        this.f646b = bArr;
        this.c = i3;
        this.f647d = i10;
    }

    public void A(int i3) {
        AbstractC0166a.e(i3 >= 0 && i3 <= this.f647d);
        this.c = i3;
    }

    public void B(int i3) {
        A(this.c + i3);
    }

    public int a() {
        return ((this.f646b.length - this.c) * 8) - this.f647d;
    }

    public int b() {
        return this.f647d - this.c;
    }

    public void c(int i3) {
        byte[] bArr = this.f646b;
        if (i3 > bArr.length) {
            this.f646b = Arrays.copyOf(bArr, i3);
        }
    }

    public int d(int i3) {
        byte[] bArr = this.f646b;
        if (i3 < 1 || i3 > 32 || i3 > a()) {
            throw new IllegalArgumentException(String.valueOf(i3));
        }
        int i10 = this.f647d;
        int i11 = 0;
        if (i10 > 0) {
            int i12 = 8 - i10;
            int iMin = Math.min(i3, i12);
            int i13 = i12 - iMin;
            int i14 = this.c;
            int i15 = (((255 >> (8 - iMin)) << i13) & bArr[i14]) >> i13;
            i3 -= iMin;
            int i16 = this.f647d + iMin;
            this.f647d = i16;
            if (i16 == 8) {
                this.f647d = 0;
                this.c = i14 + 1;
            }
            i11 = i15;
        }
        if (i3 > 0) {
            while (i3 >= 8) {
                int i17 = i11 << 8;
                int i18 = this.c;
                int i19 = i17 | (bArr[i18] & 255);
                this.c = i18 + 1;
                i3 -= 8;
                i11 = i19;
            }
            if (i3 > 0) {
                int i20 = 8 - i3;
                int i21 = ((bArr[this.c] & ((255 >> i20) << i20)) >> i20) | (i11 << i3);
                this.f647d += i3;
                return i21;
            }
        }
        return i11;
    }

    public void e(int i3, int i10, byte[] bArr) {
        System.arraycopy(this.f646b, this.c, bArr, i3, i10);
        this.c += i10;
    }

    public int f() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        int i11 = (bArr[i3] & 255) << 24;
        int i12 = i3 + 2;
        this.c = i12;
        int i13 = ((bArr[i10] & 255) << 16) | i11;
        int i14 = i3 + 3;
        this.c = i14;
        int i15 = i13 | ((bArr[i12] & 255) << 8);
        this.c = i3 + 4;
        return (bArr[i14] & 255) | i15;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    public String g() {
        int i3;
        if (b() == 0) {
            return null;
        }
        int i10 = this.c;
        while (i10 < this.f647d) {
            byte b10 = this.f646b[i10];
            int i11 = G.f575a;
            if (b10 == 10 || b10 == 13) {
                break;
            }
            i10++;
        }
        int i12 = this.c;
        if (i10 - i12 >= 3) {
            byte[] bArr = this.f646b;
            if (bArr[i12] == -17 && bArr[i12 + 1] == -69 && bArr[i12 + 2] == -65) {
                this.c = i12 + 3;
            }
        }
        byte[] bArr2 = this.f646b;
        int i13 = this.c;
        int i14 = G.f575a;
        String str = new String(bArr2, i13, i10 - i13, com.google.common.base.h.c);
        this.c = i10;
        int i15 = this.f647d;
        if (i10 != i15) {
            byte[] bArr3 = this.f646b;
            if (bArr3[i10] == 13) {
                int i16 = i10 + 1;
                this.c = i16;
                if (i16 != i15) {
                    i3 = this.c;
                    if (bArr3[i3] == 10) {
                        this.c = i3 + 1;
                    }
                }
            } else {
                i3 = this.c;
                if (bArr3[i3] == 10) {
                    this.c = i3 + 1;
                }
            }
        }
        return str;
    }

    public int h() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        int i11 = bArr[i3] & 255;
        int i12 = i3 + 2;
        this.c = i12;
        int i13 = ((bArr[i10] & 255) << 8) | i11;
        int i14 = i3 + 3;
        this.c = i14;
        int i15 = i13 | ((bArr[i12] & 255) << 16);
        this.c = i3 + 4;
        return ((bArr[i14] & 255) << 24) | i15;
    }

    public long i() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        long j = ((long) bArr[i3]) & 255;
        int i11 = i3 + 2;
        this.c = i11;
        long j2 = j | ((((long) bArr[i10]) & 255) << 8);
        int i12 = i3 + 3;
        this.c = i12;
        long j3 = j2 | ((((long) bArr[i11]) & 255) << 16);
        this.c = i3 + 4;
        return ((((long) bArr[i12]) & 255) << 24) | j3;
    }

    public int j() {
        int iH = h();
        if (iH >= 0) {
            return iH;
        }
        throw new IllegalStateException(D0.c.i(29, iH, "Top bit not zero: "));
    }

    public int k() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        int i11 = bArr[i3] & 255;
        this.c = i3 + 2;
        return ((bArr[i10] & 255) << 8) | i11;
    }

    public long l() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        long j = (((long) bArr[i3]) & 255) << 56;
        int i11 = i3 + 2;
        this.c = i11;
        long j2 = j | ((((long) bArr[i10]) & 255) << 48);
        int i12 = i3 + 3;
        this.c = i12;
        long j3 = j2 | ((((long) bArr[i11]) & 255) << 40);
        int i13 = i3 + 4;
        this.c = i13;
        long j9 = j3 | ((((long) bArr[i12]) & 255) << 32);
        int i14 = i3 + 5;
        this.c = i14;
        long j10 = j9 | ((((long) bArr[i13]) & 255) << 24);
        int i15 = i3 + 6;
        this.c = i15;
        long j11 = j10 | ((((long) bArr[i14]) & 255) << 16);
        int i16 = i3 + 7;
        this.c = i16;
        long j12 = j11 | ((((long) bArr[i15]) & 255) << 8);
        this.c = i3 + 8;
        return (((long) bArr[i16]) & 255) | j12;
    }

    public String m() {
        if (b() == 0) {
            return null;
        }
        int i3 = this.c;
        while (i3 < this.f647d && this.f646b[i3] != 0) {
            i3++;
        }
        byte[] bArr = this.f646b;
        int i10 = this.c;
        int i11 = G.f575a;
        String str = new String(bArr, i10, i3 - i10, com.google.common.base.h.c);
        this.c = i3;
        if (i3 < this.f647d) {
            this.c = i3 + 1;
        }
        return str;
    }

    public String n(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i10 = this.c;
        int i11 = (i10 + i3) - 1;
        int i12 = (i11 >= this.f647d || this.f646b[i11] != 0) ? i3 : i3 - 1;
        byte[] bArr = this.f646b;
        int i13 = G.f575a;
        String str = new String(bArr, i10, i12, com.google.common.base.h.c);
        this.c += i3;
        return str;
    }

    public String o(int i3, Charset charset) {
        String str = new String(this.f646b, this.c, i3, charset);
        this.c += i3;
        return str;
    }

    public int p() {
        return (q() << 21) | (q() << 14) | (q() << 7) | q();
    }

    public int q() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        this.c = i3 + 1;
        return bArr[i3] & 255;
    }

    public long r() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        long j = (((long) bArr[i3]) & 255) << 24;
        int i11 = i3 + 2;
        this.c = i11;
        long j2 = j | ((((long) bArr[i10]) & 255) << 16);
        int i12 = i3 + 3;
        this.c = i12;
        long j3 = j2 | ((((long) bArr[i11]) & 255) << 8);
        this.c = i3 + 4;
        return (((long) bArr[i12]) & 255) | j3;
    }

    public int s() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        int i11 = (bArr[i3] & 255) << 16;
        int i12 = i3 + 2;
        this.c = i12;
        int i13 = ((bArr[i10] & 255) << 8) | i11;
        this.c = i3 + 3;
        return (bArr[i12] & 255) | i13;
    }

    public int t() {
        int iF = f();
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException(D0.c.i(29, iF, "Top bit not zero: "));
    }

    public String toString() {
        switch (this.f645a) {
            case 3:
                return "BlePayload{cmdType=" + this.c + ", dataType=" + this.f647d + ", datas=" + Arrays.toString(this.f646b) + '}';
            default:
                return super.toString();
        }
    }

    public long u() {
        long jL = l();
        if (jL >= 0) {
            return jL;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Top bit not zero: ");
        sb2.append(jL);
        throw new IllegalStateException(sb2.toString());
    }

    public int v() {
        byte[] bArr = this.f646b;
        int i3 = this.c;
        int i10 = i3 + 1;
        this.c = i10;
        int i11 = (bArr[i3] & 255) << 8;
        this.c = i3 + 2;
        return (bArr[i10] & 255) | i11;
    }

    public long w() {
        int i3;
        int i10;
        long j = this.f646b[this.c];
        int i11 = 7;
        while (true) {
            if (i11 >= 0) {
                int i12 = 1 << i11;
                if ((((long) i12) & j) == 0) {
                    if (i11 < 6) {
                        j &= (long) (i12 - 1);
                        i10 = 7 - i11;
                        break;
                    }
                    if (i11 == 7) {
                        i10 = 1;
                        break;
                    }
                } else {
                    i11--;
                }
            }
            i10 = 0;
            break;
        }
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("Invalid UTF-8 sequence first byte: ");
            sb2.append(j);
            throw new NumberFormatException(sb2.toString());
        }
        for (i3 = 1; i3 < i10; i3++) {
            byte b10 = this.f646b[this.c + i3];
            if ((b10 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
                StringBuilder sb3 = new StringBuilder(62);
                sb3.append("Invalid UTF-8 sequence continuation byte: ");
                sb3.append(j);
                throw new NumberFormatException(sb3.toString());
            }
            j = (j << 6) | ((long) (b10 & Utf8.REPLACEMENT_BYTE));
        }
        this.c += i10;
        return j;
    }

    public void x(int i3) {
        byte[] bArr = this.f646b;
        if (bArr.length < i3) {
            bArr = new byte[i3];
        }
        y(i3, bArr);
    }

    public void y(int i3, byte[] bArr) {
        this.f646b = bArr;
        this.f647d = i3;
        this.c = 0;
    }

    public void z(int i3) {
        AbstractC0166a.e(i3 >= 0 && i3 <= this.f646b.length);
        this.f647d = i3;
    }

    public w(int i3, byte b10) {
        this.f645a = i3;
        switch (i3) {
            case 3:
                break;
            default:
                this.f646b = G.f579f;
                break;
        }
    }

    public w(int i3) {
        this.f645a = 0;
        this.f646b = new byte[i3];
        this.f647d = i3;
    }

    public w(byte[] bArr, int i3, byte b10) {
        this.f645a = i3;
        switch (i3) {
            case 4:
                this.f646b = bArr;
                break;
            default:
                this.f646b = bArr;
                this.f647d = bArr.length;
                break;
        }
    }

    public w(byte[] bArr, int i3) {
        this.f645a = 0;
        this.f646b = bArr;
        this.f647d = i3;
    }
}
