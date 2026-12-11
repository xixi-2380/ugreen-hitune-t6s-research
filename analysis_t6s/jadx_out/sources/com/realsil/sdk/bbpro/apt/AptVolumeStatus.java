package com.realsil.sdk.bbpro.apt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AptVolumeStatus implements Parcelable {
    public static final Parcelable.Creator<AptVolumeStatus> CREATOR = new a();
    public static final byte INVALID_MAIN_VOLUME = -1;
    public static final short INVALID_SUB_VOLUME = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25241b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25242d;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AptVolumeStatus createFromParcel(Parcel parcel) {
            return new AptVolumeStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AptVolumeStatus[] newArray(int i3) {
            return new AptVolumeStatus[i3];
        }
    }

    public AptVolumeStatus(int i3, int i10, int i11, int i12) {
        this.f25240a = i3;
        this.f25241b = i10;
        this.c = i11;
        this.f25242d = i12;
    }

    public static AptVolumeStatus builder(byte[] bArr) {
        if (bArr.length < 6) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b10 = byteBufferWrap.get();
        short s10 = byteBufferWrap.getShort();
        byte b11 = byteBufferWrap.get();
        short s11 = byteBufferWrap.getShort();
        if (b10 == -1) {
            b10 = 0;
        }
        if (s10 == -1) {
            s10 = 0;
        }
        if (b11 == -1) {
            b11 = 0;
        }
        if (s11 == -1) {
            s11 = 0;
        }
        return new AptVolumeStatus(b10, s10, b11, s11);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMainLchVolumeLevel() {
        return this.f25240a;
    }

    public int getMainRchVolumeLevel() {
        return this.c;
    }

    public int getSubLchVolumeLevel() {
        return this.f25241b;
    }

    public int getSubRchVolumeLevel() {
        return this.f25242d;
    }

    public String toString() {
        Locale locale = Locale.US;
        int i3 = this.f25240a;
        int i10 = this.f25241b;
        return o.q(d.l(i3, i10, "Volume:  L=", "(", "), R="), this.c, "(", this.f25242d, ")");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25240a);
        parcel.writeInt(this.f25241b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25242d);
    }

    public AptVolumeStatus(Parcel parcel) {
        this.f25240a = parcel.readInt();
        this.f25241b = parcel.readInt();
        this.c = parcel.readInt();
        this.f25242d = parcel.readInt();
    }
}
