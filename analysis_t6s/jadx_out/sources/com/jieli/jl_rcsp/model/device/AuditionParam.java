package com.jieli.jl_rcsp.model.device;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class AuditionParam implements Parcelable {
    public static final Parcelable.Creator<AuditionParam> CREATOR = new Parcelable.Creator<AuditionParam>() { // from class: com.jieli.jl_rcsp.model.device.AuditionParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuditionParam createFromParcel(Parcel parcel) {
            return new AuditionParam(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuditionParam[] newArray(int i3) {
            return new AuditionParam[i3];
        }
    };
    private int cluster;
    private byte dev;
    private String name;
    private byte op;
    private byte type;

    public AuditionParam() {
        this.op = (byte) 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCluster() {
        return this.cluster;
    }

    public byte[] getData() {
        byte[] bArr = {this.op, this.type, this.dev, 0, 0, 0, 0};
        System.arraycopy(CHexConver.intToBigBytes(this.cluster), 0, bArr, 3, 4);
        return bArr;
    }

    public byte getDev() {
        return this.dev;
    }

    public String getName() {
        return this.name;
    }

    public byte getOp() {
        return this.op;
    }

    public byte getType() {
        return this.type;
    }

    public void setCluster(int i3) {
        this.cluster = i3;
    }

    public void setDev(byte b10) {
        this.dev = b10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(byte b10) {
        this.type = b10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AuditionParam{op=");
        sb2.append((int) this.op);
        sb2.append(", type=");
        sb2.append((int) this.type);
        sb2.append(", dev=");
        sb2.append((int) this.dev);
        sb2.append(", cluster=");
        sb2.append(this.cluster);
        sb2.append(", name='");
        return d1.p(this.name, "'}", sb2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.op);
        parcel.writeByte(this.type);
        parcel.writeByte(this.dev);
        parcel.writeInt(this.cluster);
        parcel.writeString(this.name);
    }

    public AuditionParam(Parcel parcel) {
        this.op = parcel.readByte();
        this.type = parcel.readByte();
        this.dev = parcel.readByte();
        this.cluster = parcel.readInt();
        this.name = parcel.readString();
    }
}
