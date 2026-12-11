package com.realsil.sdk.bbpro.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class OtaFwVersionInfo implements Parcelable {
    public static final Parcelable.Creator<OtaFwVersionInfo> CREATOR = new Parcelable.Creator<OtaFwVersionInfo>() { // from class: com.realsil.sdk.bbpro.model.OtaFwVersionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OtaFwVersionInfo createFromParcel(Parcel parcel) {
            return new OtaFwVersionInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OtaFwVersionInfo[] newArray(int i3) {
            return new OtaFwVersionInfo[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25774b;
    public byte[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f25775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f25776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f25777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f25778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f25779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f25780i;
    public byte[] j;

    public OtaFwVersionInfo(byte[] bArr) {
        this.f25773a = new byte[4];
        this.f25774b = new byte[4];
        this.c = new byte[4];
        this.f25775d = new byte[4];
        this.f25776e = new byte[4];
        this.f25777f = new byte[4];
        this.f25778g = new byte[4];
        this.f25779h = new byte[4];
        this.f25780i = new byte[4];
        this.j = new byte[12];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int length = bArr.length;
        if (length >= 5) {
            byteBufferWrap.get(this.f25773a);
        }
        if (length >= 9) {
            byteBufferWrap.get(this.f25774b);
        }
        if (length >= 13) {
            byteBufferWrap.get(this.c);
        }
        if (length >= 17) {
            byteBufferWrap.get(this.f25775d);
        }
        if (length >= 21) {
            byteBufferWrap.get(this.f25776e);
        }
        if (length >= 25) {
            byteBufferWrap.get(this.f25777f);
        }
        if (length >= 29) {
            byteBufferWrap.get(this.f25778g);
        }
        if (length >= 33) {
            byteBufferWrap.get(this.f25779h);
        }
        if (length >= 37) {
            byteBufferWrap.get(this.f25780i);
        }
        if (length >= 49) {
            byteBufferWrap.get(this.j);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        if (Build.VERSION.SDK_INT >= 33) {
            parcel.writeBlob(this.f25773a);
            parcel.writeBlob(this.f25774b);
            parcel.writeBlob(this.c);
            parcel.writeBlob(this.f25775d);
            parcel.writeBlob(this.f25776e);
            parcel.writeBlob(this.f25777f);
            parcel.writeBlob(this.f25778g);
            parcel.writeBlob(this.f25779h);
            parcel.writeBlob(this.f25780i);
            parcel.writeBlob(this.j);
            return;
        }
        parcel.writeByteArray(this.f25773a);
        parcel.writeByteArray(this.f25774b);
        parcel.writeByteArray(this.c);
        parcel.writeByteArray(this.f25775d);
        parcel.writeByteArray(this.f25776e);
        parcel.writeByteArray(this.f25777f);
        parcel.writeByteArray(this.f25778g);
        parcel.writeByteArray(this.f25779h);
        parcel.writeByteArray(this.f25780i);
        parcel.writeByteArray(this.j);
    }

    public OtaFwVersionInfo(Parcel parcel) {
        this.f25773a = new byte[4];
        this.f25774b = new byte[4];
        this.c = new byte[4];
        this.f25775d = new byte[4];
        this.f25776e = new byte[4];
        this.f25777f = new byte[4];
        this.f25778g = new byte[4];
        this.f25779h = new byte[4];
        this.f25780i = new byte[4];
        this.j = new byte[12];
        if (Build.VERSION.SDK_INT >= 33) {
            this.f25773a = parcel.readBlob();
            this.f25774b = parcel.readBlob();
            this.c = parcel.readBlob();
            this.f25775d = parcel.readBlob();
            this.f25776e = parcel.readBlob();
            this.f25777f = parcel.readBlob();
            this.f25778g = parcel.readBlob();
            this.f25779h = parcel.readBlob();
            this.f25780i = parcel.readBlob();
            this.j = parcel.readBlob();
            return;
        }
        this.f25773a = parcel.createByteArray();
        this.f25774b = parcel.createByteArray();
        this.c = parcel.createByteArray();
        this.f25775d = parcel.createByteArray();
        this.f25776e = parcel.createByteArray();
        this.f25777f = parcel.createByteArray();
        this.f25778g = parcel.createByteArray();
        this.f25779h = parcel.createByteArray();
        this.f25780i = parcel.createByteArray();
        this.j = parcel.createByteArray();
    }
}
