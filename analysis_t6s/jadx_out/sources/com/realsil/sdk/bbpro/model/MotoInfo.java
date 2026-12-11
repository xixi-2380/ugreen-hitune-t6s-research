package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MotoInfo implements Parcelable {
    public static final Parcelable.Creator<MotoInfo> CREATOR = new Parcelable.Creator<MotoInfo>() { // from class: com.realsil.sdk.bbpro.model.MotoInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotoInfo createFromParcel(Parcel parcel) {
            return new MotoInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotoInfo[] newArray(int i3) {
            return new MotoInfo[i3];
        }
    };
    public static final byte MOTOR_STATUS_DISABLE = 0;
    public static final byte MOTOR_STATUS_ENABLE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25769b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25772f;

    public MotoInfo() {
        this.f25768a = (byte) 0;
        this.f25769b = (byte) 0;
        this.c = (byte) 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getMotorStatus() {
        return this.f25769b;
    }

    public int getVibrateCount() {
        return this.f25772f;
    }

    public int getVibrateOffTime() {
        return this.f25771e;
    }

    public int getVibrateOnTime() {
        return this.f25770d;
    }

    public byte getVibrationStatus() {
        return this.c;
    }

    public boolean isFeatureSupported() {
        return this.f25768a == 1;
    }

    public void setMotorFeature(byte b10) {
        this.f25768a = b10;
    }

    public void setMotorStatus(byte b10) {
        this.f25769b = b10;
    }

    public void setVibrateCount(int i3) {
        this.f25772f = i3;
    }

    public void setVibrateOffTime(int i3) {
        this.f25771e = i3;
    }

    public void setVibrateOnTime(int i3) {
        this.f25770d = i3;
    }

    public void setVibrationStatus(byte b10) {
        this.c = b10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MotoInfo {");
        Locale locale = Locale.US;
        sb2.append("\n\tsupported=" + isFeatureSupported());
        if (isFeatureSupported()) {
            sb2.append("\n\tmotorStatus=" + ((int) this.f25769b) + ", vibrationStatus=" + ((int) this.c));
            int i3 = this.f25770d;
            int i10 = this.f25771e;
            int i11 = this.f25772f;
            StringBuilder sbL = d.l(i3, i10, "\n\tvibrateOnTime=", ", vibrateOffTime=", ", vibrateCount=");
            sbL.append(i11);
            sb2.append(sbL.toString());
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public boolean updateParameters(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        int i3 = ((bArr[0] & 255) | (bArr[1] << 8)) & 65535;
        int i10 = 65535 & ((bArr[3] << 8) | (bArr[2] & 255));
        setVibrateOnTime(i3);
        setVibrateOffTime(i10);
        setVibrateCount(bArr[4] & 255);
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25768a);
        parcel.writeByte(this.f25769b);
        parcel.writeByte(this.c);
        parcel.writeInt(this.f25770d);
        parcel.writeInt(this.f25771e);
        parcel.writeInt(this.f25772f);
    }

    public MotoInfo(Parcel parcel) {
        this.f25768a = (byte) 0;
        this.f25769b = (byte) 0;
        this.c = (byte) 0;
        this.f25768a = parcel.readByte();
        this.f25769b = parcel.readByte();
        this.c = parcel.readByte();
        this.f25770d = parcel.readInt();
        this.f25771e = parcel.readInt();
        this.f25772f = parcel.readInt();
    }
}
