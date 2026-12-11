package com.realsil.sdk.bbpro.model;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ImageVersionInfo implements Parcelable {
    public static final Parcelable.Creator<ImageVersionInfo> CREATOR = new Parcelable.Creator<ImageVersionInfo>() { // from class: com.realsil.sdk.bbpro.model.ImageVersionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageVersionInfo createFromParcel(Parcel parcel) {
            return new ImageVersionInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ImageVersionInfo[] newArray(int i3) {
            return new ImageVersionInfo[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25764a;

    public ImageVersionInfo() {
        this.f25764a = new byte[4];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getFormattedVersion() {
        byte[] bArr = this.f25764a;
        if (bArr == null || bArr.length < 4) {
            return g.d(bArr);
        }
        Locale locale = Locale.US;
        byte b10 = bArr[0];
        byte b11 = this.f25764a[1];
        byte b12 = this.f25764a[2];
        byte b13 = this.f25764a[3];
        StringBuilder sb2 = new StringBuilder();
        sb2.append((int) b10);
        sb2.append(".");
        sb2.append((int) b11);
        sb2.append(".");
        sb2.append((int) b12);
        return d1.r(sb2, b13, ".");
    }

    public byte[] getImageVersion() {
        return this.f25764a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        if (Build.VERSION.SDK_INT >= 33) {
            parcel.writeBlob(this.f25764a);
        } else {
            parcel.writeByteArray(this.f25764a);
        }
    }

    public ImageVersionInfo(byte[] bArr) {
        this.f25764a = new byte[4];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferWrap.get();
        if (bArr.length >= 4) {
            byteBufferWrap.get(this.f25764a);
        }
    }

    public ImageVersionInfo(Parcel parcel) {
        this.f25764a = new byte[4];
        if (Build.VERSION.SDK_INT >= 33) {
            this.f25764a = parcel.readBlob();
        } else {
            this.f25764a = parcel.createByteArray();
        }
    }
}
