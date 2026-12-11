package com.jieli.jl_fatfs.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FatWriteOp implements Parcelable {
    public static final Parcelable.Creator<FatWriteOp> CREATOR = new Parcelable.Creator<FatWriteOp>() { // from class: com.jieli.jl_fatfs.model.FatWriteOp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FatWriteOp createFromParcel(Parcel parcel) {
            return new FatWriteOp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FatWriteOp[] newArray(int i3) {
            return new FatWriteOp[i3];
        }
    };
    private byte[] data;
    private int offset;
    private int size;

    public FatWriteOp() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getSize() {
        return this.size;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setSize(int i3) {
        this.size = i3;
    }

    public String toString() {
        return "FatWriteOp{offset=" + this.offset + ", size=" + this.size + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.offset);
        parcel.writeInt(this.size);
        parcel.writeByteArray(this.data);
    }

    public FatWriteOp(Parcel parcel) {
        this.offset = parcel.readInt();
        this.size = parcel.readInt();
        this.data = parcel.createByteArray();
    }
}
