package com.caverock.androidsvg;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class G0 implements I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19658b;
    public Serializable c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19657a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19659d = new C1065n();

    public G0(String str) {
        this.f19658b = 0;
        String strTrim = str.trim();
        this.c = strTrim;
        this.f19658b = strTrim.length();
    }

    public static boolean o(int i3) {
        return i3 == 32 || i3 == 10 || i3 == 13 || i3 == 9;
    }

    @Override // com.caverock.androidsvg.I
    public void a(float f10, float f11, float f12, float f13) {
        f((byte) 3);
        l(4);
        float[] fArr = (float[]) this.f19659d;
        int i3 = this.f19658b;
        int i10 = i3 + 1;
        this.f19658b = i10;
        fArr[i3] = f10;
        int i11 = i3 + 2;
        this.f19658b = i11;
        fArr[i10] = f11;
        int i12 = i3 + 3;
        this.f19658b = i12;
        fArr[i11] = f12;
        this.f19658b = i3 + 4;
        fArr[i12] = f13;
    }

    @Override // com.caverock.androidsvg.I
    public void b(float f10, float f11) {
        f((byte) 0);
        l(2);
        float[] fArr = (float[]) this.f19659d;
        int i3 = this.f19658b;
        int i10 = i3 + 1;
        this.f19658b = i10;
        fArr[i3] = f10;
        this.f19658b = i3 + 2;
        fArr[i10] = f11;
    }

    @Override // com.caverock.androidsvg.I
    public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
        f((byte) 2);
        l(6);
        float[] fArr = (float[]) this.f19659d;
        int i3 = this.f19658b;
        int i10 = i3 + 1;
        this.f19658b = i10;
        fArr[i3] = f10;
        int i11 = i3 + 2;
        this.f19658b = i11;
        fArr[i10] = f11;
        int i12 = i3 + 3;
        this.f19658b = i12;
        fArr[i11] = f12;
        int i13 = i3 + 4;
        this.f19658b = i13;
        fArr[i12] = f13;
        int i14 = i3 + 5;
        this.f19658b = i14;
        fArr[i13] = f14;
        this.f19658b = i3 + 6;
        fArr[i14] = f15;
    }

    @Override // com.caverock.androidsvg.I
    public void close() {
        f((byte) 8);
    }

    @Override // com.caverock.androidsvg.I
    public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        f((byte) ((z10 ? 2 : 0) | 4 | (z11 ? 1 : 0)));
        l(5);
        float[] fArr = (float[]) this.f19659d;
        int i3 = this.f19658b;
        int i10 = i3 + 1;
        this.f19658b = i10;
        fArr[i3] = f10;
        int i11 = i3 + 2;
        this.f19658b = i11;
        fArr[i10] = f11;
        int i12 = i3 + 3;
        this.f19658b = i12;
        fArr[i11] = f12;
        int i13 = i3 + 4;
        this.f19658b = i13;
        fArr[i12] = f13;
        this.f19658b = i3 + 5;
        fArr[i13] = f14;
    }

    @Override // com.caverock.androidsvg.I
    public void e(float f10, float f11) {
        f((byte) 1);
        l(2);
        float[] fArr = (float[]) this.f19659d;
        int i3 = this.f19658b;
        int i10 = i3 + 1;
        this.f19658b = i10;
        fArr[i3] = f10;
        this.f19658b = i3 + 2;
        fArr[i10] = f11;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [byte[], java.io.Serializable, java.lang.Object] */
    public void f(byte b10) {
        int i3 = this.f19657a;
        byte[] bArr = (byte[]) this.c;
        if (i3 == bArr.length) {
            ?? r3 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, r3, 0, bArr.length);
            this.c = r3;
        }
        byte[] bArr2 = (byte[]) this.c;
        int i10 = this.f19657a;
        this.f19657a = i10 + 1;
        bArr2[i10] = b10;
    }

    public int g() {
        int i3 = this.f19657a;
        int i10 = this.f19658b;
        if (i3 == i10) {
            return -1;
        }
        int i11 = i3 + 1;
        this.f19657a = i11;
        if (i11 < i10) {
            return ((String) this.c).charAt(i11);
        }
        return -1;
    }

    public Boolean h(Object obj) {
        if (obj == null) {
            return null;
        }
        x();
        int i3 = this.f19657a;
        if (i3 == this.f19658b) {
            return null;
        }
        char cCharAt = ((String) this.c).charAt(i3);
        if (cCharAt != '0' && cCharAt != '1') {
            return null;
        }
        this.f19657a++;
        return Boolean.valueOf(cCharAt == '1');
    }

    public float i(float f10) {
        if (Float.isNaN(f10)) {
            return Float.NaN;
        }
        x();
        return q();
    }

    public boolean j(char c) {
        int i3 = this.f19657a;
        boolean z10 = i3 < this.f19658b && ((String) this.c).charAt(i3) == c;
        if (z10) {
            this.f19657a++;
        }
        return z10;
    }

    public boolean k(String str) {
        int length = str.length();
        int i3 = this.f19657a;
        boolean z10 = i3 <= this.f19658b - length && ((String) this.c).substring(i3, i3 + length).equals(str);
        if (z10) {
            this.f19657a += length;
        }
        return z10;
    }

    public void l(int i3) {
        float[] fArr = (float[]) this.f19659d;
        if (fArr.length < this.f19658b + i3) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.f19659d = fArr2;
        }
    }

    public boolean m() {
        return this.f19657a == this.f19658b;
    }

    public void n(I i3) {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f19657a; i11++) {
            byte b10 = ((byte[]) this.c)[i11];
            if (b10 == 0) {
                float[] fArr = (float[]) this.f19659d;
                int i12 = i10 + 1;
                float f10 = fArr[i10];
                i10 += 2;
                i3.b(f10, fArr[i12]);
            } else if (b10 == 1) {
                float[] fArr2 = (float[]) this.f19659d;
                int i13 = i10 + 1;
                float f11 = fArr2[i10];
                i10 += 2;
                i3.e(f11, fArr2[i13]);
            } else if (b10 == 2) {
                float[] fArr3 = (float[]) this.f19659d;
                i3.c(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3], fArr3[i10 + 4], fArr3[i10 + 5]);
                i10 += 6;
            } else if (b10 == 3) {
                float[] fArr4 = (float[]) this.f19659d;
                float f12 = fArr4[i10];
                float f13 = fArr4[i10 + 1];
                int i14 = i10 + 3;
                float f14 = fArr4[i10 + 2];
                i10 += 4;
                i3.a(f12, f13, f14, fArr4[i14]);
            } else if (b10 != 8) {
                boolean z10 = (b10 & 2) != 0;
                boolean z11 = (b10 & 1) != 0;
                float[] fArr5 = (float[]) this.f19659d;
                i3.d(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], z10, z11, fArr5[i10 + 3], fArr5[i10 + 4]);
                i10 += 5;
            } else {
                i3.close();
            }
        }
    }

    public Integer p() {
        int i3 = this.f19657a;
        if (i3 == this.f19658b) {
            return null;
        }
        String str = (String) this.c;
        this.f19657a = i3 + 1;
        return Integer.valueOf(str.charAt(i3));
    }

    public float q() {
        C1065n c1065n = (C1065n) this.f19659d;
        float fA = c1065n.a(this.f19657a, this.f19658b, (String) this.c);
        if (!Float.isNaN(fA)) {
            this.f19657a = c1065n.f19787a;
        }
        return fA;
    }

    public B r() {
        float fQ = q();
        if (Float.isNaN(fQ)) {
            return null;
        }
        SVG$Unit sVG$UnitV = v();
        return sVG$UnitV == null ? new B(fQ, SVG$Unit.px) : new B(fQ, sVG$UnitV);
    }

    public String s() {
        String str = (String) this.c;
        if (m()) {
            return null;
        }
        int i3 = this.f19657a;
        char cCharAt = str.charAt(i3);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        int iG = g();
        while (iG != -1 && iG != cCharAt) {
            iG = g();
        }
        if (iG == -1) {
            this.f19657a = i3;
            return null;
        }
        int i10 = this.f19657a;
        this.f19657a = i10 + 1;
        return str.substring(i3 + 1, i10);
    }

    public String t() {
        return u(' ', false);
    }

    public String u(char c, boolean z10) {
        String str = (String) this.c;
        if (m()) {
            return null;
        }
        char cCharAt = str.charAt(this.f19657a);
        if ((!z10 && o(cCharAt)) || cCharAt == c) {
            return null;
        }
        int i3 = this.f19657a;
        int iG = g();
        while (iG != -1 && iG != c && (z10 || !o(iG))) {
            iG = g();
        }
        return str.substring(i3, this.f19657a);
    }

    public SVG$Unit v() {
        String str = (String) this.c;
        if (m()) {
            return null;
        }
        if (str.charAt(this.f19657a) == '%') {
            this.f19657a++;
            return SVG$Unit.percent;
        }
        int i3 = this.f19657a;
        if (i3 > this.f19658b - 2) {
            return null;
        }
        try {
            SVG$Unit sVG$UnitValueOf = SVG$Unit.valueOf(str.substring(i3, i3 + 2).toLowerCase(Locale.US));
            this.f19657a += 2;
            return sVG$UnitValueOf;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public float w() {
        x();
        C1065n c1065n = (C1065n) this.f19659d;
        float fA = c1065n.a(this.f19657a, this.f19658b, (String) this.c);
        if (!Float.isNaN(fA)) {
            this.f19657a = c1065n.f19787a;
        }
        return fA;
    }

    public boolean x() {
        y();
        int i3 = this.f19657a;
        if (i3 == this.f19658b || ((String) this.c).charAt(i3) != ',') {
            return false;
        }
        this.f19657a++;
        y();
        return true;
    }

    public void y() {
        while (true) {
            int i3 = this.f19657a;
            if (i3 >= this.f19658b || !o(((String) this.c).charAt(i3))) {
                return;
            } else {
                this.f19657a++;
            }
        }
    }
}
