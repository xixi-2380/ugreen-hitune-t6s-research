package com.realsil.sdk.bbpro;

import F6.b;
import com.realsil.sdk.bbpro.authentication.BindKeyInfo;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DspConfig {
    static {
        try {
            System.loadLibrary("DspConfig");
        } catch (UnsatisfiedLinkError e10) {
            b.k(e10.toString());
            System.err.println("Cannot load libDspConfig:\n " + e10.toString());
        }
    }

    public native BindKeyInfo authen();

    public native byte[] calculateEq(double d10, double d11, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr);

    public byte[] calculateEqNative(double d10, double d11, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        if (i3 <= 0) {
            b.k("invalid stageNum <= 0");
            return null;
        }
        if (dArr == null || dArr.length < i3) {
            b.k("invalid gains:" + Arrays.toString(dArr));
            return null;
        }
        if (dArr2 == null || dArr2.length < i3) {
            b.k("invalid freq:" + Arrays.toString(dArr2));
            return null;
        }
        if (dArr3 == null || dArr3.length < i3) {
            b.k("invalid q:" + Arrays.toString(dArr3));
            return null;
        }
        for (int i10 = 0; i10 < i3; i10++) {
            double d12 = dArr[i10];
            double d13 = dArr3[i10];
            double d14 = dArr2[i10];
            if (d12 > 24.0d || d12 < -24.0d) {
                Locale locale = Locale.US;
                b.k("gain should between:[-24~24]");
                return null;
            }
            if (d13 <= 0.0d) {
                b.k("q should between:(0, INF]");
                return null;
            }
            if (d14 <= 0.0d) {
                b.k("freq should between:(0, Fs/2]");
                return null;
            }
        }
        return calculateEq(d10, d11, i3, dArr, dArr2, dArr3, iArr);
    }

    public native BindKeyInfo calculateShareKey(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public native double[] correctGains(double d10, int i3, double[] dArr, double[] dArr2, double[] dArr3);

    public native byte[] encryptAuthData(byte[] bArr);

    public native byte[] encryptAuthDataTest(byte[] bArr, byte[] bArr2);

    public native byte[] encryptAuthDataTest2();

    public native String getMessage();

    public native SigProcEQ_T parseEq(byte[] bArr, int i3);

    public native boolean verifyEncryptData(byte[] bArr);

    public native byte[] wrapperAuthData(byte[] bArr);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SigProcEQ_T {
        public static final int MAX_EQ_STAGE_NUM = 10;
        public int Accuracy;
        public int[] BiquadType;
        public double[] Freq;
        public double[] Gain;
        public double GlobalGain;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public double[] f25214Q;
        public int SampleFreq;
        public int StageNum;

        public SigProcEQ_T() {
            this.Freq = new double[10];
            this.Gain = new double[10];
            this.f25214Q = new double[10];
            this.BiquadType = new int[10];
        }

        public SigProcEQ_T(int i3, double d10, int i10, int i11, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
            this.StageNum = i3;
            this.GlobalGain = d10;
            this.SampleFreq = i10;
            this.Accuracy = i11;
            this.Freq = dArr;
            this.Gain = dArr2;
            this.f25214Q = dArr3;
            this.BiquadType = iArr;
        }
    }
}
