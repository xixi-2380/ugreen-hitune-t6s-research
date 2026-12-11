package com.realsil.sdk.bbpro.equalizer;

import androidx.compose.foundation.text.o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25482b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f25483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25488i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25490m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25491n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25492o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f25493p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f25494q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25495r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25496s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25497t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25498u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f25499v;
    public int w;
    public int x;

    public c(int i3, boolean z10, int i10, int i11) {
        this.f25494q = 1;
        this.f25495r = 1;
        this.f25496s = 0;
        this.f25498u = 0;
        this.f25486g = i3;
        this.c = z10;
        this.f25481a = i10;
        this.f25482b = i11;
    }

    public static c a(int i3, byte[] bArr) {
        if (i3 >= 768) {
            return c(bArr);
        }
        return i3 >= 512 ? b(bArr) : a(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c b(byte[] bArr) {
        int i3;
        short s10;
        if (bArr == null || bArr.length < 20) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = byteBufferWrap.get();
        int i10 = byteBufferWrap.get() & 255;
        int i11 = byteBufferWrap.get() & 255;
        short s11 = byteBufferWrap.getShort();
        short s12 = byteBufferWrap.getShort();
        short s13 = byteBufferWrap.getShort();
        short s14 = byteBufferWrap.getShort();
        byte b11 = byteBufferWrap.get();
        short s15 = byteBufferWrap.getShort();
        int i12 = byteBufferWrap.get() & 255;
        int i13 = byteBufferWrap.get() & 255;
        int i14 = byteBufferWrap.get() & 255;
        int i15 = byteBufferWrap.get() & 255;
        int i16 = byteBufferWrap.get() & 255;
        int i17 = byteBufferWrap.get() & 255;
        int i18 = 0;
        if (bArr.length >= 23) {
            s10 = byteBufferWrap.getShort();
            i3 = byteBufferWrap.get() & 255;
        } else {
            i3 = 0;
            s10 = 1;
        }
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        byte b12 = 1;
        while (i19 < 16) {
            int i24 = (s11 >> i19) & 1;
            int i25 = i19;
            byte b13 = b12;
            if (i24 == b13) {
                i20++;
            }
            if (((s12 >> i25) & b13) == b13) {
                i21++;
            }
            if (((s14 >> i25) & b13) == b13) {
                i18++;
            }
            if (((s10 >> i25) & b13) == b13) {
                i22++;
            }
            if (((s13 >> i25) & b13) == b13) {
                i23++;
            }
            b12 = b13;
            i19 = i25 + 1;
        }
        byte b14 = b12;
        return new c(b10 == b14 ? b14 : 0, b11, s15, i10, i12, i20, s11, i13, i21, s12, i14, i18, s14, i15, i22, s10, i3, i11, i16, i23, s13, i17);
    }

    public static c c(byte[] bArr) {
        int i3;
        short s10;
        if (bArr == null || bArr.length < 20) {
            F6.b.i("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = byteBufferWrap.get();
        int i10 = byteBufferWrap.get() & 255;
        int i11 = byteBufferWrap.get() & 255;
        short s11 = byteBufferWrap.getShort();
        short s12 = byteBufferWrap.getShort();
        short s13 = byteBufferWrap.getShort();
        short s14 = byteBufferWrap.getShort();
        byteBufferWrap.get();
        byteBufferWrap.getShort();
        int i12 = byteBufferWrap.get() & 255;
        int i13 = byteBufferWrap.get() & 255;
        int i14 = byteBufferWrap.get() & 255;
        int i15 = byteBufferWrap.get() & 255;
        int i16 = byteBufferWrap.get() & 255;
        int i17 = byteBufferWrap.get() & 255;
        int i18 = 0;
        if (bArr.length >= 23) {
            s10 = byteBufferWrap.getShort();
            i3 = byteBufferWrap.get() & 255;
        } else {
            i3 = 0;
            s10 = 1;
        }
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        for (int i23 = 0; i23 < 16; i23++) {
            if (((s11 >> i23) & 1) == 1) {
                i18++;
            }
            if (((s12 >> i23) & 1) == 1) {
                i19++;
            }
            if (((s14 >> i23) & 1) == 1) {
                i20++;
            }
            if (((s10 >> i23) & 1) == 1) {
                i21++;
            }
            if (((s13 >> i23) & 1) == 1) {
                i22++;
            }
        }
        return new c(b10 == 1, (byte) 3, 3, i10, i12, i18, s11, i13, i19, s12, i14, i20, s14, i15, i21, s10, i3, i11, i16, i22, s13, i17);
    }

    public String toString() {
        Locale locale = Locale.US;
        int i3 = this.f25486g;
        boolean z10 = this.c;
        int i10 = this.f25481a;
        int i11 = this.f25482b;
        StringBuilder sb2 = new StringBuilder("EqBasicInfo{spkActiveMode=");
        sb2.append(i3);
        sb2.append(", state=");
        sb2.append(z10);
        sb2.append(", entryNumber=");
        return o.q(sb2, i10, ", activeIndex=", i11, "}");
    }

    public static c a(byte[] bArr) {
        if (bArr != null && bArr.length >= 4) {
            int i3 = bArr[0] & 255;
            byte b10 = bArr[1];
            return new c(i3, b10 == 1, bArr[2] & 255, bArr[3] & 255);
        }
        F6.b.i("invalid packet");
        return null;
    }

    public c(boolean z10, byte b10, int i3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28) {
        this.c = z10;
        this.f25483d = b10;
        this.f25484e = i3;
        this.f25485f = i10;
        this.f25486g = i11;
        this.f25487h = i12;
        this.f25488i = i13;
        this.j = i14;
        this.k = i15;
        this.f25489l = i16;
        this.f25490m = i17;
        this.f25491n = i18;
        this.f25492o = i19;
        this.f25493p = i20;
        this.f25494q = i21;
        this.f25495r = i22;
        this.f25496s = i23;
        this.f25497t = i24;
        this.f25498u = i25;
        this.f25499v = i26;
        this.w = i27;
        this.x = i28;
    }
}
