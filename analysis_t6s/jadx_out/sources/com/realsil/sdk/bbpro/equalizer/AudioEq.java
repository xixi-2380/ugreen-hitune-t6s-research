package com.realsil.sdk.bbpro.equalizer;

import android.os.Parcel;
import android.os.Parcelable;
import com.th3rdwave.safeareacontext.g;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AudioEq implements Parcelable {
    public static final int ALL_EQ_TYPE = 8;
    public static final int ALL_PASS_FILTER = 7;
    public static final int BANDPASS_FILTER = 5;
    public static final int BANDREJECT_FILTER = 6;
    public static final int HIGHPASS_FILTER = 4;
    public static final int LOWPASS_FILTER = 3;
    public static final int MAX_DB_VALUE = 12;
    public static final int MAX_DB_VALUE_EX = 24;
    public static final int MAX_EQ_STAGE_NUM = 10;
    public static final int MIN_DB_VALUE = -12;
    public static final int MIN_DB_VALUE_EX = -24;
    public static final int PARSE_EQ_DATA_LENGTH = 212;
    public static final int PEAK_FILTER = 0;
    public static final int SEND_EQ_DATA_LENGTH = 204;
    public static final int SHELVING_HP_FILTER = 2;
    public static final int SHELVING_LP_FILTER = 1;
    public static final int SW_EQ_DATA_LENGTH = 208;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f25427b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double[] f25429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double[] f25430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double[] f25431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f25432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f25433i;
    public static final double[] FREQ = {32.0d, 64.0d, 125.0d, 250.0d, 500.0d, 1000.0d, 2000.0d, 4000.0d, 8000.0d, 16000.0d};

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final double[] f25425Q = {2.0d, 2.0d, 2.0d, 2.0d, 2.0d, 2.0d, 2.0d, 2.0d, 2.0d, 2.0d};
    public static final double[] GAIN_FLAT = {0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
    public static final int[] BIQUAD_TYPE = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static final Parcelable.Creator<AudioEq> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AudioEq createFromParcel(Parcel parcel) {
            return new AudioEq(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AudioEq[] newArray(int i3) {
            return new AudioEq[i3];
        }
    }

    public AudioEq() {
        this.f25426a = 10;
        this.f25427b = 0.0d;
        this.c = (byte) 3;
        this.f25429e = FREQ;
        this.f25430f = f25425Q;
        this.f25431g = GAIN_FLAT;
        this.f25432h = BIQUAD_TYPE;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAccuracy() {
        return this.f25428d;
    }

    public int[] getBiquadType() {
        return this.f25432h;
    }

    public double[] getFreq() {
        return this.f25429e;
    }

    public double[] getGains() {
        return this.f25431g;
    }

    public double getGlobalGain() {
        return this.f25427b;
    }

    public double[] getQ() {
        return this.f25430f;
    }

    public byte getSampleRate() {
        return this.c;
    }

    public int getStageNum() {
        return this.f25426a;
    }

    public int getStateNum() {
        return this.f25426a;
    }

    public void setAccuracy(int i3) {
        this.f25428d = i3;
    }

    public void setBiquadType(int[] iArr) {
        this.f25432h = iArr;
    }

    public void setFreq(double[] dArr) {
        this.f25429e = dArr;
    }

    public void setGains(double[] dArr) {
        this.f25431g = dArr;
    }

    public void setGlobalGain(double d10) {
        this.f25427b = d10;
    }

    public void setQ(double[] dArr) {
        this.f25430f = dArr;
    }

    public void setSampleRate(byte b10) {
        this.c = b10;
    }

    public void setStageNum(int i3) {
        this.f25426a = i3;
    }

    public void setStateNum(int i3) {
        this.f25426a = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioEq {");
        byte[] bArr = this.f25433i;
        if (bArr != null) {
            Locale locale = Locale.US;
            sb2.append("\neqData=(" + bArr.length + ")" + g.d(this.f25433i));
        }
        sb2.append(String.format(Locale.US, "\n\tStageNum=%d, globalGain=%f, sampleRate=%d, accuracy=%d", Integer.valueOf(this.f25426a), Double.valueOf(this.f25427b), Byte.valueOf(this.c), Integer.valueOf(this.f25428d)));
        sb2.append("\n\tfreq=" + Arrays.toString(this.f25429e));
        sb2.append("\n\tgain=" + Arrays.toString(this.f25431g));
        sb2.append("\n\tQ=" + Arrays.toString(this.f25430f));
        sb2.append("\n\tbiquadType=" + Arrays.toString(this.f25432h));
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25426a);
        parcel.writeDouble(this.f25427b);
        parcel.writeByte(this.c);
        parcel.writeInt(this.f25428d);
        parcel.writeDoubleArray(this.f25429e);
        parcel.writeDoubleArray(this.f25430f);
        parcel.writeDoubleArray(this.f25431g);
        parcel.writeIntArray(this.f25432h);
        parcel.writeByteArray(this.f25433i);
    }

    public AudioEq(double[] dArr, double[] dArr2, double[] dArr3) {
        this.f25426a = 10;
        this.f25427b = 0.0d;
        this.c = (byte) 3;
        this.f25432h = BIQUAD_TYPE;
        this.f25429e = dArr;
        this.f25430f = dArr2;
        this.f25431g = dArr3;
    }

    public AudioEq(int i3, double[] dArr, double[] dArr2, double[] dArr3) {
        this.f25427b = 0.0d;
        this.c = (byte) 3;
        this.f25432h = BIQUAD_TYPE;
        this.f25426a = i3;
        this.f25429e = dArr;
        this.f25430f = dArr2;
        this.f25431g = dArr3;
    }

    public AudioEq(int i3, double d10, byte b10, int i10, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr) {
        this(i3, d10, b10, i10, dArr, dArr2, dArr3, iArr, null);
    }

    public AudioEq(int i3, double d10, byte b10, int i10, double[] dArr, double[] dArr2, double[] dArr3, int[] iArr, byte[] bArr) {
        this.f25426a = i3;
        this.f25427b = d10;
        this.c = b10;
        this.f25428d = i10;
        this.f25429e = dArr;
        this.f25430f = dArr2;
        this.f25431g = dArr3;
        this.f25432h = iArr;
        this.f25433i = bArr;
    }

    public AudioEq(Parcel parcel) {
        this.f25426a = 10;
        this.f25427b = 0.0d;
        this.c = (byte) 3;
        this.f25429e = FREQ;
        this.f25430f = f25425Q;
        this.f25431g = GAIN_FLAT;
        this.f25432h = BIQUAD_TYPE;
        this.f25426a = parcel.readInt();
        this.f25427b = parcel.readDouble();
        this.c = parcel.readByte();
        this.f25428d = parcel.readInt();
        this.f25429e = parcel.createDoubleArray();
        this.f25430f = parcel.createDoubleArray();
        this.f25431g = parcel.createDoubleArray();
        this.f25432h = parcel.createIntArray();
        this.f25433i = parcel.createByteArray();
    }
}
