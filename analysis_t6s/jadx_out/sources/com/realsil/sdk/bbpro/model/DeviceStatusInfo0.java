package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.realsil.sdk.bbpro.j.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DeviceStatusInfo0 implements Parcelable {
    public static final byte BUD_SIDE_LEFT = 1;
    public static final byte BUD_SIDE_RIGHT = 2;
    public static final byte BUD_TYPE_RWS = 1;
    public static final byte BUD_TYPE_STEREO = 0;
    public static final Parcelable.Creator<DeviceStatusInfo0> CREATOR = new Parcelable.Creator<DeviceStatusInfo0>() { // from class: com.realsil.sdk.bbpro.model.DeviceStatusInfo0.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceStatusInfo0 createFromParcel(Parcel parcel) {
            return new DeviceStatusInfo0(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceStatusInfo0[] newArray(int i3) {
            return new DeviceStatusInfo0[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25677b;
    public byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f25678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f25679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte f25681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte f25682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25683i;

    public DeviceStatusInfo0() {
        this.f25676a = (byte) 0;
        this.f25677b = (byte) 0;
        this.c = (byte) 0;
        this.f25678d = (byte) 0;
        this.f25679e = (byte) 0;
        this.f25680f = 0;
        this.f25681g = (byte) 0;
        this.f25682h = (byte) 0;
        this.f25683i = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setPrimaryBatStatus(int i3) {
        this.f25680f = i3;
    }

    public void setRwsBudSide(byte b10) {
        this.f25677b = b10;
    }

    public void setRwsDefaultChannel(byte b10, byte b11) {
        this.f25678d = b10;
        this.f25682h = b11;
    }

    public void setRwsDefaultRole(byte b10) {
        this.f25676a = b10;
    }

    public void setRwsPrimaryChannel(byte b10) {
        this.f25679e = b10;
    }

    public void setRwsState(byte b10) {
        this.c = b10;
    }

    public void setSecondaryBatStatus(int i3) {
        this.f25683i = i3;
    }

    public void setSecondaryRwsChannel(byte b10) {
        this.f25681g = b10;
    }

    public RwsInfo toRwsInfo(int i3, int i10) {
        RwsInfo rwsInfo = new RwsInfo();
        if (b.a(i3, i10) || b.a(i3)) {
            rwsInfo.isRws = this.f25676a != 0;
            if (this.f25677b == 1) {
                rwsInfo.activeBud = 2;
                rwsInfo.leftConnected = this.c == 1;
                rwsInfo.leftActiveChannel = this.f25681g;
                rwsInfo.leftBatteryValue = this.f25683i;
                rwsInfo.rightConnected = true;
                rwsInfo.rightActiveChannel = this.f25679e;
                rwsInfo.rightBatteryValue = this.f25680f;
                return rwsInfo;
            }
            rwsInfo.activeBud = 1;
            rwsInfo.leftConnected = true;
            rwsInfo.leftActiveChannel = this.f25679e;
            rwsInfo.leftBatteryValue = this.f25680f;
            rwsInfo.rightConnected = this.c == 1;
            rwsInfo.rightActiveChannel = this.f25681g;
            rwsInfo.rightBatteryValue = this.f25683i;
            return rwsInfo;
        }
        byte b10 = this.f25676a;
        if (b10 == 1) {
            rwsInfo.isRws = true;
            byte b11 = this.f25678d;
            if (b11 == 1) {
                rwsInfo.activeBud = 1;
                rwsInfo.leftConnected = true;
                rwsInfo.leftActiveChannel = this.f25679e;
                rwsInfo.leftBatteryValue = this.f25680f;
                rwsInfo.rightConnected = this.c == 1;
                rwsInfo.rightActiveChannel = this.f25681g;
                rwsInfo.rightBatteryValue = this.f25683i;
                return rwsInfo;
            }
            if (b11 == 2) {
                rwsInfo.activeBud = 2;
                rwsInfo.leftConnected = this.c == 1;
                rwsInfo.leftActiveChannel = this.f25681g;
                rwsInfo.leftBatteryValue = this.f25683i;
                rwsInfo.rightConnected = true;
                rwsInfo.rightActiveChannel = this.f25679e;
                rwsInfo.rightBatteryValue = this.f25680f;
                return rwsInfo;
            }
            rwsInfo.activeBud = 1;
            rwsInfo.leftConnected = true;
            rwsInfo.leftActiveChannel = this.f25679e;
            rwsInfo.leftBatteryValue = this.f25680f;
            rwsInfo.rightConnected = this.c == 1;
            rwsInfo.rightActiveChannel = this.f25681g;
            rwsInfo.rightBatteryValue = this.f25683i;
            return rwsInfo;
        }
        if (b10 != 2) {
            rwsInfo.isRws = false;
            rwsInfo.leftConnected = true;
            rwsInfo.leftActiveChannel = this.f25679e;
            rwsInfo.leftBatteryValue = this.f25680f;
            return rwsInfo;
        }
        rwsInfo.isRws = true;
        byte b12 = this.f25682h;
        if (b12 == 1) {
            rwsInfo.activeBud = 1;
            rwsInfo.leftConnected = true;
            rwsInfo.leftActiveChannel = this.f25681g;
            rwsInfo.leftBatteryValue = this.f25680f;
            rwsInfo.rightConnected = this.c == 1;
            rwsInfo.rightActiveChannel = this.f25679e;
            rwsInfo.rightBatteryValue = this.f25683i;
            return rwsInfo;
        }
        if (b12 == 2) {
            rwsInfo.activeBud = 2;
            rwsInfo.leftConnected = this.c == 1;
            rwsInfo.leftActiveChannel = this.f25679e;
            rwsInfo.leftBatteryValue = this.f25683i;
            rwsInfo.rightConnected = true;
            rwsInfo.rightActiveChannel = this.f25681g;
            rwsInfo.rightBatteryValue = this.f25680f;
            return rwsInfo;
        }
        rwsInfo.activeBud = 1;
        rwsInfo.leftConnected = true;
        rwsInfo.leftActiveChannel = this.f25681g;
        rwsInfo.leftBatteryValue = this.f25680f;
        rwsInfo.rightConnected = this.c == 1;
        rwsInfo.rightActiveChannel = this.f25679e;
        rwsInfo.rightBatteryValue = this.f25683i;
        return rwsInfo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25676a);
        parcel.writeByte(this.f25677b);
        parcel.writeByte(this.c);
        parcel.writeByte(this.f25678d);
        parcel.writeByte(this.f25679e);
        parcel.writeInt(this.f25680f);
        parcel.writeByte(this.f25681g);
        parcel.writeByte(this.f25682h);
        parcel.writeInt(this.f25683i);
    }

    public DeviceStatusInfo0(Parcel parcel) {
        this.f25676a = (byte) 0;
        this.f25677b = (byte) 0;
        this.c = (byte) 0;
        this.f25678d = (byte) 0;
        this.f25679e = (byte) 0;
        this.f25680f = 0;
        this.f25681g = (byte) 0;
        this.f25682h = (byte) 0;
        this.f25683i = 0;
        this.f25676a = parcel.readByte();
        this.f25677b = parcel.readByte();
        this.c = parcel.readByte();
        this.f25678d = parcel.readByte();
        this.f25679e = parcel.readByte();
        this.f25680f = parcel.readInt();
        this.f25681g = parcel.readByte();
        this.f25682h = parcel.readByte();
        this.f25683i = parcel.readInt();
    }
}
