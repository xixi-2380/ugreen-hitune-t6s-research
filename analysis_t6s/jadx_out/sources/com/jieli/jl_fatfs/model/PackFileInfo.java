package com.jieli.jl_fatfs.model;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PackFileInfo implements Parcelable {
    public static final Parcelable.Creator<PackFileInfo> CREATOR = new Parcelable.Creator<PackFileInfo>() { // from class: com.jieli.jl_fatfs.model.PackFileInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PackFileInfo createFromParcel(Parcel parcel) {
            return new PackFileInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PackFileInfo[] newArray(int i3) {
            return new PackFileInfo[i3];
        }
    };
    private String fileName;
    private int offset;
    private int size;

    public PackFileInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getOffset() {
        return this.offset;
    }

    public int getSize() {
        return this.size;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setOffset(int i3) {
        this.offset = i3;
    }

    public void setSize(int i3) {
        this.size = i3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("PackFileInfo{fileName='");
        sb2.append(this.fileName);
        sb2.append("', offset=");
        sb2.append(this.offset);
        sb2.append(", size=");
        return c.m(sb2, this.size, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.fileName);
        parcel.writeInt(this.offset);
        parcel.writeInt(this.size);
    }

    public PackFileInfo(Parcel parcel) {
        this.fileName = parcel.readString();
        this.offset = parcel.readInt();
        this.size = parcel.readInt();
    }
}
