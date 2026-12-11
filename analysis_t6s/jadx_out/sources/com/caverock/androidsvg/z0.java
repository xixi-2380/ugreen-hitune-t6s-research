package com.caverock.androidsvg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.luck.picture.lib.config.FileSizeUnit;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static HashSet f19852g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f19853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p0 f19854b;
    public x0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Stack f19855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Stack f19856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Stack f19857f;

    public static Path A(K k) {
        Path path = new Path();
        float[] fArr = k.f19677o;
        path.moveTo(fArr[0], fArr[1]);
        int i3 = 2;
        while (true) {
            float[] fArr2 = k.f19677o;
            if (i3 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i3], fArr2[i3 + 1]);
            i3 += 2;
        }
        if (k instanceof L) {
            path.close();
        }
        if (k.f19735h == null) {
            k.f19735h = c(path);
        }
        return path;
    }

    public static void N(x0 x0Var, boolean z10, Z z11) {
        int i3;
        P p3 = x0Var.f19842a;
        float fFloatValue = (z10 ? p3.f19700d : p3.f19702f).floatValue();
        if (z11 instanceof C1069s) {
            i3 = ((C1069s) z11).f19813a;
        } else if (!(z11 instanceof C1070t)) {
            return;
        } else {
            i3 = x0Var.f19842a.f19708n.f19813a;
        }
        int i10 = i(fFloatValue, i3);
        if (z10) {
            x0Var.f19844d.setColor(i10);
        } else {
            x0Var.f19845e.setColor(i10);
        }
    }

    public static void a(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, I i3) {
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == CropImageView.DEFAULT_ASPECT_RATIO || f13 == CropImageView.DEFAULT_ASPECT_RATIO) {
            i3.e(f15, f16);
            return;
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        double radians = Math.toRadians(((double) f14) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d10 = ((double) (f10 - f15)) / 2.0d;
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = (dSin * d11) + (dCos * d10);
        double d13 = (dCos * d11) + ((-dSin) * d10);
        double d14 = fAbs * fAbs;
        double d15 = fAbs2 * fAbs2;
        double d16 = d12 * d12;
        double d17 = d13 * d13;
        double d18 = (d17 / d15) + (d16 / d14);
        if (d18 > 0.99999d) {
            double dSqrt = Math.sqrt(d18) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d14 = fAbs * fAbs;
            d15 = fAbs2 * fAbs2;
        }
        double d19 = z10 == z11 ? -1.0d : 1.0d;
        double d20 = d14 * d15;
        double d21 = d14 * d17;
        double d22 = d15 * d16;
        double d23 = ((d20 - d21) - d22) / (d21 + d22);
        if (d23 < 0.0d) {
            d23 = 0.0d;
        }
        double dSqrt2 = Math.sqrt(d23) * d19;
        double d24 = fAbs;
        double d25 = fAbs2;
        double d26 = ((d24 * d13) / d25) * dSqrt2;
        double d27 = dSqrt2 * (-((d25 * d12) / d24));
        double d28 = ((dCos * d26) - (dSin * d27)) + (((double) (f10 + f15)) / 2.0d);
        double d29 = (dCos * d27) + (dSin * d26) + (((double) (f11 + f16)) / 2.0d);
        double d30 = (d12 - d26) / d24;
        double d31 = (d13 - d27) / d25;
        double d32 = ((-d12) - d26) / d24;
        double d33 = ((-d13) - d27) / d25;
        double d34 = (d31 * d31) + (d30 * d30);
        double dAcos = Math.acos(d30 / Math.sqrt(d34)) * (d31 < 0.0d ? -1.0d : 1.0d);
        double dSqrt3 = Math.sqrt(((d33 * d33) + (d32 * d32)) * d34);
        double d35 = (d31 * d33) + (d30 * d32);
        double d36 = d35 / dSqrt3;
        double dAcos2 = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * (d36 < -1.0d ? 3.141592653589793d : d36 > 1.0d ? 0.0d : Math.acos(d36));
        if (!z11 && dAcos2 > 0.0d) {
            dAcos2 -= 6.283185307179586d;
        } else if (z11 && dAcos2 < 0.0d) {
            dAcos2 += 6.283185307179586d;
        }
        double d37 = dAcos2 % 6.283185307179586d;
        double d38 = dAcos % 6.283185307179586d;
        int iCeil = (int) Math.ceil((Math.abs(d37) * 2.0d) / 3.141592653589793d);
        double d39 = d37 / ((double) iCeil);
        double d40 = d39 / 2.0d;
        double dSin2 = (Math.sin(d40) * 1.3333333333333333d) / (Math.cos(d40) + 1.0d);
        int i10 = iCeil * 6;
        float[] fArr = new float[i10];
        int i11 = 0;
        int i12 = 0;
        while (i11 < iCeil) {
            double d41 = d38;
            double d42 = (((double) i11) * d39) + d41;
            double dCos2 = Math.cos(d42);
            double dSin3 = Math.sin(d42);
            int i13 = i11;
            int i14 = i12;
            fArr[i14] = (float) (dCos2 - (dSin2 * dSin3));
            fArr[i12 + 1] = (float) ((dCos2 * dSin2) + dSin3);
            double d43 = d42 + d39;
            double dCos3 = Math.cos(d43);
            double dSin4 = Math.sin(d43);
            fArr[i14 + 2] = (float) ((dSin2 * dSin4) + dCos3);
            fArr[i14 + 3] = (float) (dSin4 - (dSin2 * dCos3));
            fArr[i14 + 4] = (float) dCos3;
            i12 = i14 + 6;
            fArr[i14 + 5] = (float) dSin4;
            i11 = i13 + 1;
            d38 = d41;
            iCeil = iCeil;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f14);
        matrix.postTranslate((float) d28, (float) d29);
        matrix.mapPoints(fArr);
        fArr[i10 - 2] = f15;
        fArr[i10 - 1] = f16;
        for (int i15 = 0; i15 < i10; i15 += 6) {
            i3.c(fArr[i15], fArr[i15 + 1], fArr[i15 + 2], fArr[i15 + 3], fArr[i15 + 4], fArr[i15 + 5]);
        }
    }

    public static F.b c(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new F.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r1 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix e(F.b r9, F.b r10, com.caverock.androidsvg.C1066o r11) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r11 == 0) goto L91
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = r11.f19794a
            if (r1 != 0) goto Ld
            goto L91
        Ld:
            float r2 = r9.f1548d
            float r3 = r10.f1548d
            float r2 = r2 / r3
            float r3 = r9.f1549e
            float r4 = r10.f1549e
            float r3 = r3 / r4
            float r4 = r10.f1547b
            float r4 = -r4
            float r5 = r10.c
            float r5 = -r5
            com.caverock.androidsvg.o r6 = com.caverock.androidsvg.C1066o.c
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L33
            float r10 = r9.f1547b
            float r9 = r9.c
            r0.preTranslate(r10, r9)
            r0.preScale(r2, r3)
            r0.preTranslate(r4, r5)
            return r0
        L33:
            com.caverock.androidsvg.PreserveAspectRatio$Scale r11 = r11.f19795b
            com.caverock.androidsvg.PreserveAspectRatio$Scale r6 = com.caverock.androidsvg.PreserveAspectRatio$Scale.slice
            if (r11 != r6) goto L3e
            float r11 = java.lang.Math.max(r2, r3)
            goto L42
        L3e:
            float r11 = java.lang.Math.min(r2, r3)
        L42:
            float r2 = r9.f1548d
            float r2 = r2 / r11
            float r3 = r9.f1549e
            float r3 = r3 / r11
            int[] r6 = com.caverock.androidsvg.q0.f19802a
            int r7 = r1.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L5b;
                case 2: goto L5b;
                case 3: goto L5b;
                case 4: goto L56;
                case 5: goto L56;
                case 6: goto L56;
                default: goto L55;
            }
        L55:
            goto L60
        L56:
            float r7 = r10.f1548d
            float r7 = r7 - r2
        L59:
            float r4 = r4 - r7
            goto L60
        L5b:
            float r7 = r10.f1548d
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L59
        L60:
            int r1 = r1.ordinal()
            r1 = r6[r1]
            r2 = 2
            if (r1 == r2) goto L7f
            r2 = 3
            if (r1 == r2) goto L7a
            r2 = 5
            if (r1 == r2) goto L7f
            r2 = 6
            if (r1 == r2) goto L7a
            r2 = 7
            if (r1 == r2) goto L7f
            r2 = 8
            if (r1 == r2) goto L7a
            goto L84
        L7a:
            float r10 = r10.f1549e
            float r10 = r10 - r3
        L7d:
            float r5 = r5 - r10
            goto L84
        L7f:
            float r10 = r10.f1549e
            float r10 = r10 - r3
            float r10 = r10 / r8
            goto L7d
        L84:
            float r10 = r9.f1547b
            float r9 = r9.c
            r0.preTranslate(r10, r9)
            r0.preScale(r11, r11)
            r0.preTranslate(r4, r5)
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.z0.e(F.b, F.b, com.caverock.androidsvg.o):android.graphics.Matrix");
    }

    public static Typeface h(String str, Integer num, SVG$Style$FontStyle sVG$Style$FontStyle) {
        int i3;
        boolean z10 = sVG$Style$FontStyle == SVG$Style$FontStyle.Italic;
        if (num.intValue() > 500) {
            i3 = z10 ? 3 : 1;
        } else {
            i3 = z10 ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i3);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i3);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i3);
            case "serif":
                return Typeface.create(Typeface.SERIF, i3);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i3);
            default:
                return null;
        }
    }

    public static int i(float f10, int i3) {
        int i10 = 255;
        int iRound = Math.round(((i3 >> 24) & 255) * f10);
        if (iRound < 0) {
            i10 = 0;
        } else if (iRound <= 255) {
            i10 = iRound;
        }
        return (i10 << 24) | (i3 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND);
    }

    public static void o(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static void q(AbstractC1073w abstractC1073w, String str) {
        W wD = abstractC1073w.f19744a.d(str);
        if (wD == null) {
            Log.w("SVGAndroidRenderer", "Gradient reference '" + str + "' not found");
            return;
        }
        if (!(wD instanceof AbstractC1073w)) {
            o("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (wD == abstractC1073w) {
            o("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        AbstractC1073w abstractC1073w2 = (AbstractC1073w) wD;
        if (abstractC1073w.f19831i == null) {
            abstractC1073w.f19831i = abstractC1073w2.f19831i;
        }
        if (abstractC1073w.j == null) {
            abstractC1073w.j = abstractC1073w2.j;
        }
        if (abstractC1073w.k == null) {
            abstractC1073w.k = abstractC1073w2.k;
        }
        if (abstractC1073w.f19830h.isEmpty()) {
            abstractC1073w.f19830h = abstractC1073w2.f19830h;
        }
        try {
            if (abstractC1073w instanceof X) {
                X x = (X) abstractC1073w;
                X x8 = (X) wD;
                if (x.f19740m == null) {
                    x.f19740m = x8.f19740m;
                }
                if (x.f19741n == null) {
                    x.f19741n = x8.f19741n;
                }
                if (x.f19742o == null) {
                    x.f19742o = x8.f19742o;
                }
                if (x.f19743p == null) {
                    x.f19743p = x8.f19743p;
                }
            } else {
                r((C1046b0) abstractC1073w, (C1046b0) wD);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = abstractC1073w2.f19832l;
        if (str2 != null) {
            q(abstractC1073w, str2);
        }
    }

    public static void r(C1046b0 c1046b0, C1046b0 c1046b1) {
        if (c1046b0.f19751m == null) {
            c1046b0.f19751m = c1046b1.f19751m;
        }
        if (c1046b0.f19752n == null) {
            c1046b0.f19752n = c1046b1.f19752n;
        }
        if (c1046b0.f19753o == null) {
            c1046b0.f19753o = c1046b1.f19753o;
        }
        if (c1046b0.f19754p == null) {
            c1046b0.f19754p = c1046b1.f19754p;
        }
        if (c1046b0.f19755q == null) {
            c1046b0.f19755q = c1046b1.f19755q;
        }
    }

    public static void s(J j, String str) {
        W wD = j.f19744a.d(str);
        if (wD == null) {
            Log.w("SVGAndroidRenderer", "Pattern reference '" + str + "' not found");
            return;
        }
        if (!(wD instanceof J)) {
            o("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (wD == j) {
            o("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        J j2 = (J) wD;
        if (j.f19670p == null) {
            j.f19670p = j2.f19670p;
        }
        if (j.f19671q == null) {
            j.f19671q = j2.f19671q;
        }
        if (j.f19672r == null) {
            j.f19672r = j2.f19672r;
        }
        if (j.f19673s == null) {
            j.f19673s = j2.f19673s;
        }
        if (j.f19674t == null) {
            j.f19674t = j2.f19674t;
        }
        if (j.f19675u == null) {
            j.f19675u = j2.f19675u;
        }
        if (j.f19676v == null) {
            j.f19676v = j2.f19676v;
        }
        if (j.f19732i.isEmpty()) {
            j.f19732i = j2.f19732i;
        }
        if (j.f19756o == null) {
            j.f19756o = j2.f19756o;
        }
        if (j.f19748n == null) {
            j.f19748n = j2.f19748n;
        }
        String str2 = j2.w;
        if (str2 != null) {
            s(j, str2);
        }
    }

    public static boolean x(P p3, long j) {
        return (p3.f19698a & j) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    public final Path B(M m2) {
        float fE;
        float f10;
        float fMin;
        B b10;
        float fE2;
        B b11;
        float f11;
        float fE3;
        float f12;
        float f13;
        float f14;
        Path path;
        B b12 = m2.f19682s;
        if (b12 == null && m2.f19683t == null) {
            fE = 0.0f;
        } else {
            if (b12 != null) {
                if (m2.f19683t == null) {
                    fE = b12.e(this);
                } else {
                    fE = b12.e(this);
                    f10 = m2.f19683t.f(this);
                }
                fMin = Math.min(fE, m2.f19680q.e(this) / 2.0f);
                float fMin2 = Math.min(f10, m2.f19681r.f(this) / 2.0f);
                b10 = m2.f19678o;
                if (b10 != null) {
                    fE2 = b10.e(this);
                } else {
                    fE2 = 0.0f;
                }
                b11 = m2.f19679p;
                if (b11 != null) {
                    f11 = b11.f(this);
                } else {
                    f11 = 0.0f;
                }
                fE3 = m2.f19680q.e(this);
                f12 = m2.f19681r.f(this);
                if (m2.f19735h == null) {
                    m2.f19735h = new F.b(fE2, f11, fE3, f12);
                }
                f13 = fE3 + fE2;
                f14 = f11 + f12;
                path = new Path();
                if (fMin != CropImageView.DEFAULT_ASPECT_RATIO || fMin2 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    path.moveTo(fE2, f11);
                    path.lineTo(f13, f11);
                    path.lineTo(f13, f14);
                    path.lineTo(fE2, f14);
                    path.lineTo(fE2, f11);
                } else {
                    float f15 = fMin * 0.5522848f;
                    float f16 = 0.5522848f * fMin2;
                    float f17 = f11 + fMin2;
                    path.moveTo(fE2, f17);
                    float f18 = f17 - f16;
                    float f19 = fE2 + fMin;
                    float f20 = f19 - f15;
                    path.cubicTo(fE2, f18, f20, f11, f19, f11);
                    float f21 = f13 - fMin;
                    path.lineTo(f21, f11);
                    float f22 = f21 + f15;
                    path.cubicTo(f22, f11, f13, f18, f13, f17);
                    float f23 = f14 - fMin2;
                    path.lineTo(f13, f23);
                    float f24 = f23 + f16;
                    path.cubicTo(f13, f24, f22, f14, f21, f14);
                    path.lineTo(f19, f14);
                    float f25 = fE2;
                    path.cubicTo(f20, f14, f25, f24, fE2, f23);
                    path.lineTo(f25, f17);
                }
                path.close();
                return path;
            }
            fE = m2.f19683t.f(this);
        }
        f10 = fE;
        fMin = Math.min(fE, m2.f19680q.e(this) / 2.0f);
        float fMin3 = Math.min(f10, m2.f19681r.f(this) / 2.0f);
        b10 = m2.f19678o;
        if (b10 != null) {
            fE2 = b10.e(this);
        } else {
            fE2 = 0.0f;
        }
        b11 = m2.f19679p;
        if (b11 != null) {
            f11 = b11.f(this);
        } else {
            f11 = 0.0f;
        }
        fE3 = m2.f19680q.e(this);
        f12 = m2.f19681r.f(this);
        if (m2.f19735h == null) {
            m2.f19735h = new F.b(fE2, f11, fE3, f12);
        }
        f13 = fE3 + fE2;
        f14 = f11 + f12;
        path = new Path();
        if (fMin != CropImageView.DEFAULT_ASPECT_RATIO) {
            path.moveTo(fE2, f11);
            path.lineTo(f13, f11);
            path.lineTo(f13, f14);
            path.lineTo(fE2, f14);
            path.lineTo(fE2, f11);
        } else {
            path.moveTo(fE2, f11);
            path.lineTo(f13, f11);
            path.lineTo(f13, f14);
            path.lineTo(fE2, f14);
            path.lineTo(fE2, f11);
        }
        path.close();
        return path;
    }

    public final F.b C(B b10, B b11, B b12, B b13) {
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fE = b10 != null ? b10.e(this) : 0.0f;
        if (b11 != null) {
            f10 = b11.f(this);
        }
        x0 x0Var = this.c;
        F.b bVar = x0Var.f19847g;
        if (bVar == null) {
            bVar = x0Var.f19846f;
        }
        return new F.b(fE, f10, b12 != null ? b12.e(this) : bVar.f1548d, b13 != null ? b13.f(this) : bVar.f1549e);
    }

    public final Path D(V v3, boolean z10) {
        Path pathA;
        Path pathB;
        this.f19855d.push(this.c);
        x0 x0Var = new x0(this.c);
        this.c = x0Var;
        T(x0Var, v3);
        if (!k() || !V()) {
            this.c = (x0) this.f19855d.pop();
            return null;
        }
        if (v3 instanceof n0) {
            if (!z10) {
                o("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            n0 n0Var = (n0) v3;
            W wD = v3.f19744a.d(n0Var.f19788o);
            if (wD == null) {
                o("Use reference '%s' not found", n0Var.f19788o);
                this.c = (x0) this.f19855d.pop();
                return null;
            }
            if (!(wD instanceof V)) {
                this.c = (x0) this.f19855d.pop();
                return null;
            }
            pathA = D((V) wD, false);
            if (pathA != null) {
                if (n0Var.f19735h == null) {
                    n0Var.f19735h = c(pathA);
                }
                Matrix matrix = n0Var.f19849n;
                if (matrix != null) {
                    pathA.transform(matrix);
                }
                if (this.c.f19842a.f19689E != null && (pathB = b(v3, v3.f19735h)) != null) {
                    pathA.op(pathB, Path.Op.INTERSECT);
                }
                this.c = (x0) this.f19855d.pop();
                return pathA;
            }
            return null;
        }
        if (v3 instanceof AbstractC1074x) {
            AbstractC1074x abstractC1074x = (AbstractC1074x) v3;
            if (v3 instanceof H) {
                t0 t0Var = new t0(((H) v3).f19660o);
                F.b bVar = v3.f19735h;
                Path path = t0Var.f19819a;
                if (bVar == null) {
                    v3.f19735h = c(path);
                }
                pathA = path;
            } else if (v3 instanceof M) {
                pathA = B((M) v3);
            } else if (v3 instanceof C1068q) {
                pathA = y((C1068q) v3);
            } else if (v3 instanceof C1072v) {
                pathA = z((C1072v) v3);
            } else {
                pathA = v3 instanceof K ? A((K) v3) : null;
            }
            if (pathA != null) {
                if (abstractC1074x.f19735h == null) {
                    abstractC1074x.f19735h = c(pathA);
                }
                Matrix matrix2 = abstractC1074x.f19841n;
                if (matrix2 != null) {
                    pathA.transform(matrix2);
                }
                pathA.setFillType(w());
            }
            return null;
        }
        if (!(v3 instanceof C1058h0)) {
            o("Invalid %s element found in clipPath definition", v3.n());
            return null;
        }
        C1058h0 c1058h0 = (C1058h0) v3;
        ArrayList arrayList = c1058h0.f19780n;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fE = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((B) c1058h0.f19780n.get(0)).e(this);
        ArrayList arrayList2 = c1058h0.f19781o;
        float f11 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((B) c1058h0.f19781o.get(0)).f(this);
        ArrayList arrayList3 = c1058h0.f19782p;
        float fE2 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((B) c1058h0.f19782p.get(0)).e(this);
        ArrayList arrayList4 = c1058h0.f19783q;
        if (arrayList4 != null && arrayList4.size() != 0) {
            f10 = ((B) c1058h0.f19783q.get(0)).f(this);
        }
        if (this.c.f19842a.f19715u != SVG$Style$TextAnchor.Start) {
            float fD = d(c1058h0);
            if (this.c.f19842a.f19715u == SVG$Style$TextAnchor.Middle) {
                fD /= 2.0f;
            }
            fE -= fD;
        }
        if (c1058h0.f19735h == null) {
            w0 w0Var = new w0(this, fE, f11);
            n(c1058h0, w0Var);
            RectF rectF = (RectF) w0Var.f19837i;
            c1058h0.f19735h = new F.b(rectF.left, rectF.top, rectF.width(), ((RectF) w0Var.f19837i).height());
        }
        Path path2 = new Path();
        n(c1058h0, new w0(this, fE + fE2, f11 + f10, path2));
        Matrix matrix3 = c1058h0.f19767r;
        if (matrix3 != null) {
            path2.transform(matrix3);
        }
        path2.setFillType(w());
        pathA = path2;
        if (this.c.f19842a.f19689E != null) {
            pathA.op(pathB, Path.Op.INTERSECT);
        }
        this.c = (x0) this.f19855d.pop();
        return pathA;
    }

    public final void E(F.b bVar) {
        Canvas canvas = this.f19853a;
        if (this.c.f19842a.f19691G != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0.2127f, 0.7151f, 0.0722f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO})));
            canvas.saveLayer(null, paint2, 31);
            E e10 = (E) this.f19854b.d(this.c.f19842a.f19691G);
            L(e10, bVar);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint3, 31);
            L(e10, bVar);
            canvas.restore();
            canvas.restore();
        }
        O();
    }

    public final boolean F() {
        W wD;
        int i3 = 0;
        if (this.c.f19842a.f19707m.floatValue() >= 1.0f && this.c.f19842a.f19691G == null) {
            return false;
        }
        Canvas canvas = this.f19853a;
        int iFloatValue = (int) (this.c.f19842a.f19707m.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i3 = 255;
            if (iFloatValue <= 255) {
                i3 = iFloatValue;
            }
        }
        canvas.saveLayerAlpha(null, i3, 31);
        this.f19855d.push(this.c);
        x0 x0Var = new x0(this.c);
        this.c = x0Var;
        String str = x0Var.f19842a.f19691G;
        if (str != null && ((wD = this.f19854b.d(str)) == null || !(wD instanceof E))) {
            o("Mask reference '%s' not found", this.c.f19842a.f19691G);
            this.c.f19842a.f19691G = null;
        }
        return true;
    }

    public final void G(Q q3, F.b bVar, F.b bVar2, C1066o c1066o) {
        Canvas canvas = this.f19853a;
        if (bVar.f1548d == CropImageView.DEFAULT_ASPECT_RATIO || bVar.f1549e == CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        if (c1066o == null && (c1066o = q3.f19748n) == null) {
            c1066o = C1066o.f19793d;
        }
        T(this.c, q3);
        if (k()) {
            x0 x0Var = this.c;
            x0Var.f19846f = bVar;
            if (!x0Var.f19842a.f19716v.booleanValue()) {
                F.b bVar3 = this.c.f19846f;
                M(bVar3.f1547b, bVar3.c, bVar3.f1548d, bVar3.f1549e);
            }
            f(q3, this.c.f19846f);
            if (bVar2 != null) {
                canvas.concat(e(this.c.f19846f, bVar2, c1066o));
                this.c.f19847g = q3.f19756o;
            } else {
                F.b bVar4 = this.c.f19846f;
                canvas.translate(bVar4.f1547b, bVar4.c);
            }
            boolean zF = F();
            U();
            I(q3, true);
            if (zF) {
                E(q3.f19735h);
            }
            R(q3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(Y y6) {
        B b10;
        String str;
        int iIndexOf;
        Set setA;
        B b11;
        Boolean bool;
        if (y6 instanceof F) {
            return;
        }
        P();
        if ((y6 instanceof W) && (bool = ((W) y6).f19736d) != null) {
            this.c.f19848h = bool.booleanValue();
        }
        if (y6 instanceof Q) {
            Q q3 = (Q) y6;
            G(q3, C(q3.f19719p, q3.f19720q, q3.f19721r, q3.f19722s), q3.f19756o, q3.f19748n);
        } else {
            boolean z10 = y6 instanceof n0;
            Bitmap bitmapDecodeByteArray = null;
            float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (z10) {
                n0 n0Var = (n0) y6;
                Canvas canvas = this.f19853a;
                B b12 = n0Var.f19791r;
                if ((b12 == null || !b12.h()) && ((b11 = n0Var.f19792s) == null || !b11.h())) {
                    T(this.c, n0Var);
                    if (k()) {
                        Y yD = n0Var.f19744a.d(n0Var.f19788o);
                        if (yD == null) {
                            o("Use reference '%s' not found", n0Var.f19788o);
                        } else {
                            Matrix matrix = n0Var.f19849n;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            B b13 = n0Var.f19789p;
                            float fE = b13 != null ? b13.e(this) : 0.0f;
                            B b14 = n0Var.f19790q;
                            canvas.translate(fE, b14 != null ? b14.f(this) : 0.0f);
                            f(n0Var, n0Var.f19735h);
                            boolean zF = F();
                            this.f19856e.push(n0Var);
                            this.f19857f.push(this.f19853a.getMatrix());
                            if (yD instanceof Q) {
                                Q q6 = (Q) yD;
                                F.b bVarC = C(null, null, n0Var.f19791r, n0Var.f19792s);
                                P();
                                G(q6, bVarC, q6.f19756o, q6.f19748n);
                                O();
                            } else if (yD instanceof C1052e0) {
                                B b15 = n0Var.f19791r;
                                if (b15 == null) {
                                    b15 = new B(100.0f, SVG$Unit.percent);
                                }
                                B b16 = n0Var.f19792s;
                                if (b16 == null) {
                                    b16 = new B(100.0f, SVG$Unit.percent);
                                }
                                F.b bVarC2 = C(null, null, b15, b16);
                                P();
                                C1052e0 c1052e0 = (C1052e0) yD;
                                if (bVarC2.f1548d != CropImageView.DEFAULT_ASPECT_RATIO && bVarC2.f1549e != CropImageView.DEFAULT_ASPECT_RATIO) {
                                    C1066o c1066o = c1052e0.f19748n;
                                    if (c1066o == null) {
                                        c1066o = C1066o.f19793d;
                                    }
                                    T(this.c, c1052e0);
                                    x0 x0Var = this.c;
                                    x0Var.f19846f = bVarC2;
                                    if (!x0Var.f19842a.f19716v.booleanValue()) {
                                        F.b bVar = this.c.f19846f;
                                        M(bVar.f1547b, bVar.c, bVar.f1548d, bVar.f1549e);
                                    }
                                    F.b bVar2 = c1052e0.f19756o;
                                    if (bVar2 != null) {
                                        canvas.concat(e(this.c.f19846f, bVar2, c1066o));
                                        this.c.f19847g = c1052e0.f19756o;
                                    } else {
                                        F.b bVar3 = this.c.f19846f;
                                        canvas.translate(bVar3.f1547b, bVar3.c);
                                    }
                                    boolean zF2 = F();
                                    I(c1052e0, true);
                                    if (zF2) {
                                        E(c1052e0.f19735h);
                                    }
                                    R(c1052e0);
                                }
                                O();
                            } else {
                                H(yD);
                            }
                            this.f19856e.pop();
                            this.f19857f.pop();
                            if (zF) {
                                E(n0Var.f19735h);
                            }
                            R(n0Var);
                        }
                    }
                }
            } else if (y6 instanceof C1050d0) {
                C1050d0 c1050d0 = (C1050d0) y6;
                T(this.c, c1050d0);
                if (k()) {
                    Matrix matrix2 = c1050d0.f19849n;
                    if (matrix2 != null) {
                        this.f19853a.concat(matrix2);
                    }
                    f(c1050d0, c1050d0.f19735h);
                    boolean zF3 = F();
                    String language = Locale.getDefault().getLanguage();
                    for (Y y10 : c1050d0.f19732i) {
                        if (y10 instanceof S) {
                            S s10 = (S) y10;
                            if (s10.b() == null && ((setA = s10.a()) == null || (!setA.isEmpty() && setA.contains(language)))) {
                                Set setE = s10.e();
                                if (setE != null) {
                                    if (f19852g == null) {
                                        synchronized (z0.class) {
                                            HashSet hashSet = new HashSet();
                                            f19852g = hashSet;
                                            hashSet.add("Structure");
                                            f19852g.add("BasicStructure");
                                            f19852g.add("ConditionalProcessing");
                                            f19852g.add("Image");
                                            f19852g.add("Style");
                                            f19852g.add("ViewportAttribute");
                                            f19852g.add("Shape");
                                            f19852g.add("BasicText");
                                            f19852g.add("PaintAttribute");
                                            f19852g.add("BasicPaintAttribute");
                                            f19852g.add("OpacityAttribute");
                                            f19852g.add("BasicGraphicsAttribute");
                                            f19852g.add("Marker");
                                            f19852g.add("Gradient");
                                            f19852g.add("Pattern");
                                            f19852g.add("Clip");
                                            f19852g.add("BasicClip");
                                            f19852g.add("Mask");
                                            f19852g.add("View");
                                        }
                                    }
                                    if (setE.isEmpty() || !f19852g.containsAll(setE)) {
                                    }
                                }
                                Set setL = s10.l();
                                if (setL == null) {
                                    Set setM = s10.m();
                                    if (setM == null) {
                                        H(y10);
                                        break;
                                    }
                                    setM.isEmpty();
                                } else {
                                    setL.isEmpty();
                                }
                            }
                        }
                    }
                    if (zF3) {
                        E(c1050d0.f19735h);
                    }
                    R(c1050d0);
                }
            } else if (y6 instanceof C1075y) {
                C1075y c1075y = (C1075y) y6;
                T(this.c, c1075y);
                if (k()) {
                    Matrix matrix3 = c1075y.f19849n;
                    if (matrix3 != null) {
                        this.f19853a.concat(matrix3);
                    }
                    f(c1075y, c1075y.f19735h);
                    boolean zF4 = F();
                    I(c1075y, true);
                    if (zF4) {
                        E(c1075y.f19735h);
                    }
                    R(c1075y);
                }
            } else if (y6 instanceof A) {
                A a2 = (A) y6;
                Canvas canvas2 = this.f19853a;
                B b17 = a2.f19629r;
                if (b17 != null && !b17.h() && (b10 = a2.f19630s) != null && !b10.h() && (str = a2.f19626o) != null) {
                    C1066o c1066o2 = a2.f19748n;
                    if (c1066o2 == null) {
                        c1066o2 = C1066o.f19793d;
                    }
                    if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                        try {
                            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                        } catch (Exception e10) {
                            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e10);
                        }
                    }
                    if (bitmapDecodeByteArray != null) {
                        F.b bVar4 = new F.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                        T(this.c, a2);
                        if (k() && V()) {
                            Matrix matrix4 = a2.f19631t;
                            if (matrix4 != null) {
                                canvas2.concat(matrix4);
                            }
                            B b18 = a2.f19627p;
                            float fE2 = b18 != null ? b18.e(this) : 0.0f;
                            B b19 = a2.f19628q;
                            float f11 = b19 != null ? b19.f(this) : 0.0f;
                            float fE3 = a2.f19629r.e(this);
                            float fE4 = a2.f19630s.e(this);
                            x0 x0Var2 = this.c;
                            x0Var2.f19846f = new F.b(fE2, f11, fE3, fE4);
                            if (!x0Var2.f19842a.f19716v.booleanValue()) {
                                F.b bVar5 = this.c.f19846f;
                                M(bVar5.f1547b, bVar5.c, bVar5.f1548d, bVar5.f1549e);
                            }
                            a2.f19735h = this.c.f19846f;
                            R(a2);
                            f(a2, a2.f19735h);
                            boolean zF5 = F();
                            U();
                            canvas2.save();
                            canvas2.concat(e(this.c.f19846f, bVar4, c1066o2));
                            canvas2.drawBitmap(bitmapDecodeByteArray, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, new Paint(this.c.f19842a.f19697M != SVG$Style$RenderQuality.optimizeSpeed ? 2 : 0));
                            canvas2.restore();
                            if (zF5) {
                                E(a2.f19735h);
                            }
                        }
                    }
                }
            } else if (y6 instanceof H) {
                H h10 = (H) y6;
                if (h10.f19660o != null) {
                    T(this.c, h10);
                    if (k() && V()) {
                        x0 x0Var3 = this.c;
                        if (x0Var3.c || x0Var3.f19843b) {
                            Matrix matrix5 = h10.f19841n;
                            if (matrix5 != null) {
                                this.f19853a.concat(matrix5);
                            }
                            Path path = new t0(h10.f19660o).f19819a;
                            if (h10.f19735h == null) {
                                h10.f19735h = c(path);
                            }
                            R(h10);
                            g(h10);
                            f(h10, h10.f19735h);
                            boolean zF6 = F();
                            x0 x0Var4 = this.c;
                            if (x0Var4.f19843b) {
                                SVG$Style$FillRule sVG$Style$FillRule = x0Var4.f19842a.c;
                                path.setFillType((sVG$Style$FillRule == null || sVG$Style$FillRule != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                l(h10, path);
                            }
                            if (this.c.c) {
                                m(path);
                            }
                            K(h10);
                            if (zF6) {
                                E(h10.f19735h);
                            }
                        }
                    }
                }
            } else if (y6 instanceof M) {
                M m2 = (M) y6;
                B b20 = m2.f19680q;
                if (b20 != null && m2.f19681r != null && !b20.h() && !m2.f19681r.h()) {
                    T(this.c, m2);
                    if (k() && V()) {
                        Matrix matrix6 = m2.f19841n;
                        if (matrix6 != null) {
                            this.f19853a.concat(matrix6);
                        }
                        Path pathB = B(m2);
                        R(m2);
                        g(m2);
                        f(m2, m2.f19735h);
                        boolean zF7 = F();
                        if (this.c.f19843b) {
                            l(m2, pathB);
                        }
                        if (this.c.c) {
                            m(pathB);
                        }
                        if (zF7) {
                            E(m2.f19735h);
                        }
                    }
                }
            } else if (y6 instanceof C1068q) {
                C1068q c1068q = (C1068q) y6;
                B b21 = c1068q.f19801q;
                if (b21 != null && !b21.h()) {
                    T(this.c, c1068q);
                    if (k() && V()) {
                        Matrix matrix7 = c1068q.f19841n;
                        if (matrix7 != null) {
                            this.f19853a.concat(matrix7);
                        }
                        Path pathY = y(c1068q);
                        R(c1068q);
                        g(c1068q);
                        f(c1068q, c1068q.f19735h);
                        boolean zF8 = F();
                        if (this.c.f19843b) {
                            l(c1068q, pathY);
                        }
                        if (this.c.c) {
                            m(pathY);
                        }
                        if (zF8) {
                            E(c1068q.f19735h);
                        }
                    }
                }
            } else if (y6 instanceof C1072v) {
                C1072v c1072v = (C1072v) y6;
                B b22 = c1072v.f19825q;
                if (b22 != null && c1072v.f19826r != null && !b22.h() && !c1072v.f19826r.h()) {
                    T(this.c, c1072v);
                    if (k() && V()) {
                        Matrix matrix8 = c1072v.f19841n;
                        if (matrix8 != null) {
                            this.f19853a.concat(matrix8);
                        }
                        Path pathZ = z(c1072v);
                        R(c1072v);
                        g(c1072v);
                        f(c1072v, c1072v.f19735h);
                        boolean zF9 = F();
                        if (this.c.f19843b) {
                            l(c1072v, pathZ);
                        }
                        if (this.c.c) {
                            m(pathZ);
                        }
                        if (zF9) {
                            E(c1072v.f19735h);
                        }
                    }
                }
            } else if (y6 instanceof C) {
                C c = (C) y6;
                T(this.c, c);
                if (k() && V() && this.c.c) {
                    Matrix matrix9 = c.f19841n;
                    if (matrix9 != null) {
                        this.f19853a.concat(matrix9);
                    }
                    B b23 = c.f19637o;
                    float fE5 = b23 == null ? 0.0f : b23.e(this);
                    B b24 = c.f19638p;
                    float f12 = b24 == null ? 0.0f : b24.f(this);
                    B b25 = c.f19639q;
                    float fE6 = b25 == null ? 0.0f : b25.e(this);
                    B b26 = c.f19640r;
                    if (b26 != null) {
                        f10 = b26.f(this);
                    }
                    if (c.f19735h == null) {
                        c.f19735h = new F.b(Math.min(fE5, fE6), Math.min(f12, f10), Math.abs(fE6 - fE5), Math.abs(f10 - f12));
                    }
                    Path path2 = new Path();
                    path2.moveTo(fE5, f12);
                    path2.lineTo(fE6, f10);
                    R(c);
                    g(c);
                    f(c, c.f19735h);
                    boolean zF10 = F();
                    m(path2);
                    K(c);
                    if (zF10) {
                        E(c.f19735h);
                    }
                }
            } else if (y6 instanceof L) {
                L l3 = (L) y6;
                T(this.c, l3);
                if (k() && V()) {
                    x0 x0Var5 = this.c;
                    if (x0Var5.c || x0Var5.f19843b) {
                        Matrix matrix10 = l3.f19841n;
                        if (matrix10 != null) {
                            this.f19853a.concat(matrix10);
                        }
                        if (l3.f19677o.length >= 2) {
                            Path pathA = A(l3);
                            R(l3);
                            g(l3);
                            f(l3, l3.f19735h);
                            boolean zF11 = F();
                            if (this.c.f19843b) {
                                l(l3, pathA);
                            }
                            if (this.c.c) {
                                m(pathA);
                            }
                            K(l3);
                            if (zF11) {
                                E(l3.f19735h);
                            }
                        }
                    }
                }
            } else if (y6 instanceof K) {
                K k = (K) y6;
                T(this.c, k);
                if (k() && V()) {
                    x0 x0Var6 = this.c;
                    if (x0Var6.c || x0Var6.f19843b) {
                        Matrix matrix11 = k.f19841n;
                        if (matrix11 != null) {
                            this.f19853a.concat(matrix11);
                        }
                        if (k.f19677o.length >= 2) {
                            Path pathA2 = A(k);
                            R(k);
                            SVG$Style$FillRule sVG$Style$FillRule2 = this.c.f19842a.c;
                            pathA2.setFillType((sVG$Style$FillRule2 == null || sVG$Style$FillRule2 != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            g(k);
                            f(k, k.f19735h);
                            boolean zF12 = F();
                            if (this.c.f19843b) {
                                l(k, pathA2);
                            }
                            if (this.c.c) {
                                m(pathA2);
                            }
                            K(k);
                            if (zF12) {
                                E(k.f19735h);
                            }
                        }
                    }
                }
            } else if (y6 instanceof C1058h0) {
                C1058h0 c1058h0 = (C1058h0) y6;
                T(this.c, c1058h0);
                if (k()) {
                    Matrix matrix12 = c1058h0.f19767r;
                    if (matrix12 != null) {
                        this.f19853a.concat(matrix12);
                    }
                    ArrayList arrayList = c1058h0.f19780n;
                    float fE7 = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((B) c1058h0.f19780n.get(0)).e(this);
                    ArrayList arrayList2 = c1058h0.f19781o;
                    float f13 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((B) c1058h0.f19781o.get(0)).f(this);
                    ArrayList arrayList3 = c1058h0.f19782p;
                    float fE8 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((B) c1058h0.f19782p.get(0)).e(this);
                    ArrayList arrayList4 = c1058h0.f19783q;
                    if (arrayList4 != null && arrayList4.size() != 0) {
                        f10 = ((B) c1058h0.f19783q.get(0)).f(this);
                    }
                    SVG$Style$TextAnchor sVG$Style$TextAnchorV = v();
                    if (sVG$Style$TextAnchorV != SVG$Style$TextAnchor.Start) {
                        float fD = d(c1058h0);
                        if (sVG$Style$TextAnchorV == SVG$Style$TextAnchor.Middle) {
                            fD /= 2.0f;
                        }
                        fE7 -= fD;
                    }
                    if (c1058h0.f19735h == null) {
                        w0 w0Var = new w0(this, fE7, f13);
                        n(c1058h0, w0Var);
                        RectF rectF = (RectF) w0Var.f19837i;
                        c1058h0.f19735h = new F.b(rectF.left, rectF.top, rectF.width(), ((RectF) w0Var.f19837i).height());
                    }
                    R(c1058h0);
                    g(c1058h0);
                    f(c1058h0, c1058h0.f19735h);
                    boolean zF13 = F();
                    n(c1058h0, new v0(this, fE7 + fE8, f13 + f10));
                    if (zF13) {
                        E(c1058h0.f19735h);
                    }
                }
            }
        }
        O();
    }

    public final void I(T t3, boolean z10) {
        if (z10) {
            this.f19856e.push(t3);
            this.f19857f.push(this.f19853a.getMatrix());
        }
        Iterator it = t3.f19732i.iterator();
        while (it.hasNext()) {
            H((Y) it.next());
        }
        if (z10) {
            this.f19856e.pop();
            this.f19857f.pop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
    
        if (r8 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(com.caverock.androidsvg.D r13, com.caverock.androidsvg.s0 r14) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.z0.J(com.caverock.androidsvg.D, com.caverock.androidsvg.s0):void");
    }

    public final void K(AbstractC1074x abstractC1074x) {
        D d10;
        D d11;
        D d12;
        int i3;
        float f10;
        float f11;
        float f12;
        ArrayList arrayList;
        int size;
        P p3 = this.c.f19842a;
        String str = p3.x;
        if (str == null && p3.f19717y == null && p3.f19718z == null) {
            return;
        }
        if (str == null) {
            d10 = null;
        } else {
            W wD = abstractC1074x.f19744a.d(str);
            if (wD != null) {
                d10 = (D) wD;
            } else {
                o("Marker reference '%s' not found", this.c.f19842a.x);
                d10 = null;
            }
        }
        String str2 = this.c.f19842a.f19717y;
        if (str2 == null) {
            d11 = null;
        } else {
            W wD2 = abstractC1074x.f19744a.d(str2);
            if (wD2 != null) {
                d11 = (D) wD2;
            } else {
                o("Marker reference '%s' not found", this.c.f19842a.f19717y);
                d11 = null;
            }
        }
        String str3 = this.c.f19842a.f19718z;
        if (str3 == null) {
            d12 = null;
        } else {
            W wD3 = abstractC1074x.f19744a.d(str3);
            if (wD3 != null) {
                d12 = (D) wD3;
            } else {
                o("Marker reference '%s' not found", this.c.f19842a.f19718z);
                d12 = null;
            }
        }
        boolean z10 = abstractC1074x instanceof H;
        float f13 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (z10) {
            arrayList = new r0(this, ((H) abstractC1074x).f19660o).f19805a;
            f11 = 0.0f;
            i3 = 1;
        } else if (abstractC1074x instanceof C) {
            C c = (C) abstractC1074x;
            B b10 = c.f19637o;
            float fE = b10 != null ? b10.e(this) : 0.0f;
            B b11 = c.f19638p;
            float f14 = b11 != null ? b11.f(this) : 0.0f;
            B b12 = c.f19639q;
            float fE2 = b12 != null ? b12.e(this) : 0.0f;
            B b13 = c.f19640r;
            float f15 = b13 != null ? b13.f(this) : 0.0f;
            ArrayList arrayList2 = new ArrayList(2);
            float f16 = fE2 - fE;
            i3 = 1;
            float f17 = f15 - f14;
            arrayList2.add(new s0(fE, f14, f16, f17));
            arrayList2.add(new s0(fE2, f15, f16, f17));
            f11 = 0.0f;
            arrayList = arrayList2;
        } else {
            i3 = 1;
            K k = (K) abstractC1074x;
            int length = k.f19677o.length;
            if (length < 2) {
                arrayList = null;
                f11 = 0.0f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                float[] fArr = k.f19677o;
                s0 s0Var = new s0(fArr[0], fArr[1], CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                int i10 = 2;
                float f18 = 0.0f;
                float f19 = 0.0f;
                while (true) {
                    f10 = s0Var.f19815b;
                    f11 = f13;
                    f12 = s0Var.f19814a;
                    if (i10 >= length) {
                        break;
                    }
                    float[] fArr2 = k.f19677o;
                    float f20 = fArr2[i10];
                    float f21 = fArr2[i10 + 1];
                    s0Var.a(f20, f21);
                    arrayList3.add(s0Var);
                    s0Var = new s0(f20, f21, f20 - f12, f21 - f10);
                    i10 += 2;
                    f19 = f21;
                    f18 = f20;
                    f13 = f11;
                }
                if (k instanceof L) {
                    float[] fArr3 = k.f19677o;
                    float f22 = fArr3[0];
                    if (f18 != f22) {
                        float f23 = fArr3[1];
                        if (f19 != f23) {
                            s0Var.a(f22, f23);
                            arrayList3.add(s0Var);
                            s0 s0Var2 = new s0(f22, f23, f22 - f12, f23 - f10);
                            s0Var2.b((s0) arrayList3.get(0));
                            arrayList3.add(s0Var2);
                            arrayList3.set(0, s0Var2);
                        }
                    }
                } else {
                    arrayList3.add(s0Var);
                }
                arrayList = arrayList3;
            }
        }
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        P p10 = this.c.f19842a;
        p10.f19718z = null;
        p10.f19717y = null;
        p10.x = null;
        if (d10 != null) {
            J(d10, (s0) arrayList.get(0));
        }
        if (d11 != null && arrayList.size() > 2) {
            s0 s0Var3 = (s0) arrayList.get(0);
            s0 s0Var4 = (s0) arrayList.get(i3);
            int i11 = 1;
            while (i11 < size - 1) {
                i11++;
                s0 s0Var5 = (s0) arrayList.get(i11);
                if (s0Var4.f19817e) {
                    float f24 = s0Var4.c;
                    float f25 = s0Var4.f19816d;
                    float f26 = s0Var4.f19814a;
                    float f27 = f26 - s0Var3.f19814a;
                    float f28 = s0Var4.f19815b;
                    float f29 = ((f28 - s0Var3.f19815b) * f25) + (f27 * f24);
                    if (f29 == f11) {
                        f29 = ((s0Var5.f19814a - f26) * f24) + ((s0Var5.f19815b - f28) * f25);
                    }
                    if (f29 <= f11 && (f29 != f11 || (f24 <= f11 && f25 < f11))) {
                        s0Var4.c = -f24;
                        s0Var4.f19816d = -f25;
                    }
                }
                J(d11, s0Var4);
                s0Var3 = s0Var4;
                s0Var4 = s0Var5;
            }
        }
        if (d12 != null) {
            J(d12, (s0) arrayList.get(size - 1));
        }
    }

    public final void L(E e10, F.b bVar) {
        float fE;
        float f10;
        Canvas canvas = this.f19853a;
        Boolean bool = e10.f19649n;
        if (bool == null || !bool.booleanValue()) {
            B b10 = e10.f19651p;
            float fC = b10 != null ? b10.c(this, 1.0f) : 1.2f;
            B b11 = e10.f19652q;
            float fC2 = b11 != null ? b11.c(this, 1.0f) : 1.2f;
            fE = fC * bVar.f1548d;
            f10 = fC2 * bVar.f1549e;
        } else {
            B b12 = e10.f19651p;
            fE = b12 != null ? b12.e(this) : bVar.f1548d;
            B b13 = e10.f19652q;
            f10 = b13 != null ? b13.f(this) : bVar.f1549e;
        }
        if (fE == CropImageView.DEFAULT_ASPECT_RATIO || f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            return;
        }
        P();
        x0 x0VarT = t(e10);
        this.c = x0VarT;
        x0VarT.f19842a.f19707m = Float.valueOf(1.0f);
        boolean zF = F();
        canvas.save();
        Boolean bool2 = e10.f19650o;
        if (bool2 != null && !bool2.booleanValue()) {
            canvas.translate(bVar.f1547b, bVar.c);
            canvas.scale(bVar.f1548d, bVar.f1549e);
        }
        I(e10, false);
        canvas.restore();
        if (zF) {
            E(bVar);
        }
        O();
    }

    public final void M(float f10, float f11, float f12, float f13) {
        float fE = f12 + f10;
        float f14 = f13 + f11;
        D1.e eVar = this.c.f19842a.w;
        if (eVar != null) {
            f10 += ((B) eVar.f803e).e(this);
            f11 += ((B) this.c.f19842a.w.f801b).f(this);
            fE -= ((B) this.c.f19842a.w.c).e(this);
            f14 -= ((B) this.c.f19842a.w.f802d).f(this);
        }
        this.f19853a.clipRect(f10, f11, fE, f14);
    }

    public final void O() {
        this.f19853a.restore();
        this.c = (x0) this.f19855d.pop();
    }

    public final void P() {
        this.f19853a.save();
        this.f19855d.push(this.c);
        this.c = new x0(this.c);
    }

    public final String Q(String str, boolean z10, boolean z11) {
        if (this.c.f19848h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z10) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public final void R(V v3) {
        if (v3.f19745b == null || v3.f19735h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f19857f.peek()).invert(matrix)) {
            F.b bVar = v3.f19735h;
            float f10 = bVar.f1547b;
            float f11 = bVar.c;
            float fC = bVar.c();
            F.b bVar2 = v3.f19735h;
            float f12 = bVar2.c;
            float fC2 = bVar2.c();
            float fD = v3.f19735h.d();
            F.b bVar3 = v3.f19735h;
            float[] fArr = {f10, f11, fC, f12, fC2, fD, bVar3.f1547b, bVar3.d()};
            matrix.preConcat(this.f19853a.getMatrix());
            matrix.mapPoints(fArr);
            float f13 = fArr[0];
            float f14 = fArr[1];
            RectF rectF = new RectF(f13, f14, f13, f14);
            for (int i3 = 2; i3 <= 6; i3 += 2) {
                float f15 = fArr[i3];
                if (f15 < rectF.left) {
                    rectF.left = f15;
                }
                if (f15 > rectF.right) {
                    rectF.right = f15;
                }
                float f16 = fArr[i3 + 1];
                if (f16 < rectF.top) {
                    rectF.top = f16;
                }
                if (f16 > rectF.bottom) {
                    rectF.bottom = f16;
                }
            }
            V v8 = (V) this.f19856e.peek();
            F.b bVar4 = v8.f19735h;
            if (bVar4 == null) {
                float f17 = rectF.left;
                float f18 = rectF.top;
                v8.f19735h = new F.b(f17, f18, rectF.right - f17, rectF.bottom - f18);
                return;
            }
            float f19 = rectF.left;
            float f20 = rectF.top;
            float f21 = rectF.right - f19;
            float f22 = rectF.bottom - f20;
            if (f19 < bVar4.f1547b) {
                bVar4.f1547b = f19;
            }
            if (f20 < bVar4.c) {
                bVar4.c = f20;
            }
            if (f19 + f21 > bVar4.c()) {
                bVar4.f1548d = (f19 + f21) - bVar4.f1547b;
            }
            if (f20 + f22 > bVar4.d()) {
                bVar4.f1549e = (f20 + f22) - bVar4.c;
            }
        }
    }

    public final void S(x0 x0Var, P p3) {
        if (x(p3, 4096L)) {
            x0Var.f19842a.f19708n = p3.f19708n;
        }
        if (x(p3, 2048L)) {
            x0Var.f19842a.f19707m = p3.f19707m;
        }
        boolean zX = x(p3, 1L);
        C1069s c1069s = C1069s.c;
        if (zX) {
            x0Var.f19842a.f19699b = p3.f19699b;
            Z z10 = p3.f19699b;
            x0Var.f19843b = (z10 == null || z10 == c1069s) ? false : true;
        }
        if (x(p3, 4L)) {
            x0Var.f19842a.f19700d = p3.f19700d;
        }
        if (x(p3, 6149L)) {
            N(x0Var, true, x0Var.f19842a.f19699b);
        }
        if (x(p3, 2L)) {
            x0Var.f19842a.c = p3.c;
        }
        if (x(p3, 8L)) {
            x0Var.f19842a.f19701e = p3.f19701e;
            Z z11 = p3.f19701e;
            x0Var.c = (z11 == null || z11 == c1069s) ? false : true;
        }
        if (x(p3, 16L)) {
            x0Var.f19842a.f19702f = p3.f19702f;
        }
        if (x(p3, 6168L)) {
            N(x0Var, false, x0Var.f19842a.f19701e);
        }
        if (x(p3, 34359738368L)) {
            x0Var.f19842a.f19696L = p3.f19696L;
        }
        if (x(p3, 32L)) {
            P p10 = x0Var.f19842a;
            B b10 = p3.f19703g;
            p10.f19703g = b10;
            x0Var.f19845e.setStrokeWidth(b10.b(this));
        }
        if (x(p3, 64L)) {
            P p11 = x0Var.f19842a;
            Paint paint = x0Var.f19845e;
            p11.f19704h = p3.f19704h;
            int i3 = q0.f19803b[p3.f19704h.ordinal()];
            if (i3 == 1) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (i3 == 2) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (i3 == 3) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (x(p3, 128L)) {
            P p12 = x0Var.f19842a;
            Paint paint2 = x0Var.f19845e;
            p12.f19705i = p3.f19705i;
            int i10 = q0.c[p3.f19705i.ordinal()];
            if (i10 == 1) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (i10 == 2) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (i10 == 3) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (x(p3, 256L)) {
            x0Var.f19842a.j = p3.j;
            x0Var.f19845e.setStrokeMiter(p3.j.floatValue());
        }
        if (x(p3, 512L)) {
            x0Var.f19842a.k = p3.k;
        }
        if (x(p3, 1024L)) {
            x0Var.f19842a.f19706l = p3.f19706l;
        }
        Typeface typefaceH = null;
        if (x(p3, 1536L)) {
            P p13 = x0Var.f19842a;
            Paint paint3 = x0Var.f19845e;
            B[] bArr = p13.k;
            if (bArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length = bArr.length;
                int i11 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i11];
                float f10 = 0.0f;
                for (int i12 = 0; i12 < i11; i12++) {
                    float fB = p13.k[i12 % length].b(this);
                    fArr[i12] = fB;
                    f10 += fB;
                }
                if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    paint3.setPathEffect(null);
                } else {
                    float fB2 = p13.f19706l.b(this);
                    if (fB2 < CropImageView.DEFAULT_ASPECT_RATIO) {
                        fB2 = (fB2 % f10) + f10;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fB2));
                }
            }
        }
        if (x(p3, 16384L)) {
            float textSize = this.c.f19844d.getTextSize();
            x0Var.f19842a.f19710p = p3.f19710p;
            x0Var.f19844d.setTextSize(p3.f19710p.c(this, textSize));
            x0Var.f19845e.setTextSize(p3.f19710p.c(this, textSize));
        }
        if (x(p3, Http2CodecUtil.DEFAULT_HEADER_LIST_SIZE)) {
            x0Var.f19842a.f19709o = p3.f19709o;
        }
        if (x(p3, 32768L)) {
            if (p3.f19711q.intValue() == -1 && x0Var.f19842a.f19711q.intValue() > 100) {
                P p14 = x0Var.f19842a;
                p14.f19711q = Integer.valueOf(p14.f19711q.intValue() - 100);
            } else if (p3.f19711q.intValue() != 1 || x0Var.f19842a.f19711q.intValue() >= 900) {
                x0Var.f19842a.f19711q = p3.f19711q;
            } else {
                P p15 = x0Var.f19842a;
                p15.f19711q = Integer.valueOf(p15.f19711q.intValue() + 100);
            }
        }
        if (x(p3, 65536L)) {
            x0Var.f19842a.f19712r = p3.f19712r;
        }
        if (x(p3, 106496L)) {
            P p16 = x0Var.f19842a;
            ArrayList arrayList = p16.f19709o;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext() && (typefaceH = h((String) it.next(), p16.f19711q, p16.f19712r)) == null) {
                }
            }
            if (typefaceH == null) {
                typefaceH = h("serif", p16.f19711q, p16.f19712r);
            }
            x0Var.f19844d.setTypeface(typefaceH);
            x0Var.f19845e.setTypeface(typefaceH);
        }
        if (x(p3, 131072L)) {
            P p17 = x0Var.f19842a;
            Paint paint4 = x0Var.f19845e;
            Paint paint5 = x0Var.f19844d;
            p17.f19713s = p3.f19713s;
            SVG$Style$TextDecoration sVG$Style$TextDecoration = p3.f19713s;
            SVG$Style$TextDecoration sVG$Style$TextDecoration2 = SVG$Style$TextDecoration.LineThrough;
            paint5.setStrikeThruText(sVG$Style$TextDecoration == sVG$Style$TextDecoration2);
            SVG$Style$TextDecoration sVG$Style$TextDecoration3 = p3.f19713s;
            SVG$Style$TextDecoration sVG$Style$TextDecoration4 = SVG$Style$TextDecoration.Underline;
            paint5.setUnderlineText(sVG$Style$TextDecoration3 == sVG$Style$TextDecoration4);
            paint4.setStrikeThruText(p3.f19713s == sVG$Style$TextDecoration2);
            paint4.setUnderlineText(p3.f19713s == sVG$Style$TextDecoration4);
        }
        if (x(p3, 68719476736L)) {
            x0Var.f19842a.f19714t = p3.f19714t;
        }
        if (x(p3, 262144L)) {
            x0Var.f19842a.f19715u = p3.f19715u;
        }
        if (x(p3, 524288L)) {
            x0Var.f19842a.f19716v = p3.f19716v;
        }
        if (x(p3, 2097152L)) {
            x0Var.f19842a.x = p3.x;
        }
        if (x(p3, 4194304L)) {
            x0Var.f19842a.f19717y = p3.f19717y;
        }
        if (x(p3, 8388608L)) {
            x0Var.f19842a.f19718z = p3.f19718z;
        }
        if (x(p3, 16777216L)) {
            x0Var.f19842a.f19685A = p3.f19685A;
        }
        if (x(p3, 33554432L)) {
            x0Var.f19842a.f19686B = p3.f19686B;
        }
        if (x(p3, FileSizeUnit.MB)) {
            x0Var.f19842a.w = p3.w;
        }
        if (x(p3, 268435456L)) {
            x0Var.f19842a.f19689E = p3.f19689E;
        }
        if (x(p3, 536870912L)) {
            x0Var.f19842a.f19690F = p3.f19690F;
        }
        if (x(p3, FileSizeUnit.GB)) {
            x0Var.f19842a.f19691G = p3.f19691G;
        }
        if (x(p3, 67108864L)) {
            x0Var.f19842a.f19687C = p3.f19687C;
        }
        if (x(p3, 134217728L)) {
            x0Var.f19842a.f19688D = p3.f19688D;
        }
        if (x(p3, 8589934592L)) {
            x0Var.f19842a.f19694J = p3.f19694J;
        }
        if (x(p3, 17179869184L)) {
            x0Var.f19842a.f19695K = p3.f19695K;
        }
        if (x(p3, 137438953472L)) {
            x0Var.f19842a.f19697M = p3.f19697M;
        }
    }

    public final void T(x0 x0Var, W w) {
        boolean z10 = w.f19745b == null;
        P p3 = x0Var.f19842a;
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        p3.f19685A = bool;
        if (!z10) {
            bool = Boolean.FALSE;
        }
        p3.f19716v = bool;
        p3.w = null;
        p3.f19689E = null;
        p3.f19707m = fValueOf;
        p3.f19687C = C1069s.f19812b;
        p3.f19688D = fValueOf;
        p3.f19691G = null;
        p3.f19692H = null;
        p3.f19693I = fValueOf;
        p3.f19694J = null;
        p3.f19695K = fValueOf;
        p3.f19696L = SVG$Style$VectorEffect.None;
        P p10 = w.f19737e;
        if (p10 != null) {
            S(x0Var, p10);
        }
        ArrayList arrayList = this.f19854b.f19798b.f10663b;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (C1061j c1061j : this.f19854b.f19798b.f10663b) {
                if (C1064m.g(c1061j.f19770a, w)) {
                    S(x0Var, c1061j.f19771b);
                }
            }
        }
        P p11 = w.f19738f;
        if (p11 != null) {
            S(x0Var, p11);
        }
    }

    public final void U() {
        int i3;
        P p3 = this.c.f19842a;
        Z z10 = p3.f19694J;
        if (z10 instanceof C1069s) {
            i3 = ((C1069s) z10).f19813a;
        } else if (!(z10 instanceof C1070t)) {
            return;
        } else {
            i3 = p3.f19708n.f19813a;
        }
        Float f10 = p3.f19695K;
        if (f10 != null) {
            i3 = i(f10.floatValue(), i3);
        }
        this.f19853a.drawColor(i3);
    }

    public final boolean V() {
        Boolean bool = this.c.f19842a.f19686B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Path b(V v3, F.b bVar) {
        Path pathD;
        W wD = v3.f19744a.d(this.c.f19842a.f19689E);
        if (wD == null) {
            o("ClipPath reference '%s' not found", this.c.f19842a.f19689E);
            return null;
        }
        r rVar = (r) wD;
        this.f19855d.push(this.c);
        this.c = t(rVar);
        Boolean bool = rVar.f19804o;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(bVar.f1547b, bVar.c);
            matrix.preScale(bVar.f1548d, bVar.f1549e);
        }
        Matrix matrix2 = rVar.f19849n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (Y y6 : rVar.f19732i) {
            if ((y6 instanceof V) && (pathD = D((V) y6, true)) != null) {
                path.op(pathD, Path.Op.UNION);
            }
        }
        if (this.c.f19842a.f19689E != null) {
            if (rVar.f19735h == null) {
                rVar.f19735h = c(path);
            }
            Path pathB = b(rVar, rVar.f19735h);
            if (pathB != null) {
                path.op(pathB, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.c = (x0) this.f19855d.pop();
        return path;
    }

    public final float d(j0 j0Var) {
        y0 y0Var = new y0(this);
        n(j0Var, y0Var);
        return y0Var.f19850e;
    }

    public final void f(V v3, F.b bVar) {
        Path pathB;
        if (this.c.f19842a.f19689E == null || (pathB = b(v3, bVar)) == null) {
            return;
        }
        this.f19853a.clipPath(pathB);
    }

    public final void g(V v3) {
        Z z10 = this.c.f19842a.f19699b;
        if (z10 instanceof G) {
            j(true, v3.f19735h, (G) z10);
        }
        Z z11 = this.c.f19842a.f19701e;
        if (z11 instanceof G) {
            j(false, v3.f19735h, (G) z11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z10, F.b bVar, G g3) {
        float f10;
        float fC;
        float f11;
        float f12;
        float fC2;
        float f13;
        float fC3;
        float f14;
        W wD = this.f19854b.d(g3.f19655a);
        int i3 = 0;
        int i10 = 0;
        if (wD == null) {
            o("%s reference '%s' not found", z10 ? "Fill" : "Stroke", g3.f19655a);
            Z z11 = g3.f19656b;
            if (z11 != null) {
                N(this.c, z10, z11);
                return;
            } else if (z10) {
                this.c.f19843b = false;
                return;
            } else {
                this.c.c = false;
                return;
            }
        }
        boolean z12 = wD instanceof X;
        C1069s c1069s = C1069s.f19812b;
        if (z12) {
            X x = (X) wD;
            String str = x.f19832l;
            if (str != null) {
                q(x, str);
            }
            Boolean bool = x.f19831i;
            Object[] objArr = bool != null && bool.booleanValue();
            x0 x0Var = this.c;
            Paint paint = z10 ? x0Var.f19844d : x0Var.f19845e;
            if (objArr == true) {
                x0 x0Var2 = this.c;
                F.b bVar2 = x0Var2.f19847g;
                if (bVar2 == null) {
                    bVar2 = x0Var2.f19846f;
                }
                B b10 = x.f19740m;
                float fE = b10 != null ? b10.e(this) : 0.0f;
                B b11 = x.f19741n;
                fC2 = b11 != null ? b11.f(this) : 0.0f;
                f12 = 256.0f;
                B b12 = x.f19742o;
                float fE2 = b12 != null ? b12.e(this) : bVar2.f1548d;
                B b13 = x.f19743p;
                f14 = fE2;
                f13 = fE;
                fC3 = b13 != null ? b13.f(this) : 0.0f;
            } else {
                f12 = 256.0f;
                B b14 = x.f19740m;
                float fC4 = b14 != null ? b14.c(this, 1.0f) : 0.0f;
                B b15 = x.f19741n;
                fC2 = b15 != null ? b15.c(this, 1.0f) : 0.0f;
                B b16 = x.f19742o;
                float fC5 = b16 != null ? b16.c(this, 1.0f) : 1.0f;
                B b17 = x.f19743p;
                f13 = fC4;
                fC3 = b17 != null ? b17.c(this, 1.0f) : 0.0f;
                f14 = fC5;
            }
            float f15 = fC2;
            P();
            this.c = t(x);
            Matrix matrix = new Matrix();
            if (objArr == false) {
                matrix.preTranslate(bVar.f1547b, bVar.c);
                matrix.preScale(bVar.f1548d, bVar.f1549e);
            }
            Matrix matrix2 = x.j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = x.f19830h.size();
            if (size == 0) {
                O();
                if (z10) {
                    this.c.f19843b = false;
                    return;
                } else {
                    this.c.c = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator it = x.f19830h.iterator();
            int i11 = 0;
            float f16 = -1.0f;
            while (it.hasNext()) {
                O o3 = (O) ((Y) it.next());
                Float f17 = o3.f19684h;
                float fFloatValue = f17 != null ? f17.floatValue() : 0.0f;
                if (i11 == 0 || fFloatValue >= f16) {
                    fArr[i11] = fFloatValue;
                    f16 = fFloatValue;
                } else {
                    fArr[i11] = f16;
                }
                P();
                T(this.c, o3);
                P p3 = this.c.f19842a;
                C1069s c1069s2 = (C1069s) p3.f19687C;
                if (c1069s2 == null) {
                    c1069s2 = c1069s;
                }
                iArr[i11] = i(p3.f19688D.floatValue(), c1069s2.f19813a);
                i11++;
                O();
            }
            if ((f13 == f14 && f15 == fC3) || size == 1) {
                O();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            SVG$GradientSpread sVG$GradientSpread = x.k;
            if (sVG$GradientSpread != null) {
                if (sVG$GradientSpread == SVG$GradientSpread.reflect) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (sVG$GradientSpread == SVG$GradientSpread.repeat) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Shader.TileMode tileMode2 = tileMode;
            O();
            LinearGradient linearGradient = new LinearGradient(f13, f15, f14, fC3, iArr, fArr, tileMode2);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            int iFloatValue = (int) (this.c.f19842a.f19700d.floatValue() * f12);
            if (iFloatValue >= 0) {
                i3 = iFloatValue > 255 ? 255 : iFloatValue;
            }
            paint.setAlpha(i3);
            return;
        }
        if (!(wD instanceof C1046b0)) {
            if (wD instanceof N) {
                N n6 = (N) wD;
                if (z10) {
                    if (x(n6.f19737e, 2147483648L)) {
                        x0 x0Var3 = this.c;
                        P p10 = x0Var3.f19842a;
                        Z z13 = n6.f19737e.f19692H;
                        p10.f19699b = z13;
                        x0Var3.f19843b = z13 != null;
                    }
                    if (x(n6.f19737e, 4294967296L)) {
                        this.c.f19842a.f19700d = n6.f19737e.f19693I;
                    }
                    if (x(n6.f19737e, 6442450944L)) {
                        x0 x0Var4 = this.c;
                        N(x0Var4, z10, x0Var4.f19842a.f19699b);
                        return;
                    }
                    return;
                }
                if (x(n6.f19737e, 2147483648L)) {
                    x0 x0Var5 = this.c;
                    P p11 = x0Var5.f19842a;
                    Z z14 = n6.f19737e.f19692H;
                    p11.f19701e = z14;
                    x0Var5.c = z14 != null;
                }
                if (x(n6.f19737e, 4294967296L)) {
                    this.c.f19842a.f19702f = n6.f19737e.f19693I;
                }
                if (x(n6.f19737e, 6442450944L)) {
                    x0 x0Var6 = this.c;
                    N(x0Var6, z10, x0Var6.f19842a.f19701e);
                    return;
                }
                return;
            }
            return;
        }
        C1046b0 c1046b0 = (C1046b0) wD;
        String str2 = c1046b0.f19832l;
        if (str2 != null) {
            q(c1046b0, str2);
        }
        Boolean bool2 = c1046b0.f19831i;
        Object[] objArr2 = bool2 != null && bool2.booleanValue();
        x0 x0Var7 = this.c;
        Paint paint2 = z10 ? x0Var7.f19844d : x0Var7.f19845e;
        if (objArr2 == true) {
            B b18 = new B(50.0f, SVG$Unit.percent);
            B b19 = c1046b0.f19751m;
            float fE3 = b19 != null ? b19.e(this) : b18.e(this);
            B b20 = c1046b0.f19752n;
            float f18 = b20 != null ? b20.f(this) : b18.f(this);
            B b21 = c1046b0.f19753o;
            fC = b21 != null ? b21.b(this) : b18.b(this);
            f10 = fE3;
            f11 = f18;
        } else {
            B b22 = c1046b0.f19751m;
            float fC6 = b22 != null ? b22.c(this, 1.0f) : 0.5f;
            B b23 = c1046b0.f19752n;
            float fC7 = b23 != null ? b23.c(this, 1.0f) : 0.5f;
            B b24 = c1046b0.f19753o;
            f10 = fC6;
            fC = b24 != null ? b24.c(this, 1.0f) : 0.5f;
            f11 = fC7;
        }
        P();
        this.c = t(c1046b0);
        Matrix matrix3 = new Matrix();
        if (objArr2 == false) {
            matrix3.preTranslate(bVar.f1547b, bVar.c);
            matrix3.preScale(bVar.f1548d, bVar.f1549e);
        }
        Matrix matrix4 = c1046b0.j;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size2 = c1046b0.f19830h.size();
        if (size2 == 0) {
            O();
            if (z10) {
                this.c.f19843b = false;
                return;
            } else {
                this.c.c = false;
                return;
            }
        }
        int[] iArr2 = new int[size2];
        float[] fArr2 = new float[size2];
        Iterator it2 = c1046b0.f19830h.iterator();
        int i12 = 0;
        float f19 = -1.0f;
        while (it2.hasNext()) {
            O o5 = (O) ((Y) it2.next());
            Float f20 = o5.f19684h;
            float fFloatValue2 = f20 != null ? f20.floatValue() : 0.0f;
            if (i12 == 0 || fFloatValue2 >= f19) {
                fArr2[i12] = fFloatValue2;
                f19 = fFloatValue2;
            } else {
                fArr2[i12] = f19;
            }
            P();
            T(this.c, o5);
            P p12 = this.c.f19842a;
            C1069s c1069s3 = (C1069s) p12.f19687C;
            if (c1069s3 == null) {
                c1069s3 = c1069s;
            }
            iArr2[i12] = i(p12.f19688D.floatValue(), c1069s3.f19813a);
            i12++;
            O();
        }
        if (fC == CropImageView.DEFAULT_ASPECT_RATIO || size2 == 1) {
            O();
            paint2.setColor(iArr2[size2 - 1]);
            return;
        }
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        SVG$GradientSpread sVG$GradientSpread2 = c1046b0.k;
        if (sVG$GradientSpread2 != null) {
            if (sVG$GradientSpread2 == SVG$GradientSpread.reflect) {
                tileMode3 = Shader.TileMode.MIRROR;
            } else if (sVG$GradientSpread2 == SVG$GradientSpread.repeat) {
                tileMode3 = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode4 = tileMode3;
        O();
        RadialGradient radialGradient = new RadialGradient(f10, f11, fC, iArr2, fArr2, tileMode4);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        int iFloatValue2 = (int) (this.c.f19842a.f19700d.floatValue() * 256.0f);
        if (iFloatValue2 >= 0) {
            i10 = iFloatValue2 > 255 ? 255 : iFloatValue2;
        }
        paint2.setAlpha(i10);
    }

    public final boolean k() {
        Boolean bool = this.c.f19842a.f19685A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0171  */
    public final void l(V v3, Path path) {
        float fE;
        float f10;
        float f11;
        float fE2;
        boolean z10;
        boolean z11;
        Canvas canvas = this.f19853a;
        Z z12 = this.c.f19842a.f19699b;
        if (z12 instanceof G) {
            W wD = this.f19854b.d(((G) z12).f19655a);
            if (wD instanceof J) {
                J j = (J) wD;
                Boolean bool = j.f19670p;
                boolean z13 = bool != null && bool.booleanValue();
                String str = j.w;
                if (str != null) {
                    s(j, str);
                }
                if (z13) {
                    B b10 = j.f19673s;
                    fE = b10 != null ? b10.e(this) : 0.0f;
                    B b11 = j.f19674t;
                    f11 = b11 != null ? b11.f(this) : 0.0f;
                    B b12 = j.f19675u;
                    fE2 = b12 != null ? b12.e(this) : 0.0f;
                    B b13 = j.f19676v;
                    f10 = b13 != null ? b13.f(this) : 0.0f;
                } else {
                    B b14 = j.f19673s;
                    float fC = b14 != null ? b14.c(this, 1.0f) : 0.0f;
                    B b15 = j.f19674t;
                    float fC2 = b15 != null ? b15.c(this, 1.0f) : 0.0f;
                    B b16 = j.f19675u;
                    float fC3 = b16 != null ? b16.c(this, 1.0f) : 0.0f;
                    B b17 = j.f19676v;
                    float fC4 = b17 != null ? b17.c(this, 1.0f) : 0.0f;
                    F.b bVar = v3.f19735h;
                    float f12 = bVar.f1547b;
                    float f13 = bVar.f1548d;
                    fE = (fC * f13) + f12;
                    float f14 = bVar.c;
                    float f15 = bVar.f1549e;
                    float f16 = fC3 * f13;
                    f10 = fC4 * f15;
                    f11 = (fC2 * f15) + f14;
                    fE2 = f16;
                }
                if (fE2 == CropImageView.DEFAULT_ASPECT_RATIO || f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                    return;
                }
                C1066o c1066o = j.f19748n;
                if (c1066o == null) {
                    c1066o = C1066o.f19793d;
                }
                P();
                canvas.clipPath(path);
                x0 x0Var = new x0();
                S(x0Var, P.b());
                x0Var.f19842a.f19716v = Boolean.FALSE;
                u(j, x0Var);
                this.c = x0Var;
                F.b bVar2 = v3.f19735h;
                Matrix matrix = j.f19672r;
                if (matrix != null) {
                    canvas.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (j.f19672r.invert(matrix2)) {
                        F.b bVar3 = v3.f19735h;
                        float f17 = bVar3.f1547b;
                        float f18 = bVar3.c;
                        float fC5 = bVar3.c();
                        z10 = true;
                        F.b bVar4 = v3.f19735h;
                        z11 = false;
                        float f19 = bVar4.c;
                        float fC6 = bVar4.c();
                        float fD = v3.f19735h.d();
                        F.b bVar5 = v3.f19735h;
                        float[] fArr = {f17, f18, fC5, f19, fC6, fD, bVar5.f1547b, bVar5.d()};
                        matrix2.mapPoints(fArr);
                        float f20 = fArr[0];
                        float f21 = fArr[1];
                        RectF rectF = new RectF(f20, f21, f20, f21);
                        for (int i3 = 2; i3 <= 6; i3 += 2) {
                            float f22 = fArr[i3];
                            if (f22 < rectF.left) {
                                rectF.left = f22;
                            }
                            if (f22 > rectF.right) {
                                rectF.right = f22;
                            }
                            float f23 = fArr[i3 + 1];
                            if (f23 < rectF.top) {
                                rectF.top = f23;
                            }
                            if (f23 > rectF.bottom) {
                                rectF.bottom = f23;
                            }
                        }
                        float f24 = rectF.left;
                        float f25 = rectF.top;
                        bVar2 = new F.b(f24, f25, rectF.right - f24, rectF.bottom - f25);
                    } else {
                        z10 = true;
                        z11 = false;
                    }
                } else {
                    z10 = true;
                    z11 = false;
                }
                float fFloor = (((float) Math.floor((bVar2.f1547b - fE) / fE2)) * fE2) + fE;
                float fC7 = bVar2.c();
                float fD2 = bVar2.d();
                F.b bVar6 = new F.b(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, fE2, f10);
                boolean zF = F();
                for (float fFloor2 = (((float) Math.floor((bVar2.c - f11) / f10)) * f10) + f11; fFloor2 < fD2; fFloor2 += f10) {
                    float f26 = fFloor;
                    while (f26 < fC7) {
                        bVar6.f1547b = f26;
                        bVar6.c = fFloor2;
                        P();
                        if (!this.c.f19842a.f19716v.booleanValue()) {
                            M(bVar6.f1547b, bVar6.c, bVar6.f1548d, bVar6.f1549e);
                        }
                        F.b bVar7 = j.f19756o;
                        if (bVar7 != null) {
                            canvas.concat(e(bVar6, bVar7, c1066o));
                        } else {
                            Boolean bool2 = j.f19671q;
                            boolean z14 = (bool2 == null || bool2.booleanValue()) ? z10 : z11;
                            canvas.translate(f26, fFloor2);
                            if (!z14) {
                                F.b bVar8 = v3.f19735h;
                                canvas.scale(bVar8.f1548d, bVar8.f1549e);
                            }
                        }
                        Iterator it = j.f19732i.iterator();
                        while (it.hasNext()) {
                            H((Y) it.next());
                        }
                        O();
                        f26 += fE2;
                        fD2 = fD2;
                        fFloor = fFloor;
                    }
                }
                if (zF) {
                    E(j.f19735h);
                }
                O();
                return;
            }
        }
        canvas.drawPath(path, this.c.f19844d);
    }

    public final void m(Path path) {
        Canvas canvas = this.f19853a;
        x0 x0Var = this.c;
        if (x0Var.f19842a.f19696L != SVG$Style$VectorEffect.NonScalingStroke) {
            canvas.drawPath(path, x0Var.f19845e);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = this.c.f19845e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, this.c.f19845e);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void n(j0 j0Var, com.bumptech.glide.c cVar) {
        float f10;
        float f11;
        float fE;
        SVG$Style$TextAnchor sVG$Style$TextAnchorV;
        if (k()) {
            Iterator it = j0Var.f19732i.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                Y y6 = (Y) it.next();
                if (y6 instanceof m0) {
                    cVar.K(Q(((m0) y6).c, z10, !it.hasNext()));
                } else if (cVar.n((j0) y6)) {
                    boolean z11 = y6 instanceof k0;
                    float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
                    if (z11) {
                        P();
                        k0 k0Var = (k0) y6;
                        T(this.c, k0Var);
                        if (k() && V()) {
                            W wD = k0Var.f19744a.d(k0Var.f19774n);
                            if (wD == null) {
                                o("TextPath reference '%s' not found", k0Var.f19774n);
                            } else {
                                H h10 = (H) wD;
                                t0 t0Var = new t0(h10.f19660o);
                                Matrix matrix = h10.f19841n;
                                Path path = t0Var.f19819a;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                B b10 = k0Var.f19775o;
                                if (b10 != null) {
                                    f12 = b10.c(this, pathMeasure.getLength());
                                }
                                SVG$Style$TextAnchor sVG$Style$TextAnchorV2 = v();
                                if (sVG$Style$TextAnchorV2 != SVG$Style$TextAnchor.Start) {
                                    float fD = d(k0Var);
                                    if (sVG$Style$TextAnchorV2 == SVG$Style$TextAnchor.Middle) {
                                        fD /= 2.0f;
                                    }
                                    f12 -= fD;
                                }
                                g(k0Var.f19776p);
                                boolean zF = F();
                                n(k0Var, new u0(this, path, f12));
                                if (zF) {
                                    E(k0Var.f19735h);
                                }
                            }
                        }
                        O();
                    } else if (y6 instanceof C1056g0) {
                        P();
                        C1056g0 c1056g0 = (C1056g0) y6;
                        T(this.c, c1056g0);
                        if (k()) {
                            ArrayList arrayList = c1056g0.f19780n;
                            boolean z12 = arrayList != null && arrayList.size() > 0;
                            boolean z13 = cVar instanceof v0;
                            if (z13) {
                                float fE2 = !z12 ? ((v0) cVar).f19827e : ((B) c1056g0.f19780n.get(0)).e(this);
                                ArrayList arrayList2 = c1056g0.f19781o;
                                f11 = (arrayList2 == null || arrayList2.size() == 0) ? ((v0) cVar).f19828f : ((B) c1056g0.f19781o.get(0)).f(this);
                                ArrayList arrayList3 = c1056g0.f19782p;
                                fE = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((B) c1056g0.f19782p.get(0)).e(this);
                                ArrayList arrayList4 = c1056g0.f19783q;
                                if (arrayList4 != null && arrayList4.size() != 0) {
                                    f12 = ((B) c1056g0.f19783q.get(0)).f(this);
                                }
                                float f13 = fE2;
                                f10 = f12;
                                f12 = f13;
                            } else {
                                f10 = 0.0f;
                                f11 = 0.0f;
                                fE = 0.0f;
                            }
                            if (z12 && (sVG$Style$TextAnchorV = v()) != SVG$Style$TextAnchor.Start) {
                                float fD2 = d(c1056g0);
                                if (sVG$Style$TextAnchorV == SVG$Style$TextAnchor.Middle) {
                                    fD2 /= 2.0f;
                                }
                                f12 -= fD2;
                            }
                            g(c1056g0.f19765r);
                            if (z13) {
                                v0 v0Var = (v0) cVar;
                                v0Var.f19827e = f12 + fE;
                                v0Var.f19828f = f11 + f10;
                            }
                            boolean zF2 = F();
                            n(c1056g0, cVar);
                            if (zF2) {
                                E(c1056g0.f19735h);
                            }
                        }
                        O();
                    } else if (y6 instanceof C1054f0) {
                        P();
                        C1054f0 c1054f0 = (C1054f0) y6;
                        T(this.c, c1054f0);
                        if (k()) {
                            g(c1054f0.f19763o);
                            W wD2 = y6.f19744a.d(c1054f0.f19762n);
                            if (wD2 == null || !(wD2 instanceof j0)) {
                                o("Tref reference '%s' not found", c1054f0.f19762n);
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                p((j0) wD2, sb2);
                                if (sb2.length() > 0) {
                                    cVar.K(sb2.toString());
                                }
                            }
                        }
                        O();
                    }
                }
                z10 = false;
            }
        }
    }

    public final void p(j0 j0Var, StringBuilder sb2) {
        Iterator it = j0Var.f19732i.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            Y y6 = (Y) it.next();
            if (y6 instanceof j0) {
                p((j0) y6, sb2);
            } else if (y6 instanceof m0) {
                sb2.append(Q(((m0) y6).c, z10, !it.hasNext()));
            }
            z10 = false;
        }
    }

    public final x0 t(W w) {
        x0 x0Var = new x0();
        S(x0Var, P.b());
        u(w, x0Var);
        return x0Var;
    }

    public final void u(Y y6, x0 x0Var) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (y6 instanceof W) {
                arrayList.add(0, (W) y6);
            }
            Object obj = y6.f19745b;
            if (obj == null) {
                break;
            } else {
                y6 = (Y) obj;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            T(x0Var, (W) it.next());
        }
        x0 x0Var2 = this.c;
        x0Var.f19847g = x0Var2.f19847g;
        x0Var.f19846f = x0Var2.f19846f;
    }

    public final SVG$Style$TextAnchor v() {
        SVG$Style$TextAnchor sVG$Style$TextAnchor;
        P p3 = this.c.f19842a;
        if (p3.f19714t == SVG$Style$TextDirection.LTR || (sVG$Style$TextAnchor = p3.f19715u) == SVG$Style$TextAnchor.Middle) {
            return p3.f19715u;
        }
        SVG$Style$TextAnchor sVG$Style$TextAnchor2 = SVG$Style$TextAnchor.Start;
        return sVG$Style$TextAnchor == sVG$Style$TextAnchor2 ? SVG$Style$TextAnchor.End : sVG$Style$TextAnchor2;
    }

    public final Path.FillType w() {
        SVG$Style$FillRule sVG$Style$FillRule = this.c.f19842a.f19690F;
        return (sVG$Style$FillRule == null || sVG$Style$FillRule != SVG$Style$FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    public final Path y(C1068q c1068q) {
        B b10 = c1068q.f19799o;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fE = b10 != null ? b10.e(this) : 0.0f;
        B b11 = c1068q.f19800p;
        if (b11 != null) {
            f10 = b11.f(this);
        }
        float f11 = f10;
        float fB = c1068q.f19801q.b(this);
        float f12 = fE - fB;
        float f13 = f11 - fB;
        float f14 = fE + fB;
        float f15 = f11 + fB;
        if (c1068q.f19735h == null) {
            float f16 = 2.0f * fB;
            c1068q.f19735h = new F.b(f12, f13, f16, f16);
        }
        float f17 = fB * 0.5522848f;
        Path path = new Path();
        path.moveTo(fE, f13);
        float f18 = fE + f17;
        float f19 = f11 - f17;
        path.cubicTo(f18, f13, f14, f19, f14, f11);
        float f20 = f11 + f17;
        path.cubicTo(f14, f20, f18, f15, fE, f15);
        float f21 = fE - f17;
        path.cubicTo(f21, f15, f12, f20, f12, f11);
        path.cubicTo(f12, f19, f21, f13, fE, f13);
        path.close();
        return path;
    }

    public final Path z(C1072v c1072v) {
        B b10 = c1072v.f19823o;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fE = b10 != null ? b10.e(this) : 0.0f;
        B b11 = c1072v.f19824p;
        if (b11 != null) {
            f10 = b11.f(this);
        }
        float f11 = f10;
        float fE2 = c1072v.f19825q.e(this);
        float f12 = c1072v.f19826r.f(this);
        float f13 = fE - fE2;
        float f14 = f11 - f12;
        float f15 = fE + fE2;
        float f16 = f11 + f12;
        if (c1072v.f19735h == null) {
            c1072v.f19735h = new F.b(f13, f14, fE2 * 2.0f, 2.0f * f12);
        }
        float f17 = fE2 * 0.5522848f;
        float f18 = f12 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fE, f14);
        float f19 = fE + f17;
        float f20 = f11 - f18;
        path.cubicTo(f19, f14, f15, f20, f15, f11);
        float f21 = f11 + f18;
        path.cubicTo(f15, f21, f19, f16, fE, f16);
        float f22 = fE - f17;
        path.cubicTo(f22, f16, f13, f21, f13, f11);
        path.cubicTo(f13, f20, f22, f14, fE, f14);
        path.close();
        return path;
    }
}
