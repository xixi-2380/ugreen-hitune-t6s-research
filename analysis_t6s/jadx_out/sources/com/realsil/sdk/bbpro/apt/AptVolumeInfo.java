package com.realsil.sdk.bbpro.apt;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AptVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<AptVolumeInfo> CREATOR = new a();
    public static final byte INVALID_MAIN_VOLUME = -1;
    public static final short INVALID_SUB_VOLUME = -1;
    public static final int RWS_SYNC_APT_VOLME_ENABLED = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25234b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25239h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AptVolumeInfo createFromParcel(Parcel parcel) {
            return new AptVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AptVolumeInfo[] newArray(int i3) {
            return new AptVolumeInfo[i3];
        }
    }

    public AptVolumeInfo(int i3, int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11) {
        this.f25233a = i3;
        this.f25234b = i11;
        this.c = i13;
        this.f25235d = i10;
        this.f25236e = i12;
        this.f25237f = i14;
        this.f25238g = z10;
        this.f25239h = z11;
    }

    public static AptVolumeInfo builder(byte[] bArr) {
        boolean z10;
        boolean z11;
        if (bArr.length < 9) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferWrap.get() & 255;
        int i10 = byteBufferWrap.getShort() & 65535;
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
        if (bArr.length >= 10) {
            z10 = true;
            if ((byteBufferWrap.get() & 255) != 1) {
                z11 = false;
            }
            return new AptVolumeInfo(i3, i10, b10, s10, b11, s11, z10, z11);
        }
        z10 = false;
        z11 = z10;
        return new AptVolumeInfo(i3, i10, b10, s10, b11, s11, z10, z11);
    }

    public static AptVolumeInfo builderV1(byte[] bArr) {
        if (bArr.length < 3) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferWrap.get(1) & 255;
        int i10 = byteBufferWrap.get(2) & 255;
        return new AptVolumeInfo(i10, i10, i3, i3, i3, i3, false, false);
    }

    public static AptVolumeInfo builderV2(byte[] bArr) {
        if (bArr.length < 1) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        int i3 = byteBufferWrap.get() & 15;
        return new AptVolumeInfo(15, 15, i3, i3, i3, i3, false, false);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getMainLchVolumeLevel() {
        return this.f25234b;
    }

    public int getMainMaxVolumeLevel() {
        return this.f25233a;
    }

    public int getMainRchVolumeLevel() {
        return this.c;
    }

    public int getMainVolumeLevel() {
        return this.f25234b;
    }

    public int getSubLchVolumeLevel() {
        return this.f25236e;
    }

    public int getSubMaxVolumeLevel() {
        return this.f25235d;
    }

    public int getSubRchVolumeLevel() {
        return this.f25237f;
    }

    public boolean isRwsSyncEnabled() {
        return this.f25239h;
    }

    public boolean isRwsSyncSupported() {
        return this.f25238g;
    }

    public void setRwsSyncEnabled(boolean z10) {
        this.f25239h = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AptVolumeInfo {");
        Locale locale = Locale.US;
        sb2.append("\n\trwsSyncSupported=" + this.f25238g + ", enabled:" + this.f25239h);
        int i3 = this.f25234b;
        int i10 = this.c;
        int i11 = this.f25233a;
        StringBuilder sbL = d.l(i3, i10, "\n\tLevel (L:", ",R:", ")/");
        sbL.append(i11);
        sbL.append(",");
        sb2.append(sbL.toString());
        int i12 = this.f25236e;
        int i13 = this.f25237f;
        int i14 = this.f25235d;
        StringBuilder sbL2 = d.l(i12, i13, "\n\tStep (L:", ",R:", ")/");
        sbL2.append(i14);
        sbL2.append(",");
        sb2.append(sbL2.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    public void updateAptVolumeStatus(AptVolumeStatus aptVolumeStatus) {
        this.f25234b = aptVolumeStatus.getMainLchVolumeLevel();
        this.c = aptVolumeStatus.getMainRchVolumeLevel();
        this.f25236e = aptVolumeStatus.getSubLchVolumeLevel();
        this.f25237f = aptVolumeStatus.getSubRchVolumeLevel();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25233a);
        parcel.writeInt(this.f25234b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25235d);
        parcel.writeInt(this.f25236e);
        parcel.writeInt(this.f25237f);
        parcel.writeByte(this.f25238g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25239h ? (byte) 1 : (byte) 0);
    }

    public AptVolumeInfo(Parcel parcel) {
        this.f25233a = parcel.readInt();
        this.f25234b = parcel.readInt();
        this.c = parcel.readInt();
        this.f25235d = parcel.readInt();
        this.f25236e = parcel.readInt();
        this.f25237f = parcel.readInt();
        this.f25238g = parcel.readByte() != 0;
        this.f25239h = parcel.readByte() != 0;
    }
}
