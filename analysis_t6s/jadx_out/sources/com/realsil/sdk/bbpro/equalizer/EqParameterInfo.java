package com.realsil.sdk.bbpro.equalizer;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EqParameterInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double f25439a = Math.pow(2.0d, 10.0d);
    public int accuracy = 16384;
    public int[] biquadType;
    public double[] freq;
    public double[] gains;
    public double globalGain;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double[] f25440q;
    public byte samplingFreqIndex;
    public int stageNum;

    public EqParameterInfo(double d10, byte b10, int i3, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        this.globalGain = 0.0d;
        this.freq = AudioEq.FREQ;
        this.f25440q = AudioEq.f25425Q;
        this.gains = AudioEq.GAIN_FLAT;
        this.globalGain = d10;
        this.samplingFreqIndex = b10;
        this.stageNum = i3;
        this.freq = dArr;
        this.f25440q = dArr2;
        this.gains = dArr3;
        this.biquadType = iArr;
    }

    public static double a(int i3, double d10) {
        return (32768 & i3) == 0 ? ((double) i3) / d10 : 0.0d - (((double) (((~i3) + 1) & 65535)) / d10);
    }

    public static double b(int i3, double d10) {
        return (i3 & 2048) == 0 ? ((double) i3) / d10 : 0.0d - (((double) (((~i3) + 1) & 65535)) / d10);
    }

    public static EqParameterInfo parse(byte[] bArr) {
        if (bArr != null) {
            int i3 = 4;
            if (bArr.length >= 4) {
                byte b10 = bArr[0];
                int i10 = b10 & 15;
                byte b11 = (byte) ((b10 >> 4) & 15);
                double dA = a(((bArr[3] << 8) | (bArr[2] & 255)) & 65535, f25439a);
                if (i10 > 10) {
                    Locale locale = Locale.US;
                    F6.b.i("invalid stageNum(" + i10 + ")");
                    return null;
                }
                int length = bArr.length - 4;
                if (i10 * 8 > length) {
                    Locale locale2 = Locale.US;
                    F6.b.i("invalid paramLen(" + length + "),stageNum=" + i10);
                    return null;
                }
                F6.b.i(String.format(Locale.US, "parse:stageNum=%d, samplingFreqIndex=%02X, globalGain=%f", Integer.valueOf(i10), Byte.valueOf(b11), Double.valueOf(dA)));
                double[] dArrCopyOf = Arrays.copyOf(AudioEq.FREQ, 10);
                double[] dArrCopyOf2 = Arrays.copyOf(AudioEq.f25425Q, 10);
                double[] dArrCopyOf3 = Arrays.copyOf(AudioEq.GAIN_FLAT, 10);
                int[] iArrCopyOf = Arrays.copyOf(AudioEq.BIQUAD_TYPE, 10);
                for (int i11 = 0; i11 < i10; i11++) {
                    iArrCopyOf[i11] = bArr[i3] & 15;
                    dArrCopyOf3[i11] = a(((bArr[i3 + 3] << 8) | (bArr[i3 + 2] & 255)) & 65535, f25439a);
                    dArrCopyOf[i11] = (bArr[i3 + 5] << 8) | (bArr[i3 + 4] & 255);
                    dArrCopyOf2[i11] = ((bArr[i3 + 7] << 8) | (bArr[i3 + 6] & 255)) / 100.0f;
                    i3 += 8;
                }
                return new EqParameterInfo(dA, b11, i10, dArrCopyOf, dArrCopyOf2, dArrCopyOf3, iArrCopyOf);
            }
        }
        F6.b.i("invalid packet");
        return null;
    }

    public static EqParameterInfo parseV11(byte[] bArr) {
        if (bArr != null) {
            int i3 = 4;
            if (bArr.length >= 4) {
                byte b10 = bArr[0];
                int i10 = b10 & 15;
                byte b11 = (byte) ((b10 >> 4) & 15);
                char c = 3;
                int i11 = 255;
                double dA = a(((bArr[3] << 8) | (bArr[2] & 255)) & 65535, 100.0d);
                if (i10 > 10) {
                    Locale locale = Locale.US;
                    F6.b.i("invalid stageNum(" + i10 + ")");
                    return null;
                }
                int length = bArr.length - 4;
                if (i10 * 5 > length) {
                    Locale locale2 = Locale.US;
                    F6.b.i("invalid paramLen(" + length + "),stageNum=" + i10);
                    return null;
                }
                double[] dArrCopyOf = Arrays.copyOf(AudioEq.FREQ, 10);
                double[] dArrCopyOf2 = Arrays.copyOf(AudioEq.f25425Q, 10);
                double[] dArrCopyOf3 = Arrays.copyOf(AudioEq.GAIN_FLAT, 10);
                int[] iArrCopyOf = Arrays.copyOf(AudioEq.BIQUAD_TYPE, 10);
                int i12 = 0;
                while (i12 < i10) {
                    byte b12 = bArr[i3];
                    iArrCopyOf[i12] = b12 & 7;
                    byte b13 = bArr[i3 + 1];
                    char c10 = c;
                    dArrCopyOf2[i12] = (((b12 >> 3) & 31) | ((b13 << 5) & 992)) / 100.0f;
                    int i13 = i3 + 3;
                    dArrCopyOf3[i12] = b((((((b13 & 224) >> 5) & i11) | (bArr[i3 + 2] << 3)) & 2047) | (((bArr[i13] & 1) == 0 ? 0 : i11) << 11), 100.0d);
                    dArrCopyOf[i12] = ((bArr[i13] >> 1) & 127) | ((bArr[i3 + 4] << 7) & 32640);
                    i3 += 5;
                    i12++;
                    b11 = b11;
                    c = c10;
                    i11 = 255;
                }
                return new EqParameterInfo(dA, b11, i10, dArrCopyOf, dArrCopyOf2, dArrCopyOf3, iArrCopyOf);
            }
        }
        F6.b.i("invalid packet");
        return null;
    }

    public static EqParameterInfo parseV30(byte[] bArr) {
        if (bArr != null) {
            int i3 = 4;
            if (bArr.length >= 4) {
                int i10 = 0;
                int i11 = bArr[0] & 15;
                double d10 = -7;
                double dPow = Math.pow(2.0d, d10) * ((double) com.facebook.imagepipeline.nativecode.b.n0(2, bArr));
                char c = '\n';
                if (i11 > 10) {
                    Locale locale = Locale.US;
                    F6.b.i("invalid stageNum(" + i11 + ")");
                    return null;
                }
                int length = bArr.length - 4;
                if (i11 * 10 > length) {
                    Locale locale2 = Locale.US;
                    F6.b.i("invalid paramLen(" + length + "),stageNum=" + i11);
                    return null;
                }
                double[] dArrCopyOf = Arrays.copyOf(AudioEq.FREQ, 10);
                double[] dArrCopyOf2 = Arrays.copyOf(AudioEq.f25425Q, 10);
                double[] dArrCopyOf3 = Arrays.copyOf(AudioEq.GAIN_FLAT, 10);
                int[] iArrCopyOf = Arrays.copyOf(AudioEq.BIQUAD_TYPE, 10);
                int i12 = 0;
                while (i12 < i11) {
                    int i13 = i3;
                    dArrCopyOf[i12] = com.facebook.imagepipeline.nativecode.b.l0(i3, i10, bArr);
                    dArrCopyOf2[i12] = Math.pow(2.0d, -10) * ((double) com.facebook.imagepipeline.nativecode.b.n0(i13 + 4, bArr));
                    dArrCopyOf3[i12] = Math.pow(2.0d, d10) * ((double) com.facebook.imagepipeline.nativecode.b.n0(i13 + 6, bArr));
                    iArrCopyOf[i12] = bArr[i13 + 8];
                    i3 = i13 + 10;
                    i12++;
                    c = c;
                    dArrCopyOf = dArrCopyOf;
                    i10 = 0;
                }
                return new EqParameterInfo(dPow, (byte) 0, i11, dArrCopyOf, dArrCopyOf2, dArrCopyOf3, iArrCopyOf);
            }
        }
        F6.b.i("invalid packet");
        return null;
    }

    public final byte[] c() {
        int i3 = this.stageNum;
        int i10 = 4;
        byte[] bArr = new byte[(i3 * 10) + 4];
        bArr[0] = (byte) (i3 & 15);
        int iR = com.ugreen.unisdk.h6magic.custom.ota.a.r(this.globalGain, 7);
        bArr[2] = (byte) (iR & 255);
        bArr[3] = (byte) ((iR >> 8) & 255);
        for (int i11 = 0; i11 < this.stageNum; i11++) {
            int iR2 = com.ugreen.unisdk.h6magic.custom.ota.a.r(this.f25440q[i11], 10);
            int iR3 = com.ugreen.unisdk.h6magic.custom.ota.a.r(this.gains[i11], 7);
            int i12 = (int) this.freq[i11];
            bArr[i10] = (byte) (i12 & 255);
            bArr[i10 + 1] = (byte) ((i12 >> 8) & 255);
            bArr[i10 + 2] = (byte) ((i12 >> 16) & 255);
            bArr[i10 + 3] = (byte) ((i12 >> 24) & 255);
            bArr[i10 + 4] = (byte) (iR2 & 255);
            bArr[i10 + 5] = (byte) ((iR2 >> 8) & 255);
            bArr[i10 + 6] = (byte) (iR3 & 255);
            bArr[i10 + 7] = (byte) ((iR3 >> 8) & 255);
            bArr[i10 + 8] = (byte) (this.biquadType[i11] & 255);
            i10 += 10;
        }
        return bArr;
    }

    public byte[] encode(int i3) {
        if (i3 >= 768) {
            return c();
        }
        if (i3 == 256) {
            return a();
        }
        if (i3 == 257 || i3 >= 258) {
            return b();
        }
        return null;
    }

    public AudioEq toAudioEq() {
        return new AudioEq(this.stageNum, this.globalGain, this.samplingFreqIndex, this.accuracy, this.freq, this.f25440q, this.gains, this.biquadType, null);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EqParameterInfo {");
        sb2.append(String.format(Locale.US, "\nStageNum=%d, globalGain=%f, sampleRate=%d", Integer.valueOf(this.stageNum), Double.valueOf(this.globalGain), Byte.valueOf(this.samplingFreqIndex)));
        sb2.append("\nFreq=" + Arrays.toString(this.freq));
        sb2.append("\nGain=" + Arrays.toString(this.gains));
        sb2.append("\nQ=" + Arrays.toString(this.f25440q));
        sb2.append("\nbiquadType=" + Arrays.toString(this.biquadType));
        sb2.append("\n}");
        return sb2.toString();
    }

    public final byte[] a() {
        int i3 = this.stageNum;
        int i10 = 4;
        byte[] bArr = new byte[(i3 * 8) + 4];
        bArr[0] = (byte) ((i3 & 15) | ((this.samplingFreqIndex & 15) << 4));
        int i11 = (int) (this.globalGain * f25439a);
        bArr[2] = (byte) (i11 & 255);
        bArr[3] = (byte) ((i11 >> 8) & 255);
        for (int i12 = 0; i12 < this.stageNum; i12++) {
            bArr[i10] = (byte) (this.biquadType[i12] & 15);
            int i13 = (int) (this.gains[i12] * f25439a);
            bArr[i10 + 2] = (byte) (i13 & 255);
            bArr[i10 + 3] = (byte) ((i13 >> 8) & 255);
            int i14 = (int) this.freq[i12];
            bArr[i10 + 4] = (byte) (i14 & 255);
            bArr[i10 + 5] = (byte) ((i14 >> 8) & 255);
            int i15 = (int) (this.f25440q[i12] * 100.0d);
            bArr[i10 + 6] = (byte) (i15 & 255);
            bArr[i10 + 7] = (byte) ((i15 >> 8) & 255);
            i10 += 8;
        }
        return bArr;
    }

    public final byte[] b() {
        int i3 = this.stageNum;
        int i10 = 4;
        byte[] bArr = new byte[(i3 * 5) + 4];
        bArr[0] = (byte) ((i3 & 15) | ((this.samplingFreqIndex & 15) << 4));
        int i11 = (int) (this.globalGain * 100.0d);
        bArr[2] = (byte) (i11 & 255);
        bArr[3] = (byte) ((i11 >> 8) & 255);
        for (int i12 = 0; i12 < this.stageNum; i12++) {
            int i13 = (int) (this.f25440q[i12] * 100.0d);
            int i14 = (int) (this.gains[i12] * 100.0d);
            int i15 = (int) this.freq[i12];
            if (i14 < 0) {
                i14 = (~(-i14)) & 65535;
            }
            int i16 = (i13 << 3) | (this.biquadType[i12] & 7) | ((i14 & 4095) << 13) | ((i15 & 127) << 25);
            bArr[i10] = (byte) (i16 & 255);
            bArr[i10 + 1] = (byte) ((i16 >> 8) & 255);
            bArr[i10 + 2] = (byte) ((i16 >> 16) & 255);
            bArr[i10 + 3] = (byte) ((i16 >> 24) & 255);
            bArr[i10 + 4] = (byte) ((i15 >> 7) & 255);
            i10 += 5;
        }
        return bArr;
    }

    public static EqParameterInfo parse(AudioEq audioEq) {
        return new EqParameterInfo(audioEq.getGlobalGain(), audioEq.getSampleRate(), audioEq.getStageNum(), audioEq.getFreq(), audioEq.getQ(), audioEq.getGains(), audioEq.getBiquadType());
    }
}
