package com.realsil.sdk.bbpro.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class FwVersionInfo implements Parcelable {
    public static final Parcelable.Creator<FwVersionInfo> CREATOR = new Parcelable.Creator<FwVersionInfo>() { // from class: com.realsil.sdk.bbpro.model.FwVersionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FwVersionInfo createFromParcel(Parcel parcel) {
            return new FwVersionInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FwVersionInfo[] newArray(int i3) {
            return new FwVersionInfo[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25757b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f25758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f25759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f25760f;

    public FwVersionInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        if (Build.VERSION.SDK_INT >= 33) {
            parcel.writeBlob(this.f25756a);
            parcel.writeBlob(this.f25757b);
            parcel.writeBlob(this.c);
            parcel.writeBlob(this.f25758d);
            parcel.writeBlob(this.f25759e);
            parcel.writeBlob(this.f25760f);
            return;
        }
        parcel.writeByteArray(this.f25756a);
        parcel.writeByteArray(this.f25757b);
        parcel.writeByteArray(this.c);
        parcel.writeByteArray(this.f25758d);
        parcel.writeByteArray(this.f25759e);
        parcel.writeByteArray(this.f25760f);
    }

    public FwVersionInfo(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int length = bArr.length;
        if (length >= 6) {
            byteBufferWrap.get(this.f25756a);
        }
        if (length >= 10) {
            byteBufferWrap.get(this.f25757b);
        }
        if (length >= 26) {
            byteBufferWrap.get(this.c);
        }
        if (length >= 32) {
            byteBufferWrap.get(this.f25758d);
        }
        if (length >= 36) {
            byteBufferWrap.get(this.f25759e);
        }
        if (length >= 40) {
            byteBufferWrap.get(this.f25760f);
        }
    }

    public FwVersionInfo(Parcel parcel) {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f25756a = parcel.readBlob();
            this.f25757b = parcel.readBlob();
            this.c = parcel.readBlob();
            this.f25758d = parcel.readBlob();
            this.f25759e = parcel.readBlob();
            this.f25760f = parcel.readBlob();
            return;
        }
        this.f25756a = parcel.createByteArray();
        this.f25757b = parcel.createByteArray();
        this.c = parcel.createByteArray();
        this.f25758d = parcel.createByteArray();
        this.f25759e = parcel.createByteArray();
        this.f25760f = parcel.createByteArray();
    }
}
