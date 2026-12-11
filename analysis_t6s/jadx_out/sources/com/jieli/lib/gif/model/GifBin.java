package com.jieli.lib.gif.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class GifBin implements Parcelable {
    public static final Parcelable.Creator<GifBin> CREATOR = new Parcelable.Creator<GifBin>() { // from class: com.jieli.lib.gif.model.GifBin.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GifBin createFromParcel(Parcel parcel) {
            return new GifBin(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GifBin[] newArray(int i3) {
            return new GifBin[i3];
        }
    };
    private byte[] data;
    private int height;
    private boolean isPacket;
    private String name;
    private String path;
    private int width;

    public GifBin() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getHeight() {
        return this.height;
    }

    public String getName() {
        return this.name;
    }

    public String getPath() {
        return this.path;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isPacket() {
        return this.isPacket;
    }

    public GifBin setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    public GifBin setHeight(int i3) {
        this.height = i3;
        return this;
    }

    public GifBin setName(String str) {
        this.name = str;
        return this;
    }

    public GifBin setPacket(boolean z10) {
        this.isPacket = z10;
        return this;
    }

    public GifBin setPath(String str) {
        this.path = str;
        return this;
    }

    public GifBin setWidth(int i3) {
        this.width = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GifBin{name='");
        sb2.append(this.name);
        sb2.append("', width=");
        sb2.append(this.width);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", data=");
        byte[] bArr = this.data;
        sb2.append(bArr == null ? 0 : bArr.length);
        sb2.append(", path='");
        sb2.append(this.path);
        sb2.append("', isPacket=");
        return d1.u(sb2, this.isPacket, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.name);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeByteArray(this.data);
        parcel.writeString(this.path);
        parcel.writeInt(this.isPacket ? 1 : 0);
    }

    public GifBin(Parcel parcel) {
        this.name = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.data = parcel.createByteArray();
        this.path = parcel.readString();
        this.isPacket = parcel.readInt() == 1;
    }
}
