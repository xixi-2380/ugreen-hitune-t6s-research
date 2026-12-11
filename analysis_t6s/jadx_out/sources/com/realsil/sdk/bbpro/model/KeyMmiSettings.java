package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class KeyMmiSettings implements Parcelable {
    public static final byte BUD_PHYSICAL_DEFAULT_CHANNEL = 0;
    public static final byte BUD_PHYSICAL_L_CHANNEL = 1;
    public static final byte BUD_PHYSICAL_R_CHANNEL = 2;
    public static final Parcelable.Creator<KeyMmiSettings> CREATOR = new Parcelable.Creator<KeyMmiSettings>() { // from class: com.realsil.sdk.bbpro.model.KeyMmiSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KeyMmiSettings createFromParcel(Parcel parcel) {
            return new KeyMmiSettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public KeyMmiSettings[] newArray(int i3) {
            return new KeyMmiSettings[i3];
        }
    };
    public static final byte KEY_CALL_STATUS_CALL_IDLE = 0;
    public static final byte KEY_CALL_STATUS_NOT_CALL_IDLE = 1;
    public static final byte KEY_CLICK_LONG_PRESS = 4;
    public static final byte KEY_CLICK_MULTI_2 = 2;
    public static final byte KEY_CLICK_MULTI_3 = 3;
    public static final byte KEY_CLICK_SINGLE = 1;
    public static final byte KEY_CLICK_UTRAL_LONG_PRESS = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25766b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f25767d;

    public KeyMmiSettings() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getBud() {
        return this.f25765a;
    }

    public byte getClickType() {
        return this.c;
    }

    public byte getMmiIndex() {
        return this.f25767d;
    }

    public byte getScenario() {
        return this.f25766b;
    }

    public void setBud(byte b10) {
        this.f25765a = b10;
    }

    public void setClickType(byte b10) {
        this.c = b10;
    }

    public void setMmiIndex(byte b10) {
        this.f25767d = b10;
    }

    public void setScenario(byte b10) {
        this.f25766b = b10;
    }

    public String toString() {
        return String.format("bud=0x%02X,call=0x%02X,clickType=0x%02X,mmiIndex=0x%02X\n", Byte.valueOf(this.f25765a), Byte.valueOf(this.f25766b), Byte.valueOf(this.c), Byte.valueOf(this.f25767d));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25765a);
        parcel.writeByte(this.f25766b);
        parcel.writeByte(this.c);
        parcel.writeByte(this.f25767d);
    }

    public KeyMmiSettings(Parcel parcel) {
        this.f25765a = parcel.readByte();
        this.f25766b = parcel.readByte();
        this.c = parcel.readByte();
        this.f25767d = parcel.readByte();
    }
}
