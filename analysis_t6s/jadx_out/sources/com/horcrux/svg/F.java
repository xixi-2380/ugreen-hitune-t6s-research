package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.react.bridge.ReadableArray;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f22350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f22351b;
    public static int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f22352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Path f22353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ArrayList f22354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static float f22355g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static float f22356h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static float f22357i;
    public static float j;
    public static float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static float f22358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f22359m;

    /* JADX WARN: Code duplicated, block: B:57:0x01d1 A[LOOP:0: B:56:0x01cf->B:57:0x01d1, LOOP_END] */
    public static void a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        float f15;
        float f16;
        float f17;
        double d10;
        int iCeil;
        float f18;
        float fTan;
        float fCos;
        float fSin;
        int i3;
        float f19 = f22355g;
        float f20 = f22356h;
        if (f11 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f15 = f10 == CropImageView.DEFAULT_ASPECT_RATIO ? f14 - f20 : f10;
        } else {
            f15 = f11;
        }
        float fAbs = Math.abs(f15);
        float fAbs2 = Math.abs(f10 == CropImageView.DEFAULT_ASPECT_RATIO ? f13 - f19 : f10);
        if (fAbs2 == CropImageView.DEFAULT_ASPECT_RATIO || fAbs == CropImageView.DEFAULT_ASPECT_RATIO || (f13 == f19 && f14 == f20)) {
            f(f13, f14);
            return;
        }
        float radians = (float) Math.toRadians(f12);
        double d11 = radians;
        float fCos2 = (float) Math.cos(d11);
        float fSin2 = (float) Math.sin(d11);
        float f21 = f13 - f19;
        float f22 = f14 - f20;
        float f23 = ((fSin2 * f22) / 2.0f) + ((fCos2 * f21) / 2.0f);
        float f24 = -fSin2;
        float f25 = ((fCos2 * f22) / 2.0f) + ((f24 * f21) / 2.0f);
        float f26 = fAbs2 * fAbs2;
        float f27 = f26 * fAbs * fAbs;
        float f28 = fAbs * fAbs * f23 * f23;
        float f29 = f26 * f25 * f25;
        float f30 = (f27 - f29) - f28;
        if (f30 < CropImageView.DEFAULT_ASPECT_RATIO) {
            float fSqrt = (float) Math.sqrt(1.0f - (f30 / f27));
            fAbs2 *= fSqrt;
            fAbs *= fSqrt;
            f17 = f21 / 2.0f;
            f16 = f22 / 2.0f;
        } else {
            float fSqrt2 = (float) Math.sqrt(f30 / (f29 + f28));
            if (z10 == z11) {
                fSqrt2 = -fSqrt2;
            }
            float f31 = (((-fSqrt2) * f25) * fAbs2) / fAbs;
            float f32 = ((fSqrt2 * f23) * fAbs) / fAbs2;
            float f33 = (fCos2 * f31) - (fSin2 * f32);
            f16 = (f22 / 2.0f) + (f32 * fCos2) + (f31 * fSin2);
            f17 = (f21 / 2.0f) + f33;
        }
        float f34 = fCos2 / fAbs2;
        float f35 = fSin2 / fAbs2;
        float f36 = f24 / fAbs;
        float f37 = fCos2 / fAbs;
        float f38 = -f17;
        float f39 = -f16;
        float f40 = f17;
        float f41 = f16;
        float fAtan2 = (float) Math.atan2((f37 * f39) + (f36 * f38), (f35 * f39) + (f38 * f34));
        float f42 = f21 - f40;
        float f43 = f22 - f41;
        float fAtan3 = (float) Math.atan2((f37 * f43) + (f36 * f42), (f35 * f43) + (f34 * f42));
        float f44 = f40 + f19;
        float f45 = f41 + f20;
        float f46 = f21 + f19;
        float f47 = f22 + f20;
        k();
        f22357i = f46;
        f22355g = f46;
        j = f47;
        f22356h = f47;
        if (fAbs2 == fAbs && radians == 0) {
            float degrees = (float) Math.toDegrees(fAtan2);
            float fAbs3 = Math.abs((degrees - ((float) Math.toDegrees(fAtan3))) % 360.0f);
            if (!z10 ? fAbs3 > 180.0f : fAbs3 < 180.0f) {
                fAbs3 = 360.0f - fAbs3;
            }
            if (!z11) {
                fAbs3 = -fAbs3;
            }
            float f48 = f22350a;
            f22353e.arcTo(new RectF((f44 - fAbs2) * f48, (f45 - fAbs2) * f48, (f44 + fAbs2) * f48, (f45 + fAbs2) * f48), degrees, fAbs3);
            f22354f.add(new E(ElementType.kCGPathElementAddCurveToPoint, new I[]{new I(f46, f47)}));
            return;
        }
        float fCos3 = (float) Math.cos(d11);
        float fSin3 = (float) Math.sin(d11);
        float f49 = fCos3 * fAbs2;
        float f50 = (-fSin3) * fAbs;
        float f51 = fSin3 * fAbs2;
        float f52 = fCos3 * fAbs;
        float f53 = fAtan3 - fAtan2;
        if (f53 >= r4 || !z11) {
            if (f53 > r4 && !z11) {
                d10 = ((double) f53) - 6.283185307179586d;
            }
            double dPow = Math.pow(10.0d, 4.0d);
            iCeil = (int) Math.ceil(Math.abs(Math.round((((double) f53) / 1.5707963267948966d) * dPow) / dPow));
            f18 = f53 / iCeil;
            fTan = (float) (Math.tan(f18 / 4.0f) * 1.3333333333333333d);
            double d12 = fAtan2;
            fCos = (float) Math.cos(d12);
            fSin = (float) Math.sin(d12);
            i3 = 0;
            while (i3 < iCeil) {
                float f54 = fCos - (fTan * fSin);
                float f55 = (fCos * fTan) + fSin;
                float f56 = fAtan2 + f18;
                double d13 = f56;
                float f57 = f18;
                float fCos4 = (float) Math.cos(d13);
                fSin = (float) Math.sin(d13);
                float f58 = (fTan * fSin) + fCos4;
                float f59 = fSin - (fTan * fCos4);
                float f60 = (f50 * f55) + (f49 * f54) + f44;
                float f61 = (f55 * f52) + (f54 * f51) + f45;
                float f62 = (f50 * f59) + (f49 * f58) + f44;
                float f63 = (f59 * f52) + (f58 * f51) + f45;
                float f64 = (f50 * fSin) + (f49 * fCos4) + f44;
                float f65 = (f52 * fSin) + (f51 * fCos4) + f45;
                Path path = f22353e;
                float f66 = f22350a;
                path.cubicTo(f60 * f66, f61 * f66, f62 * f66, f63 * f66, f64 * f66, f65 * f66);
                f22354f.add(new E(ElementType.kCGPathElementAddCurveToPoint, new I[]{new I(f60, f61), new I(f62, f63), new I(f64, f65)}));
                i3++;
                f18 = f57;
                fAtan2 = f56;
                f44 = f44;
                f52 = f52;
                f45 = f45;
                f51 = f51;
                f49 = f49;
                iCeil = iCeil;
                fTan = fTan;
                fCos = fCos4;
                f50 = f50;
            }
        }
        d10 = ((double) f53) + 6.283185307179586d;
        f53 = (float) d10;
        double dPow2 = Math.pow(10.0d, 4.0d);
        iCeil = (int) Math.ceil(Math.abs(Math.round((((double) f53) / 1.5707963267948966d) * dPow2) / dPow2));
        f18 = f53 / iCeil;
        fTan = (float) (Math.tan(f18 / 4.0f) * 1.3333333333333333d);
        double d14 = fAtan2;
        fCos = (float) Math.cos(d14);
        fSin = (float) Math.sin(d14);
        i3 = 0;
        while (i3 < iCeil) {
            float f510 = fCos - (fTan * fSin);
            float f511 = (fCos * fTan) + fSin;
            float f512 = fAtan2 + f18;
            double d15 = f512;
            float f513 = f18;
            float fCos5 = (float) Math.cos(d15);
            fSin = (float) Math.sin(d15);
            float f514 = (fTan * fSin) + fCos5;
            float f515 = fSin - (fTan * fCos5);
            float f67 = (f50 * f511) + (f49 * f510) + f44;
            float f68 = (f511 * f52) + (f510 * f51) + f45;
            float f69 = (f50 * f515) + (f49 * f514) + f44;
            float f610 = (f515 * f52) + (f514 * f51) + f45;
            float f611 = (f50 * fSin) + (f49 * fCos5) + f44;
            float f612 = (f52 * fSin) + (f51 * fCos5) + f45;
            Path path2 = f22353e;
            float f613 = f22350a;
            path2.cubicTo(f67 * f613, f68 * f613, f69 * f613, f610 * f613, f611 * f613, f612 * f613);
            f22354f.add(new E(ElementType.kCGPathElementAddCurveToPoint, new I[]{new I(f67, f68), new I(f69, f610), new I(f611, f612)}));
            i3++;
            f18 = f513;
            fAtan2 = f512;
            f44 = f44;
            f52 = f52;
            f45 = f45;
            f51 = f51;
            f49 = f49;
            iCeil = iCeil;
            fTan = fTan;
            fCos = fCos5;
            f50 = f50;
        }
    }

    public static void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        k();
        f22355g = f14;
        f22356h = f15;
        Path path = f22353e;
        float f16 = f22350a;
        path.cubicTo(f10 * f16, f11 * f16, f12 * f16, f13 * f16, f14 * f16, f16 * f15);
        f22354f.add(new E(ElementType.kCGPathElementAddCurveToPoint, new I[]{new I(f10, f11), new I(f12, f13), new I(f14, f15)}));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static double c(double d10, double d11, double d12, String str) {
        double dDoubleValue;
        String strTrim = str.trim();
        int length = strTrim.length();
        int i3 = length - 1;
        if (length == 0 || strTrim.equals("normal")) {
            return 0.0d;
        }
        if (strTrim.codePointAt(i3) == 37) {
            return (Double.valueOf(strTrim.substring(0, i3)).doubleValue() / 100.0d) * d10;
        }
        int i10 = length - 2;
        if (i10 > 0) {
            String strSubstring = strTrim.substring(i10);
            strSubstring.getClass();
            switch (strSubstring) {
                case "cm":
                    d12 = 35.43307d;
                    length = i10;
                    break;
                case "em":
                    length = i10;
                    break;
                case "in":
                    d12 = 90.0d;
                    length = i10;
                    break;
                case "mm":
                    d12 = 3.543307d;
                    length = i10;
                    break;
                case "pc":
                    d12 = 15.0d;
                    length = i10;
                    break;
                case "pt":
                    d12 = 1.25d;
                    length = i10;
                    break;
                case "px":
                    length = i10;
                    d12 = 1.0d;
                    break;
                default:
                    d12 = 1.0d;
                    break;
            }
            dDoubleValue = Double.valueOf(strTrim.substring(0, length)).doubleValue() * d12;
        } else {
            dDoubleValue = Double.valueOf(strTrim).doubleValue();
        }
        return dDoubleValue * d11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static double d(S s10, double d10, double d11, double d12) {
        double d13;
        if (s10 == null) {
            return 0.0d;
        }
        SVGLength$UnitType sVGLength$UnitType = s10.f22409b;
        double d14 = s10.f22408a;
        switch (J.f22381a[sVGLength$UnitType.ordinal()]) {
            case 1:
            case 2:
                d12 = 1.0d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 3:
                d13 = (d14 / 100.0d) * d10;
                break;
            case 4:
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 5:
                d12 /= 2.0d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 6:
                d12 = 35.43307d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 7:
                d12 = 3.543307d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 8:
                d12 = 90.0d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 9:
                d12 = 1.25d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            case 10:
                d12 = 15.0d;
                d14 *= d12;
                d13 = d14 * d11;
                break;
            default:
                d13 = d14 * d11;
                break;
        }
        return d13 + 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    public static Matrix e(RectF rectF, RectF rectF2, String str, int i3) {
        double d10;
        double d11;
        double d12;
        double d13;
        double d14;
        double d15 = rectF.left;
        double d16 = rectF.top;
        double dWidth = rectF.width();
        double dHeight = rectF.height();
        double d17 = rectF2.left;
        double d18 = rectF2.top;
        double dWidth2 = rectF2.width();
        double dHeight2 = rectF2.height();
        double dMax = dWidth2 / dWidth;
        double d19 = dHeight2 / dHeight;
        double d20 = d17 - (d15 * dMax);
        double d21 = d18 - (d16 * d19);
        if (i3 == 2) {
            dMax = Math.min(dMax, d19);
            if (dMax > 1.0d) {
                d12 = d20 - (((dWidth2 / dMax) - dWidth) / 2.0d);
                d14 = (dHeight2 / dMax) - dHeight;
            } else {
                d12 = d20 - ((dWidth2 - (dWidth * dMax)) / 2.0d);
                d14 = dHeight2 - (dHeight * dMax);
            }
            d13 = d21 - (d14 / 2.0d);
            d19 = dMax;
        } else {
            if (!str.equals("none") && i3 == 0) {
                dMax = Math.min(dMax, d19);
            } else if (str.equals("none") || i3 != 1) {
                d10 = d17 - (d15 * dMax);
                d11 = d18 - (d16 * d19);
                if (str.contains("xMid")) {
                    d10 += (dWidth2 - (dWidth * dMax)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    d12 = (dWidth2 - (dWidth * dMax)) + d10;
                } else {
                    d12 = d10;
                }
                if (str.contains("YMid")) {
                    d13 = ((dHeight2 - (dHeight * d19)) / 2.0d) + d11;
                } else {
                    d13 = d11;
                }
                if (str.contains("YMax")) {
                    d13 = (dHeight2 - (dHeight * d19)) + d13;
                }
            } else {
                dMax = Math.max(dMax, d19);
            }
            d19 = dMax;
            d10 = d17 - (d15 * dMax);
            d11 = d18 - (d16 * d19);
            if (str.contains("xMid")) {
                d10 += (dWidth2 - (dWidth * dMax)) / 2.0d;
            }
            if (str.contains("xMax")) {
                d12 = (dWidth2 - (dWidth * dMax)) + d10;
            } else {
                d12 = d10;
            }
            if (str.contains("YMid")) {
                d13 = ((dHeight2 - (dHeight * d19)) / 2.0d) + d11;
            } else {
                d13 = d11;
            }
            if (str.contains("YMax")) {
                d13 = (dHeight2 - (dHeight * d19)) + d13;
            }
        }
        double d22 = d12;
        double d23 = d13;
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d22, (float) d23);
        matrix.preScale((float) dMax, (float) d19);
        return matrix;
    }

    public static void f(float f10, float f11) {
        k();
        f22355g = f10;
        f22357i = f10;
        f22356h = f11;
        j = f11;
        Path path = f22353e;
        float f12 = f22350a;
        path.lineTo(f10 * f12, f12 * f11);
        f22354f.add(new E(ElementType.kCGPathElementAddLineToPoint, new I[]{new I(f10, f11)}));
    }

    public static void g(float f10, float f11) {
        f22355g = f10;
        f22357i = f10;
        k = f10;
        f22356h = f11;
        j = f11;
        f22358l = f11;
        Path path = f22353e;
        float f12 = f22350a;
        path.moveTo(f10 * f12, f12 * f11);
        f22354f.add(new E(ElementType.kCGPathElementMoveToPoint, new I[]{new I(f10, f11)}));
    }

    public static boolean h() {
        m();
        char cCharAt = f22352d.charAt(f22351b);
        if (cCharAt != '0' && cCharAt != '1') {
            throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f22351b), f22352d));
        }
        int i3 = f22351b + 1;
        f22351b = i3;
        if (i3 < c && f22352d.charAt(i3) == ',') {
            f22351b++;
        }
        m();
        return cCharAt == '1';
    }

    public static float i() {
        int i3;
        char cCharAt;
        if (f22351b == c) {
            throw new Error(androidx.compose.foundation.text.o.C("Unexpected end (s=", f22352d, ")"));
        }
        m();
        int i10 = f22351b;
        if (i10 == c) {
            throw new Error(androidx.compose.foundation.text.o.C("Unexpected end (s=", f22352d, ")"));
        }
        char cCharAt2 = f22352d.charAt(i10);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            int i11 = f22351b + 1;
            f22351b = i11;
            cCharAt2 = f22352d.charAt(i11);
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            l();
            int i12 = f22351b;
            if (i12 < c) {
                cCharAt2 = f22352d.charAt(i12);
            }
        } else if (cCharAt2 != '.') {
            throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt2), Integer.valueOf(f22351b), f22352d));
        }
        if (cCharAt2 == '.') {
            f22351b++;
            l();
            int i13 = f22351b;
            if (i13 < c) {
                cCharAt2 = f22352d.charAt(i13);
            }
        }
        if ((cCharAt2 == 'e' || cCharAt2 == 'E') && (i3 = f22351b + 1) < c && (cCharAt = f22352d.charAt(i3)) != 'm' && cCharAt != 'x') {
            int i14 = f22351b + 1;
            f22351b = i14;
            char cCharAt3 = f22352d.charAt(i14);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                f22351b++;
                l();
            } else {
                if (cCharAt3 < '0' || cCharAt3 > '9') {
                    throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt3), Integer.valueOf(f22351b), f22352d));
                }
                l();
            }
        }
        String strSubstring = f22352d.substring(i10, f22351b);
        float f10 = Float.parseFloat(strSubstring);
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            throw new IllegalArgumentException(String.format("Invalid number '%s' (start=%d, i=%d, s=%s)", strSubstring, Integer.valueOf(i10), Integer.valueOf(f22351b), f22352d));
        }
        m();
        int i15 = f22351b;
        if (i15 < c && f22352d.charAt(i15) == ',') {
            f22351b++;
        }
        return f10;
    }

    public static void j(float f10, float f11, float f12, float f13) {
        f22357i = f10;
        j = f11;
        float f14 = f10 * 2.0f;
        float f15 = f11 * 2.0f;
        b((f22355g + f14) / 3.0f, (f22356h + f15) / 3.0f, (f12 + f14) / 3.0f, (f13 + f15) / 3.0f, f12, f13);
    }

    public static void k() {
        if (f22359m) {
            return;
        }
        k = f22355g;
        f22358l = f22356h;
        f22359m = true;
    }

    public static void l() {
        while (true) {
            int i3 = f22351b;
            if (i3 >= c || !Character.isDigit(f22352d.charAt(i3))) {
                return;
            } else {
                f22351b++;
            }
        }
    }

    public static void m() {
        while (true) {
            int i3 = f22351b;
            if (i3 >= c || !Character.isWhitespace(f22352d.charAt(i3))) {
                return;
            } else {
                f22351b++;
            }
        }
    }

    public static int n(ReadableArray readableArray, float[] fArr, float f10) {
        int size = readableArray.size();
        if (size != 6) {
            return size;
        }
        fArr[0] = (float) readableArray.getDouble(0);
        fArr[1] = (float) readableArray.getDouble(2);
        fArr[2] = ((float) readableArray.getDouble(4)) * f10;
        fArr[3] = (float) readableArray.getDouble(1);
        fArr[4] = (float) readableArray.getDouble(3);
        fArr[5] = ((float) readableArray.getDouble(5)) * f10;
        return 6;
    }
}
