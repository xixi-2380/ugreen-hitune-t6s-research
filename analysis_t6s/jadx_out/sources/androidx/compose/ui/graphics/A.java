package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    public static double a(ColorSpace colorSpace, double d10) {
        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d10);
    }

    public static double b(ColorSpace colorSpace, double d10) {
        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d10);
    }

    public static final ColorSpace c(androidx.compose.ui.graphics.colorspace.c cVar) {
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11183o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11184p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11181m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11178h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11177g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11186r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11185q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11179i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11175e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11176f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11174d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11182n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (kotlin.jvm.internal.h.b(cVar, androidx.compose.ui.graphics.colorspace.d.f11180l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(cVar instanceof androidx.compose.ui.graphics.colorspace.o)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        androidx.compose.ui.graphics.colorspace.o oVar = (androidx.compose.ui.graphics.colorspace.o) cVar;
        float[] fArrA = oVar.f11214d.a();
        androidx.compose.ui.graphics.colorspace.p pVar = oVar.f11217g;
        ColorSpace.Rgb.TransferParameters transferParameters = pVar != null ? new ColorSpace.Rgb.TransferParameters(pVar.f11227b, pVar.c, pVar.f11228d, pVar.f11229e, pVar.f11230f, pVar.f11231g, pVar.f11226a) : null;
        if (transferParameters != null) {
            return new ColorSpace.Rgb(cVar.f11170a, oVar.f11218h, fArrA, transferParameters);
        }
        String str = cVar.f11170a;
        float[] fArr = oVar.f11218h;
        final Function1 function1 = oVar.f11220l;
        final int i3 = 0;
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.y
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d10) {
                switch (i3) {
                    case 0:
                        break;
                }
                return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
            }
        };
        final Function1 function2 = oVar.f11223o;
        final int i10 = 1;
        return new ColorSpace.Rgb(str, fArr, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.y
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d10) {
                switch (i10) {
                    case 0:
                        break;
                }
                return ((Number) function2.invoke(Double.valueOf(d10))).doubleValue();
            }
        }, oVar.f11215e, oVar.f11216f);
    }

    public static final androidx.compose.ui.graphics.colorspace.c d(final ColorSpace colorSpace) {
        androidx.compose.ui.graphics.colorspace.q qVar;
        int id2 = colorSpace.getId();
        if (id2 == ColorSpace.Named.SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.c;
        }
        if (id2 == ColorSpace.Named.ACES.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11183o;
        }
        if (id2 == ColorSpace.Named.ACESCG.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11184p;
        }
        if (id2 == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11181m;
        }
        if (id2 == ColorSpace.Named.BT2020.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11178h;
        }
        if (id2 == ColorSpace.Named.BT709.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11177g;
        }
        if (id2 == ColorSpace.Named.CIE_LAB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11186r;
        }
        if (id2 == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11185q;
        }
        if (id2 == ColorSpace.Named.DCI_P3.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11179i;
        }
        if (id2 == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.j;
        }
        if (id2 == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11175e;
        }
        if (id2 == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11176f;
        }
        if (id2 == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11174d;
        }
        if (id2 == ColorSpace.Named.NTSC_1953.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.k;
        }
        if (id2 == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11182n;
        }
        if (id2 == ColorSpace.Named.SMPTE_C.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.d.f11180l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return androidx.compose.ui.graphics.colorspace.d.c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f10 = rgb.getWhitePoint()[0];
            float f11 = rgb.getWhitePoint()[1];
            float f12 = f10 + f11 + rgb.getWhitePoint()[2];
            qVar = new androidx.compose.ui.graphics.colorspace.q(f10 / f12, f11 / f12);
        } else {
            qVar = new androidx.compose.ui.graphics.colorspace.q(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        androidx.compose.ui.graphics.colorspace.q qVar2 = qVar;
        androidx.compose.ui.graphics.colorspace.p pVar = transferParameters != null ? new androidx.compose.ui.graphics.colorspace.p(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i3 = 0;
        androidx.compose.ui.graphics.colorspace.h hVar = new androidx.compose.ui.graphics.colorspace.h() { // from class: androidx.compose.ui.graphics.z
            @Override // androidx.compose.ui.graphics.colorspace.h
            public final double b(double d10) {
                switch (i3) {
                    case 0:
                        return A.b(colorSpace, d10);
                    default:
                        return A.a(colorSpace, d10);
                }
            }
        };
        final int i10 = 1;
        return new androidx.compose.ui.graphics.colorspace.o(name, primaries, qVar2, transform, hVar, new androidx.compose.ui.graphics.colorspace.h() { // from class: androidx.compose.ui.graphics.z
            @Override // androidx.compose.ui.graphics.colorspace.h
            public final double b(double d10) {
                switch (i10) {
                    case 0:
                        return A.b(colorSpace, d10);
                    default:
                        return A.a(colorSpace, d10);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), pVar, rgb.getId());
    }
}
