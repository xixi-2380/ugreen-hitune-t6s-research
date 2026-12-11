package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DspParams implements Parcelable {
    public static final Parcelable.Creator<DspParams> CREATOR = new Parcelable.Creator<DspParams>() { // from class: com.realsil.sdk.bbpro.model.DspParams.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DspParams createFromParcel(Parcel parcel) {
            return new DspParams(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DspParams[] newArray(int i3) {
            return new DspParams[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25752b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25755f;

    public DspParams(byte[] bArr) {
        if (bArr == null || bArr.length <= 18) {
            return;
        }
        this.f25751a = bArr[0] & 255;
        this.f25752b = bArr[1] & 255;
        this.c = (bArr[5] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[4] << 16) | (bArr[3] << 8) | (bArr[2] & 255);
        this.f25753d = (bArr[9] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[8] << 16) | (bArr[7] << 8) | (bArr[6] & 255);
        this.f25754e = (bArr[13] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[12] << 16) | (bArr[11] << 8) | (bArr[10] & 255);
        this.f25755f = (bArr[14] & 255) | (bArr[17] << BinaryMemcacheOpcodes.FLUSHQ) | (bArr[16] << 16) | (bArr[15] << 8);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getPatchVersion() {
        return this.f25754e;
    }

    public int getRamVersion() {
        return this.f25753d;
    }

    public int getRomVersion() {
        return this.c;
    }

    public int getSampleRate() {
        return this.f25752b;
    }

    public int getScenario() {
        return this.f25751a;
    }

    public int getSdkVersion() {
        return this.f25755f;
    }

    public void setPatchVersion(int i3) {
        this.f25754e = i3;
    }

    public void setRamVersion(int i3) {
        this.f25753d = i3;
    }

    public void setRomVersion(int i3) {
        this.c = i3;
    }

    public void setSampleRate(int i3) {
        this.f25752b = i3;
    }

    public void setScenario(int i3) {
        this.f25751a = i3;
    }

    public void setSdkVersion(int i3) {
        this.f25755f = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("scenario=" + this.f25751a);
        sb2.append(", sampleRate=" + this.f25752b);
        sb2.append(", romVersion=" + this.c);
        sb2.append(", ramVersion=" + this.f25753d);
        sb2.append(", patchVersion=" + this.f25754e);
        sb2.append(", sdkVersion=" + this.f25755f);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25751a);
        parcel.writeInt(this.f25752b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25753d);
        parcel.writeInt(this.f25754e);
        parcel.writeInt(this.f25755f);
    }

    public DspParams(int i3, int i10, int i11, int i12, int i13, int i14) {
        this.f25751a = i3;
        this.f25752b = i10;
        this.c = i11;
        this.f25753d = i12;
        this.f25754e = i13;
        this.f25755f = i14;
    }

    public DspParams(Parcel parcel) {
        this.f25751a = parcel.readInt();
        this.f25752b = parcel.readInt();
        this.c = parcel.readInt();
        this.f25753d = parcel.readInt();
        this.f25754e = parcel.readInt();
        this.f25755f = parcel.readInt();
    }
}
