package com.facebook.react.uimanager;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.analytics.pro.az;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b;\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001KB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001b\u0010\u0019J'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001e\u0010\u000fJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001f\u0010\u0017J\u001f\u0010\"\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010%J/\u0010(\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0007¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004H\u0007¢\u0006\u0004\b2\u0010.J\u0017\u00103\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH\u0007¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u00105\u001a\u00020\u0004H\u0007¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u00108\u001a\u00020\u0004H\u0007¢\u0006\u0004\b9\u00107J\u001f\u0010:\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u00108\u001a\u00020\u0004H\u0007¢\u0006\u0004\b:\u00107J'\u0010=\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0004H\u0007¢\u0006\u0004\b=\u0010>J/\u0010@\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u0004H\u0007¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0004H\u0007¢\u0006\u0004\bC\u00107J\u001f\u0010D\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0004H\u0007¢\u0006\u0004\bD\u00107J\u001f\u0010E\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0004H\u0007¢\u0006\u0004\bE\u00107J\u001f\u0010F\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0004H\u0007¢\u0006\u0004\bF\u00107J\u001f\u0010G\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0004H\u0007¢\u0006\u0004\bG\u00107J\u001d\u0010H\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u00108\u001a\u00020\u0004¢\u0006\u0004\bH\u00107R\u0014\u0010I\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/facebook/react/uimanager/MatrixMathHelper;", "", "<init>", "()V", "", LinkFormat.DOMAIN, "", "isZero", "(D)Z", "", "out", az.av, "b", "Lkotlin/m;", "multiplyInto", "([D[D[D)V", "transformMatrix", "Lcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext;", "ctx", "decomposeMatrix", "([DLcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext;)V", "matrix", "determinant", "([D)D", "inverse", "([D)[D", "m", "transpose", az.aE, "result", "multiplyVectorByMatrix", "v3Length", "vector", "norm", "v3Normalize", "([DD)[D", "v3Dot", "([D[D)D", "aScale", "bScale", "v3Combine", "([D[DDD)[D", "v3Cross", "([D[D)[D", "n", "roundTo3Places", "(D)D", "createIdentityMatrix", "()[D", "degrees", "degreesToRadians", "resetIdentityMatrix", "([D)V", "perspective", "applyPerspective", "([DD)V", "factor", "applyScaleX", "applyScaleY", "x", "y", "applyTranslate2D", "([DDD)V", "z", "applyTranslate3D", "([DDDD)V", "radians", "applySkewX", "applySkewY", "applyRotateX", "applyRotateY", "applyRotateZ", "applyScaleZ", "EPSILON", "D", "MatrixDecompositionContext", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MatrixMathHelper {
    private static final double EPSILON = 1.0E-5d;
    public static final MatrixMathHelper INSTANCE = new MatrixMathHelper();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\b\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0016\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0016\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext;", "", "<init>", "()V", "Lkotlin/m;", "reset", "", "perspective", "[D", "scale", "skew", "translation", "rotationDegrees", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class MatrixDecompositionContext {
        private static final Companion Companion = new Companion(null);
        public double[] perspective = new double[4];
        public double[] scale = new double[3];
        public double[] skew = new double[3];
        public double[] translation = new double[3];
        public double[] rotationDegrees = new double[3];

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/facebook/react/uimanager/MatrixMathHelper$MatrixDecompositionContext$Companion;", "", "<init>", "()V", "", "arr", "Lkotlin/m;", "resetArray", "([D)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final void resetArray(double[] arr) {
                int length = arr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    arr[i3] = 0.0d;
                }
            }

            private Companion() {
            }
        }

        public final void reset() {
            Companion companion = Companion;
            companion.resetArray(this.perspective);
            companion.resetArray(this.scale);
            companion.resetArray(this.skew);
            companion.resetArray(this.translation);
            companion.resetArray(this.rotationDegrees);
        }
    }

    private MatrixMathHelper() {
    }

    public static final void applyPerspective(double[] m2, double perspective) {
        h.g(m2, "m");
        m2[11] = ((double) (-1)) / perspective;
    }

    public static final void applyRotateX(double[] m2, double radians) {
        h.g(m2, "m");
        m2[5] = Math.cos(radians);
        m2[6] = Math.sin(radians);
        m2[9] = -Math.sin(radians);
        m2[10] = Math.cos(radians);
    }

    public static final void applyRotateY(double[] m2, double radians) {
        h.g(m2, "m");
        m2[0] = Math.cos(radians);
        m2[2] = -Math.sin(radians);
        m2[8] = Math.sin(radians);
        m2[10] = Math.cos(radians);
    }

    public static final void applyRotateZ(double[] m2, double radians) {
        h.g(m2, "m");
        m2[0] = Math.cos(radians);
        m2[1] = Math.sin(radians);
        m2[4] = -Math.sin(radians);
        m2[5] = Math.cos(radians);
    }

    public static final void applyScaleX(double[] m2, double factor) {
        h.g(m2, "m");
        m2[0] = factor;
    }

    public static final void applyScaleY(double[] m2, double factor) {
        h.g(m2, "m");
        m2[5] = factor;
    }

    public static final void applySkewX(double[] m2, double radians) {
        h.g(m2, "m");
        m2[4] = Math.tan(radians);
    }

    public static final void applySkewY(double[] m2, double radians) {
        h.g(m2, "m");
        m2[1] = Math.tan(radians);
    }

    public static final void applyTranslate2D(double[] m2, double x, double y6) {
        h.g(m2, "m");
        m2[12] = x;
        m2[13] = y6;
    }

    public static final void applyTranslate3D(double[] m2, double x, double y6, double z10) {
        h.g(m2, "m");
        m2[12] = x;
        m2[13] = y6;
        m2[14] = z10;
    }

    public static final double[] createIdentityMatrix() {
        double[] dArr = new double[16];
        resetIdentityMatrix(dArr);
        return dArr;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[LOOP:3: B:36:0x00ce->B:37:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[LOOP:4: B:39:0x00dd->B:40:0x00df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ea A[LOOP:5: B:42:0x00e8->B:43:0x00ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x018f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0193 A[LOOP:6: B:47:0x0191->B:48:0x0193, LOOP_END] */
    public static final void decomposeMatrix(double[] transformMatrix, MatrixDecompositionContext ctx) {
        char c;
        int i3;
        double[][] dArr;
        int i10;
        int i11;
        double[] dArrV3Normalize;
        int i12;
        h.g(transformMatrix, "transformMatrix");
        h.g(ctx, "ctx");
        R5.a.f(transformMatrix.length == 16);
        double[] dArr2 = ctx.perspective;
        double[] dArr3 = ctx.scale;
        double[] dArr4 = ctx.skew;
        double[] dArr5 = ctx.translation;
        double[] dArr6 = ctx.rotationDegrees;
        if (INSTANCE.isZero(transformMatrix[15])) {
            return;
        }
        double[][] dArr7 = new double[4][];
        for (int i13 = 0; i13 < 4; i13++) {
            dArr7[i13] = new double[4];
        }
        double[] dArr8 = new double[16];
        for (int i14 = 0; i14 < 4; i14++) {
            for (int i15 = 0; i15 < 4; i15++) {
                int i16 = (i14 * 4) + i15;
                double d10 = transformMatrix[i16] / transformMatrix[15];
                dArr7[i14][i15] = d10;
                if (i15 == 3) {
                    d10 = 0.0d;
                }
                dArr8[i16] = d10;
            }
        }
        dArr8[15] = 1.0d;
        MatrixMathHelper matrixMathHelper = INSTANCE;
        if (matrixMathHelper.isZero(determinant(dArr8))) {
            return;
        }
        if (matrixMathHelper.isZero(dArr7[0][3])) {
            c = 2;
            if (matrixMathHelper.isZero(dArr7[1][3]) && matrixMathHelper.isZero(dArr7[2][3])) {
                dArr2[2] = 0.0d;
                dArr2[1] = 0.0d;
                dArr2[0] = 0.0d;
                dArr2[3] = 1.0d;
            }
            for (i3 = 0; i3 < 3; i3++) {
                dArr5[i3] = dArr7[3][i3];
            }
            dArr = new double[3][];
            for (i10 = 0; i10 < 3; i10++) {
                dArr[i10] = new double[3];
            }
            for (i11 = 0; i11 < 3; i11++) {
                double[] dArr9 = dArr[i11];
                double[] dArr10 = dArr7[i11];
                dArr9[0] = dArr10[0];
                dArr9[1] = dArr10[1];
                dArr9[c] = dArr10[c];
            }
            double dV3Length = v3Length(dArr[0]);
            dArr3[0] = dV3Length;
            double[] dArrV3Normalize2 = v3Normalize(dArr[0], dV3Length);
            dArr[0] = dArrV3Normalize2;
            double dV3Dot = v3Dot(dArrV3Normalize2, dArr[1]);
            dArr4[0] = dV3Dot;
            double[] dArrV3Combine = v3Combine(dArr[1], dArr[0], 1.0d, -dV3Dot);
            dArr[1] = dArrV3Combine;
            double dV3Length2 = v3Length(dArrV3Combine);
            dArr3[1] = dV3Length2;
            dArr[1] = v3Normalize(dArr[1], dV3Length2);
            dArr4[0] = dArr4[0] / dArr3[1];
            double dV3Dot2 = v3Dot(dArr[0], dArr[c]);
            dArr4[1] = dV3Dot2;
            double[] dArrV3Combine2 = v3Combine(dArr[c], dArr[0], 1.0d, -dV3Dot2);
            dArr[c] = dArrV3Combine2;
            double dV3Dot3 = v3Dot(dArr[1], dArrV3Combine2);
            dArr4[c] = dV3Dot3;
            double[] dArrV3Combine3 = v3Combine(dArr[c], dArr[1], 1.0d, -dV3Dot3);
            dArr[c] = dArrV3Combine3;
            double dV3Length3 = v3Length(dArrV3Combine3);
            dArr3[c] = dV3Length3;
            dArrV3Normalize = v3Normalize(dArr[c], dV3Length3);
            dArr[c] = dArrV3Normalize;
            double d11 = dArr4[1];
            double d12 = dArr3[c];
            dArr4[1] = d11 / d12;
            dArr4[c] = dArr4[c] / d12;
            if (v3Dot(dArr[0], v3Cross(dArr[1], dArrV3Normalize)) < 0.0d) {
                for (i12 = 0; i12 < 3; i12++) {
                    dArr3[i12] = dArr3[i12] * (-1.0d);
                    double[] dArr11 = dArr[i12];
                    dArr11[0] = dArr11[0] * (-1.0d);
                    dArr11[1] = dArr11[1] * (-1.0d);
                    dArr11[c] = dArr11[c] * (-1.0d);
                }
            }
            double[] dArr12 = dArr[c];
            dArr6[0] = roundTo3Places((-Math.atan2(dArr12[1], dArr12[c])) * 57.29577951308232d);
            double[] dArr13 = dArr[c];
            double d13 = -dArr13[0];
            double d14 = dArr13[1];
            double d15 = dArr13[c];
            dArr6[1] = roundTo3Places((-Math.atan2(d13, Math.sqrt((d15 * d15) + (d14 * d14)))) * 57.29577951308232d);
            dArr6[c] = roundTo3Places((-Math.atan2(dArr[1][0], dArr[0][0])) * 57.29577951308232d);
        }
        c = 2;
        double d16 = dArr7[0][3];
        double d17 = dArr7[1][3];
        double d18 = dArr7[c][3];
        double d19 = dArr7[3][3];
        double[] dArr14 = new double[4];
        dArr14[0] = d16;
        dArr14[1] = d17;
        dArr14[c] = d18;
        dArr14[3] = d19;
        multiplyVectorByMatrix(dArr14, transpose(inverse(dArr8)), dArr2);
        while (i3 < 3) {
            dArr5[i3] = dArr7[3][i3];
        }
        dArr = new double[3][];
        while (i10 < 3) {
            dArr[i10] = new double[3];
        }
        while (i11 < 3) {
            double[] dArr15 = dArr[i11];
            double[] dArr16 = dArr7[i11];
            dArr15[0] = dArr16[0];
            dArr15[1] = dArr16[1];
            dArr15[c] = dArr16[c];
        }
        double dV3Length4 = v3Length(dArr[0]);
        dArr3[0] = dV3Length4;
        double[] dArrV3Normalize3 = v3Normalize(dArr[0], dV3Length4);
        dArr[0] = dArrV3Normalize3;
        double dV3Dot4 = v3Dot(dArrV3Normalize3, dArr[1]);
        dArr4[0] = dV3Dot4;
        double[] dArrV3Combine4 = v3Combine(dArr[1], dArr[0], 1.0d, -dV3Dot4);
        dArr[1] = dArrV3Combine4;
        double dV3Length5 = v3Length(dArrV3Combine4);
        dArr3[1] = dV3Length5;
        dArr[1] = v3Normalize(dArr[1], dV3Length5);
        dArr4[0] = dArr4[0] / dArr3[1];
        double dV3Dot5 = v3Dot(dArr[0], dArr[c]);
        dArr4[1] = dV3Dot5;
        double[] dArrV3Combine5 = v3Combine(dArr[c], dArr[0], 1.0d, -dV3Dot5);
        dArr[c] = dArrV3Combine5;
        double dV3Dot6 = v3Dot(dArr[1], dArrV3Combine5);
        dArr4[c] = dV3Dot6;
        double[] dArrV3Combine6 = v3Combine(dArr[c], dArr[1], 1.0d, -dV3Dot6);
        dArr[c] = dArrV3Combine6;
        double dV3Length6 = v3Length(dArrV3Combine6);
        dArr3[c] = dV3Length6;
        dArrV3Normalize = v3Normalize(dArr[c], dV3Length6);
        dArr[c] = dArrV3Normalize;
        double d110 = dArr4[1];
        double d111 = dArr3[c];
        dArr4[1] = d110 / d111;
        dArr4[c] = dArr4[c] / d111;
        if (v3Dot(dArr[0], v3Cross(dArr[1], dArrV3Normalize)) < 0.0d) {
            while (i12 < 3) {
                dArr3[i12] = dArr3[i12] * (-1.0d);
                double[] dArr17 = dArr[i12];
                dArr17[0] = dArr17[0] * (-1.0d);
                dArr17[1] = dArr17[1] * (-1.0d);
                dArr17[c] = dArr17[c] * (-1.0d);
            }
        }
        double[] dArr18 = dArr[c];
        dArr6[0] = roundTo3Places((-Math.atan2(dArr18[1], dArr18[c])) * 57.29577951308232d);
        double[] dArr19 = dArr[c];
        double d112 = -dArr19[0];
        double d113 = dArr19[1];
        double d114 = dArr19[c];
        dArr6[1] = roundTo3Places((-Math.atan2(d112, Math.sqrt((d114 * d114) + (d113 * d113)))) * 57.29577951308232d);
        dArr6[c] = roundTo3Places((-Math.atan2(dArr[1][0], dArr[0][0])) * 57.29577951308232d);
    }

    public static final double degreesToRadians(double degrees) {
        return (degrees * 3.141592653589793d) / ((double) Opcodes.GETFIELD);
    }

    public static final double determinant(double[] matrix) {
        h.g(matrix, "matrix");
        double d10 = matrix[0];
        double d11 = matrix[1];
        double d12 = matrix[2];
        double d13 = matrix[3];
        double d14 = matrix[4];
        double d15 = matrix[5];
        double d16 = matrix[6];
        double d17 = matrix[7];
        double d18 = matrix[8];
        double d19 = matrix[9];
        double d20 = matrix[10];
        double d21 = matrix[11];
        double d22 = matrix[12];
        double d23 = matrix[13];
        double d24 = matrix[14];
        double d25 = matrix[15];
        double d26 = d13 * d16;
        double d27 = d12 * d17;
        double d28 = d13 * d15;
        double d29 = d11 * d17;
        double d30 = (d29 * d20 * d22) + ((((d26 * d19) * d22) - ((d27 * d19) * d22)) - ((d28 * d20) * d22));
        double d31 = d12 * d15;
        double d32 = (d31 * d21 * d22) + d30;
        double d33 = d11 * d16;
        double d34 = d13 * d14;
        double d35 = d17 * d10;
        double d36 = d12 * d14;
        double d37 = ((((d34 * d20) * d23) + (((d27 * d18) * d23) + ((d32 - ((d33 * d21) * d22)) - ((d26 * d18) * d23)))) - ((d35 * d20) * d23)) - ((d36 * d21) * d23);
        double d38 = d16 * d10;
        double d39 = d35 * d19 * d24;
        double d40 = d11 * d14;
        double d41 = d10 * d15;
        double d42 = d33 * d18 * d25;
        double d43 = d36 * d19 * d25;
        return (d41 * d20 * d25) + (((d43 + (d42 + (((((d40 * d21) * d24) + (d39 + (((((d28 * d18) * d24) + (((d38 * d21) * d23) + d37)) - ((d29 * d18) * d24)) - ((d34 * d19) * d24)))) - ((d21 * d41) * d24)) - ((d31 * d18) * d25)))) - ((d38 * d19) * d25)) - ((d40 * d20) * d25));
    }

    public static final double[] inverse(double[] matrix) {
        h.g(matrix, "matrix");
        double dDeterminant = determinant(matrix);
        if (INSTANCE.isZero(dDeterminant)) {
            return matrix;
        }
        double d10 = matrix[0];
        double d11 = matrix[1];
        double d12 = matrix[2];
        double d13 = matrix[3];
        double d14 = matrix[4];
        double d15 = matrix[5];
        double d16 = matrix[6];
        double d17 = matrix[7];
        double d18 = matrix[8];
        double d19 = matrix[9];
        double d20 = matrix[10];
        double d21 = matrix[11];
        double d22 = matrix[12];
        double d23 = matrix[13];
        double d24 = matrix[14];
        double d25 = matrix[15];
        double d26 = d16 * d21;
        double d27 = d17 * d20;
        double d28 = d17 * d19;
        double d29 = d15 * d21;
        double d30 = d16 * d19;
        double d31 = d15 * d20;
        double d32 = ((d31 * d25) + ((((d28 * d24) + ((d26 * d23) - (d27 * d23))) - (d29 * d24)) - (d30 * d25))) / dDeterminant;
        double d33 = d13 * d20;
        double d34 = d12 * d21;
        double d35 = d13 * d19;
        double d36 = d11 * d21;
        double d37 = d12 * d19;
        double d38 = (d37 * d25) + (d36 * d24) + (((d33 * d23) - (d34 * d23)) - (d35 * d24));
        double d39 = d11 * d20;
        double d40 = d12 * d17;
        double d41 = d13 * d16;
        double d42 = d13 * d15;
        double d43 = d11 * d17;
        double d44 = d12 * d15;
        double d45 = d11 * d16;
        double d46 = ((d45 * d25) + ((((d42 * d24) + ((d40 * d23) - (d41 * d23))) - (d43 * d24)) - (d44 * d25))) / dDeterminant;
        double d47 = (((d44 * d21) + ((d43 * d20) + (((d41 * d19) - (d40 * d19)) - (d42 * d20)))) - (d45 * d21)) / dDeterminant;
        double d48 = (d27 * d22) - (d26 * d22);
        double d49 = d17 * d18;
        double d50 = d14 * d21;
        double d51 = (d50 * d24) + (d48 - (d49 * d24));
        double d52 = d16 * d18;
        double d53 = (d52 * d25) + d51;
        double d54 = d14 * d20;
        double d55 = (d34 * d22) - (d33 * d22);
        double d56 = d13 * d18;
        double d57 = (d56 * d24) + d55;
        double d58 = d10 * d21;
        double d59 = d12 * d18;
        double d60 = d10 * d20;
        double d61 = ((d60 * d25) + ((d57 - (d58 * d24)) - (d59 * d25))) / dDeterminant;
        double d62 = d13 * d14;
        double d63 = d17 * d10;
        double d64 = d12 * d14;
        double d65 = d16 * d10;
        double d66 = (((d64 * d25) + ((d63 * d24) + (((d41 * d22) - (d40 * d22)) - (d62 * d24)))) - (d65 * d25)) / dDeterminant;
        double d67 = ((d65 * d21) + ((((d62 * d20) + ((d40 * d18) - (d41 * d18))) - (d63 * d20)) - (d64 * d21))) / dDeterminant;
        double d68 = ((d49 * d23) + ((d29 * d22) - (d28 * d22))) - (d50 * d23);
        double d69 = d15 * d18;
        double d70 = d14 * d19;
        double d71 = ((d70 * d25) + (d68 - (d69 * d25))) / dDeterminant;
        double d72 = d11 * d18;
        double d73 = (d72 * d25) + (d58 * d23) + (((d35 * d22) - (d36 * d22)) - (d56 * d23));
        double d74 = d10 * d19;
        double d75 = d11 * d14;
        double d76 = d10 * d15;
        return new double[]{d32, (d38 - (d39 * d25)) / dDeterminant, d46, d47, (d53 - (d54 * d25)) / dDeterminant, d61, d66, d67, d71, (d73 - (d74 * d25)) / dDeterminant, ((d25 * d76) + ((((d62 * d23) + ((d43 * d22) - (d42 * d22))) - (d63 * d23)) - (d75 * d25))) / dDeterminant, (((d75 * d21) + ((d63 * d19) + (((d42 * d18) - (d43 * d18)) - (d62 * d19)))) - (d21 * d76)) / dDeterminant, (((d69 * d24) + ((d54 * d23) + (((d30 * d22) - (d31 * d22)) - (d52 * d23)))) - (d70 * d24)) / dDeterminant, ((d74 * d24) + ((((d59 * d23) + ((d39 * d22) - (d37 * d22))) - (d60 * d23)) - (d72 * d24))) / dDeterminant, (((d75 * d24) + ((d23 * d65) + (((d44 * d22) - (d22 * d45)) - (d64 * d23)))) - (d24 * d76)) / dDeterminant, ((d76 * d20) + ((((d64 * d19) + ((d45 * d18) - (d44 * d18))) - (d65 * d19)) - (d75 * d20))) / dDeterminant};
    }

    private final boolean isZero(double d10) {
        return !Double.isNaN(d10) && Math.abs(d10) < EPSILON;
    }

    public static final void multiplyInto(double[] out, double[] a2, double[] b10) {
        h.g(out, "out");
        h.g(a2, "a");
        h.g(b10, "b");
        double d10 = a2[0];
        double d11 = a2[1];
        double d12 = a2[2];
        double d13 = a2[3];
        double d14 = a2[4];
        double d15 = a2[5];
        double d16 = a2[6];
        double d17 = a2[7];
        double d18 = a2[8];
        double d19 = a2[9];
        double d20 = a2[10];
        double d21 = a2[11];
        double d22 = a2[12];
        double d23 = a2[13];
        double d24 = a2[14];
        double d25 = a2[15];
        double d26 = b10[0];
        double d27 = b10[1];
        double d28 = b10[2];
        double d29 = b10[3];
        out[0] = (d29 * d22) + (d28 * d18) + (d27 * d14) + (d26 * d10);
        out[1] = (d29 * d23) + (d28 * d19) + (d27 * d15) + (d26 * d11);
        out[2] = (d29 * d24) + (d28 * d20) + (d27 * d16) + (d26 * d12);
        double d30 = d28 * d21;
        double d31 = d29 * d25;
        out[3] = d31 + d30 + (d27 * d17) + (d26 * d13);
        double d32 = b10[4];
        double d33 = b10[5];
        double d34 = b10[6];
        double d35 = b10[7];
        out[4] = (d35 * d22) + (d34 * d18) + (d33 * d14) + (d32 * d10);
        out[5] = (d35 * d23) + (d34 * d19) + (d33 * d15) + (d32 * d11);
        out[6] = (d35 * d24) + (d34 * d20) + (d33 * d16) + (d32 * d12);
        double d36 = d34 * d21;
        double d37 = d35 * d25;
        out[7] = d37 + d36 + (d33 * d17) + (d32 * d13);
        double d38 = b10[8];
        double d39 = b10[9];
        double d40 = b10[10];
        double d41 = b10[11];
        out[8] = (d41 * d22) + (d40 * d18) + (d39 * d14) + (d38 * d10);
        out[9] = (d41 * d23) + (d40 * d19) + (d39 * d15) + (d38 * d11);
        out[10] = (d41 * d24) + (d40 * d20) + (d39 * d16) + (d38 * d12);
        double d42 = d40 * d21;
        double d43 = d41 * d25;
        out[11] = d43 + d42 + (d39 * d17) + (d38 * d13);
        double d44 = b10[12];
        double d45 = b10[13];
        double d46 = b10[14];
        double d47 = b10[15];
        double d48 = d18 * d46;
        double d49 = d22 * d47;
        out[12] = d49 + d48 + (d14 * d45) + (d10 * d44);
        double d50 = d19 * d46;
        double d51 = d23 * d47;
        out[13] = d51 + d50 + (d15 * d45) + (d11 * d44);
        double d52 = d20 * d46;
        double d53 = d24 * d47;
        out[14] = d53 + d52 + (d16 * d45) + (d12 * d44);
        double d54 = d46 * d21;
        double d55 = d47 * d25;
        out[15] = d55 + d54 + (d45 * d17) + (d44 * d13);
    }

    public static final void multiplyVectorByMatrix(double[] v3, double[] m2, double[] result) {
        h.g(v3, "v");
        h.g(m2, "m");
        h.g(result, "result");
        double d10 = v3[0];
        double d11 = v3[1];
        double d12 = v3[2];
        double d13 = v3[3];
        result[0] = (m2[12] * d13) + (m2[8] * d12) + (m2[4] * d11) + (m2[0] * d10);
        result[1] = (m2[13] * d13) + (m2[9] * d12) + (m2[5] * d11) + (m2[1] * d10);
        result[2] = (m2[14] * d13) + (m2[10] * d12) + (m2[6] * d11) + (m2[2] * d10);
        result[3] = (d13 * m2[15]) + (d12 * m2[11]) + (d11 * m2[7]) + (d10 * m2[3]);
    }

    public static final void resetIdentityMatrix(double[] matrix) {
        h.g(matrix, "matrix");
        matrix[14] = 0.0d;
        matrix[13] = 0.0d;
        matrix[12] = 0.0d;
        matrix[11] = 0.0d;
        matrix[9] = 0.0d;
        matrix[8] = 0.0d;
        matrix[7] = 0.0d;
        matrix[6] = 0.0d;
        matrix[4] = 0.0d;
        matrix[3] = 0.0d;
        matrix[2] = 0.0d;
        matrix[1] = 0.0d;
        matrix[15] = 1.0d;
        matrix[10] = 1.0d;
        matrix[5] = 1.0d;
        matrix[0] = 1.0d;
    }

    public static final double roundTo3Places(double n6) {
        return Math.round(n6 * 1000.0d) * 0.001d;
    }

    public static final double[] transpose(double[] m2) {
        h.g(m2, "m");
        return new double[]{m2[0], m2[4], m2[8], m2[12], m2[1], m2[5], m2[9], m2[13], m2[2], m2[6], m2[10], m2[14], m2[3], m2[7], m2[11], m2[15]};
    }

    public static final double[] v3Combine(double[] a2, double[] b10, double aScale, double bScale) {
        h.g(a2, "a");
        h.g(b10, "b");
        return new double[]{(b10[0] * bScale) + (a2[0] * aScale), (b10[1] * bScale) + (a2[1] * aScale), (bScale * b10[2]) + (aScale * a2[2])};
    }

    public static final double[] v3Cross(double[] a2, double[] b10) {
        h.g(a2, "a");
        h.g(b10, "b");
        double d10 = a2[1];
        double d11 = b10[2];
        double d12 = a2[2];
        double d13 = b10[1];
        double d14 = b10[0];
        double d15 = a2[0];
        return new double[]{(d10 * d11) - (d12 * d13), (d12 * d14) - (d11 * d15), (d15 * d13) - (d10 * d14)};
    }

    public static final double v3Dot(double[] a2, double[] b10) {
        h.g(a2, "a");
        h.g(b10, "b");
        return (a2[2] * b10[2]) + (a2[1] * b10[1]) + (a2[0] * b10[0]);
    }

    public static final double v3Length(double[] a2) {
        h.g(a2, "a");
        double d10 = a2[0];
        double d11 = a2[1];
        double d12 = (d11 * d11) + (d10 * d10);
        double d13 = a2[2];
        return Math.sqrt((d13 * d13) + d12);
    }

    public static final double[] v3Normalize(double[] vector, double norm) {
        h.g(vector, "vector");
        double d10 = 1;
        if (INSTANCE.isZero(norm)) {
            norm = v3Length(vector);
        }
        double d11 = d10 / norm;
        return new double[]{vector[0] * d11, vector[1] * d11, vector[2] * d11};
    }

    public final void applyScaleZ(double[] m2, double factor) {
        h.g(m2, "m");
        m2[10] = factor;
    }
}
