package C4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f642b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f644e;

    public v() {
        this.f641a = 0;
        this.f642b = G.f579f;
    }

    public void a() {
        int i3;
        int i10;
        switch (this.f641a) {
            case 0:
                int i11 = this.c;
                AbstractC0166a.i(i11 >= 0 && (i11 < (i3 = this.f644e) || (i11 == i3 && this.f643d == 0)));
                break;
            default:
                int i12 = this.f643d;
                AbstractC0166a.i(i12 >= 0 && (i12 < (i10 = this.c) || (i12 == i10 && this.f644e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.f644e - this.c) * 8) - this.f643d;
    }

    public void c() {
        if (this.f643d == 0) {
            return;
        }
        this.f643d = 0;
        this.c++;
        a();
    }

    public boolean d(int i3) {
        int i10 = this.f643d;
        int i11 = i3 / 8;
        int i12 = i10 + i11;
        int i13 = (this.f644e + i3) - (i11 * 8);
        if (i13 > 7) {
            i12++;
            i13 -= 8;
        }
        while (true) {
            i10++;
            if (i10 > i12 || i12 >= this.c) {
                break;
            }
            if (o(i10)) {
                i12++;
                i10 += 2;
            }
        }
        int i14 = this.c;
        if (i12 >= i14) {
            return i12 == i14 && i13 == 0;
        }
        return true;
    }

    public boolean e() {
        int i3 = this.f643d;
        int i10 = this.f644e;
        int i11 = 0;
        while (this.f643d < this.c && !g()) {
            i11++;
        }
        boolean z10 = this.f643d == this.c;
        this.f643d = i3;
        this.f644e = i10;
        return !z10 && d((i11 * 2) + 1);
    }

    public int f() {
        AbstractC0166a.i(this.f643d == 0);
        return this.c;
    }

    public boolean g() {
        switch (this.f641a) {
            case 0:
                boolean z10 = (this.f642b[this.c] & (128 >> this.f643d)) != 0;
                p();
                return z10;
            case 1:
                boolean z11 = (this.f642b[this.f643d] & (128 >> this.f644e)) != 0;
                p();
                return z11;
            default:
                boolean z12 = (((this.f642b[this.f643d] & 255) >> this.f644e) & 1) == 1;
                q(1);
                return z12;
        }
    }

    public int h(int i3) {
        switch (this.f641a) {
            case 0:
                if (i3 == 0) {
                    return 0;
                }
                this.f643d += i3;
                int i10 = 0;
                while (true) {
                    int i11 = this.f643d;
                    if (i11 <= 8) {
                        byte[] bArr = this.f642b;
                        int i12 = this.c;
                        int i13 = ((-1) >>> (32 - i3)) & (i10 | ((bArr[i12] & 255) >> (8 - i11)));
                        if (i11 == 8) {
                            this.f643d = 0;
                            this.c = i12 + 1;
                        }
                        a();
                        return i13;
                    }
                    int i14 = i11 - 8;
                    this.f643d = i14;
                    byte[] bArr2 = this.f642b;
                    int i15 = this.c;
                    this.c = i15 + 1;
                    i10 |= (bArr2[i15] & 255) << i14;
                }
                break;
            case 1:
                this.f644e += i3;
                int i16 = 0;
                while (true) {
                    int i17 = this.f644e;
                    int i18 = 2;
                    if (i17 <= 8) {
                        byte[] bArr3 = this.f642b;
                        int i19 = this.f643d;
                        int i20 = ((-1) >>> (32 - i3)) & (i16 | ((bArr3[i19] & 255) >> (8 - i17)));
                        if (i17 == 8) {
                            this.f644e = 0;
                            this.f643d = i19 + (o(i19 + 1) ? 2 : 1);
                        }
                        a();
                        return i20;
                    }
                    int i21 = i17 - 8;
                    this.f644e = i21;
                    byte[] bArr4 = this.f642b;
                    int i22 = this.f643d;
                    i16 |= (bArr4[i22] & 255) << i21;
                    if (!o(i22 + 1)) {
                        i18 = 1;
                    }
                    this.f643d = i22 + i18;
                }
                break;
            default:
                int i23 = this.f643d;
                int iMin = Math.min(i3, 8 - this.f644e);
                byte[] bArr5 = this.f642b;
                int i24 = i23 + 1;
                int i25 = ((bArr5[i23] & 255) >> this.f644e) & (255 >> (8 - iMin));
                while (iMin < i3) {
                    i25 |= (bArr5[i24] & 255) << iMin;
                    iMin += 8;
                    i24++;
                }
                int i26 = i25 & ((-1) >>> (32 - i3));
                q(i3);
                return i26;
        }
    }

    public void i(int i3, byte[] bArr) {
        int i10 = i3 >> 3;
        for (int i11 = 0; i11 < i10; i11++) {
            byte[] bArr2 = this.f642b;
            int i12 = this.c;
            int i13 = i12 + 1;
            this.c = i13;
            byte b10 = bArr2[i12];
            int i14 = this.f643d;
            byte b11 = (byte) (b10 << i14);
            bArr[i11] = b11;
            bArr[i11] = (byte) (((255 & bArr2[i13]) >> (8 - i14)) | b11);
        }
        int i15 = i3 & 7;
        if (i15 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i10] & (255 >> i15));
        bArr[i10] = b12;
        int i16 = this.f643d;
        if (i16 + i15 > 8) {
            byte[] bArr3 = this.f642b;
            int i17 = this.c;
            this.c = i17 + 1;
            bArr[i10] = (byte) (b12 | ((bArr3[i17] & 255) << i16));
            this.f643d = i16 - 8;
        }
        int i18 = this.f643d + i15;
        this.f643d = i18;
        byte[] bArr4 = this.f642b;
        int i19 = this.c;
        bArr[i10] = (byte) (((byte) (((255 & bArr4[i19]) >> (8 - i18)) << (8 - i15))) | bArr[i10]);
        if (i18 == 8) {
            this.f643d = 0;
            this.c = i19 + 1;
        }
        a();
    }

    public void j(int i3, byte[] bArr) {
        AbstractC0166a.i(this.f643d == 0);
        System.arraycopy(this.f642b, this.c, bArr, 0, i3);
        this.c += i3;
        a();
    }

    public int k() {
        int i3 = 0;
        while (!g()) {
            i3++;
        }
        return ((1 << i3) - 1) + (i3 > 0 ? h(i3) : 0);
    }

    public int l() {
        int iK = k();
        return ((iK + 1) / 2) * (iK % 2 == 0 ? -1 : 1);
    }

    public void m(int i3, byte[] bArr) {
        this.f642b = bArr;
        this.c = 0;
        this.f643d = 0;
        this.f644e = i3;
    }

    public void n(int i3) {
        int i10 = i3 / 8;
        this.c = i10;
        this.f643d = i3 - (i10 * 8);
        a();
    }

    public boolean o(int i3) {
        if (2 > i3 || i3 >= this.c) {
            return false;
        }
        byte[] bArr = this.f642b;
        return bArr[i3] == 3 && bArr[i3 + (-2)] == 0 && bArr[i3 - 1] == 0;
    }

    public void p() {
        switch (this.f641a) {
            case 0:
                int i3 = this.f643d + 1;
                this.f643d = i3;
                if (i3 == 8) {
                    this.f643d = 0;
                    this.c++;
                }
                a();
                break;
            default:
                int i10 = this.f644e + 1;
                this.f644e = i10;
                if (i10 == 8) {
                    this.f644e = 0;
                    int i11 = this.f643d;
                    this.f643d = i11 + (o(i11 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public void q(int i3) {
        int i10;
        switch (this.f641a) {
            case 0:
                int i11 = i3 / 8;
                int i12 = this.c + i11;
                this.c = i12;
                int i13 = (i3 - (i11 * 8)) + this.f643d;
                this.f643d = i13;
                if (i13 > 7) {
                    this.c = i12 + 1;
                    this.f643d = i13 - 8;
                }
                a();
                break;
            case 1:
                int i14 = this.f643d;
                int i15 = i3 / 8;
                int i16 = i14 + i15;
                this.f643d = i16;
                int i17 = (i3 - (i15 * 8)) + this.f644e;
                this.f644e = i17;
                if (i17 > 7) {
                    this.f643d = i16 + 1;
                    this.f644e = i17 - 8;
                }
                while (true) {
                    i14++;
                    if (i14 > this.f643d) {
                        a();
                        break;
                    } else if (o(i14)) {
                        this.f643d++;
                        i14 += 2;
                    }
                }
                break;
            default:
                int i18 = i3 / 8;
                int i19 = this.f643d + i18;
                this.f643d = i19;
                int i20 = (i3 - (i18 * 8)) + this.f644e;
                this.f644e = i20;
                boolean z10 = true;
                if (i20 > 7) {
                    this.f643d = i19 + 1;
                    this.f644e = i20 - 8;
                }
                int i21 = this.f643d;
                if (i21 < 0 || (i21 >= (i10 = this.c) && (i21 != i10 || this.f644e != 0))) {
                    z10 = false;
                }
                AbstractC0166a.i(z10);
                break;
        }
    }

    public void r(int i3) {
        AbstractC0166a.i(this.f643d == 0);
        this.c += i3;
        a();
    }

    public v(byte[] bArr, int i3, int i10) {
        this.f641a = 1;
        this.f642b = bArr;
        this.f643d = i3;
        this.c = i10;
        this.f644e = 0;
        a();
    }

    public v(byte[] bArr) {
        this.f641a = 2;
        this.f642b = bArr;
        this.c = bArr.length;
    }

    public v(byte[] bArr, int i3) {
        this.f641a = 0;
        this.f642b = bArr;
        this.f644e = i3;
    }

    public v(int i3, int i10) {
        this.f641a = 3;
        this.c = i3;
        this.f643d = i10;
        this.f642b = new byte[(i10 * 2) - 1];
        this.f644e = 0;
    }
}
