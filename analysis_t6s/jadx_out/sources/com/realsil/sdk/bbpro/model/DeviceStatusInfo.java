package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DeviceStatusInfo implements Parcelable {
    public static final byte BUD_SIDE_LEFT = 1;
    public static final byte BUD_SIDE_RIGHT = 2;
    public static final byte BUD_TYPE_RWS = 1;
    public static final byte BUD_TYPE_STEREO = 0;
    public static final Parcelable.Creator<DeviceStatusInfo> CREATOR = new Parcelable.Creator<DeviceStatusInfo>() { // from class: com.realsil.sdk.bbpro.model.DeviceStatusInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceStatusInfo createFromParcel(Parcel parcel) {
            return new DeviceStatusInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceStatusInfo[] newArray(int i3) {
            return new DeviceStatusInfo[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25670b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f25672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25675h;

    public DeviceStatusInfo() {
        this.f25669a = (byte) 0;
        this.f25670b = (byte) 1;
        this.c = (byte) 0;
        this.f25672e = (byte) 0;
        this.f25674g = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getActiveBudSide() {
        return this.f25670b;
    }

    public int getCaseBatteryValue() {
        return this.f25675h;
    }

    public byte getLchActiveChannel() {
        return this.c;
    }

    public int getLchBatteryValue() {
        return this.f25671d;
    }

    public byte getRchActiveChannel() {
        return this.f25672e;
    }

    public int getRchBatteryValue() {
        return this.f25673f;
    }

    public boolean isActiveConnected() {
        return this.f25671d > 0;
    }

    public boolean isCaseBatterySupported() {
        return this.f25674g;
    }

    public boolean isLchConnected() {
        return this.f25671d > 0;
    }

    public boolean isRchConnected() {
        return this.f25673f > 0;
    }

    public boolean isRws() {
        return this.f25669a == 1;
    }

    public RwsInfo toRwsInfo() {
        RwsInfo rwsInfo = new RwsInfo();
        rwsInfo.isRws = isRws();
        rwsInfo.activeBud = getActiveBudSide();
        rwsInfo.leftConnected = isLchConnected();
        rwsInfo.leftActiveChannel = this.c;
        rwsInfo.leftBatteryValue = this.f25671d;
        rwsInfo.rightConnected = isRchConnected();
        rwsInfo.rightActiveChannel = this.f25672e;
        rwsInfo.rightBatteryValue = this.f25673f;
        rwsInfo.caseBatterySupported = this.f25674g;
        rwsInfo.caseBatteryValue = this.f25675h;
        return rwsInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25669a);
        parcel.writeByte(this.f25670b);
        parcel.writeByte(this.c);
        parcel.writeInt(this.f25671d);
        parcel.writeByte(this.f25672e);
        parcel.writeInt(this.f25673f);
        parcel.writeByte(this.f25674g ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f25675h);
    }

    public DeviceStatusInfo(byte b10, byte b11, byte b12, int i3, byte b13, int i10, boolean z10, int i11) {
        this.f25669a = b10;
        this.f25670b = b11;
        this.c = b12;
        this.f25671d = i3;
        this.f25672e = b13;
        this.f25673f = i10;
        this.f25674g = z10;
        this.f25675h = i11;
    }

    public DeviceStatusInfo(Parcel parcel) {
        this.f25669a = (byte) 0;
        this.f25670b = (byte) 1;
        this.c = (byte) 0;
        this.f25672e = (byte) 0;
        this.f25674g = false;
        this.f25669a = parcel.readByte();
        this.f25670b = parcel.readByte();
        this.c = parcel.readByte();
        this.f25671d = parcel.readInt();
        this.f25672e = parcel.readByte();
        this.f25673f = parcel.readInt();
        this.f25674g = parcel.readByte() != 0;
        this.f25675h = parcel.readInt();
    }
}
