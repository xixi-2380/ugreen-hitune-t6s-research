package com.realsil.sdk.bbpro.vp;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class VpVolumeInfo implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25813b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25818h;
    public boolean rwsSyncEnabled;
    public boolean rwsSyncSupported;
    public static final VpVolumeInfo DEFAULT = new VpVolumeInfo();
    public static final Parcelable.Creator<VpVolumeInfo> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpVolumeInfo createFromParcel(Parcel parcel) {
            return new VpVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpVolumeInfo[] newArray(int i3) {
            return new VpVolumeInfo[i3];
        }
    }

    public VpVolumeInfo() {
        this.rwsSyncSupported = false;
        this.rwsSyncEnabled = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLeftCurVolumeLevel() {
        return this.c;
    }

    public int getLeftMaxVolumeLevel() {
        return this.f25813b;
    }

    public int getLeftMinVolumeLevel() {
        return this.f25812a;
    }

    public int getRightCurVolumeLevel() {
        return this.f25816f;
    }

    public int getRightMaxVolumeLevel() {
        return this.f25815e;
    }

    public int getRightMinVolumeLevel() {
        return this.f25814d;
    }

    public int getSyncMaxVolumeLevel() {
        return this.f25818h;
    }

    public int getSyncMinVolumeLevel() {
        return this.f25817g;
    }

    public boolean isRwsSyncEnabled() {
        return this.rwsSyncEnabled;
    }

    public boolean isRwsSyncSupported() {
        return this.rwsSyncSupported;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VpVolumeInfo {");
        sb2.append("\n\trwsSyncSupported=" + this.rwsSyncSupported);
        if (this.rwsSyncSupported) {
            Locale locale = Locale.US;
            sb2.append("\n\t\trwsSyncEnabled=" + this.rwsSyncEnabled + ", min=" + this.f25817g + ", max=" + this.f25818h);
        }
        Locale locale2 = Locale.US;
        int i3 = this.f25812a;
        int i10 = this.f25813b;
        int i11 = this.c;
        StringBuilder sbL = d.l(i3, i10, "\n\tLCH: min=", ", max=", ", cur=");
        sbL.append(i11);
        sb2.append(sbL.toString());
        int i12 = this.f25814d;
        int i13 = this.f25815e;
        int i14 = this.f25816f;
        StringBuilder sbL2 = d.l(i12, i13, "\n\tRCH: min=", ", max=", ", cur=");
        sbL2.append(i14);
        sb2.append(sbL2.toString());
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25812a);
        parcel.writeInt(this.f25813b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25814d);
        parcel.writeInt(this.f25815e);
        parcel.writeInt(this.f25816f);
        parcel.writeByte(this.rwsSyncSupported ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.rwsSyncEnabled ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f25817g);
        parcel.writeInt(this.f25818h);
    }

    public VpVolumeInfo(int i3, int i10, byte b10, int i11, int i12, byte b11, boolean z10, boolean z11) {
        this.f25812a = i3;
        this.f25813b = i10;
        this.f25814d = i11;
        this.f25815e = i12;
        this.rwsSyncSupported = z10;
        this.rwsSyncEnabled = z11;
        if (!z10 || !z11) {
            b10 = b10 == -1 ? (byte) 0 : b10;
            b11 = b11 == -1 ? (byte) 0 : b11;
            this.c = b10 & 255;
            this.f25816f = b11 & 255;
        } else if (b10 != -1) {
            int i13 = b10 & 255;
            this.c = i13;
            this.f25816f = i13;
        } else {
            int i14 = b11 & 255;
            this.c = i14;
            this.f25816f = i14;
        }
        this.f25818h = Math.min(i10, i12);
        this.f25817g = Math.max(i3, i11);
    }

    public VpVolumeInfo(Parcel parcel) {
        this.rwsSyncSupported = false;
        this.rwsSyncEnabled = false;
        this.f25812a = parcel.readInt();
        this.f25813b = parcel.readInt();
        this.c = parcel.readInt();
        this.f25814d = parcel.readInt();
        this.f25815e = parcel.readInt();
        this.f25816f = parcel.readInt();
        this.rwsSyncSupported = parcel.readByte() != 0;
        this.rwsSyncEnabled = parcel.readByte() != 0;
        this.f25817g = parcel.readInt();
        this.f25818h = parcel.readInt();
    }
}
